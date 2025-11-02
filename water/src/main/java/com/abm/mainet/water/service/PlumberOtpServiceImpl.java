package com.abm.mainet.water.service;


import java.time.Instant;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.stereotype.Service;

import com.abm.mainet.common.utility.UserSession;
//import com.abm.mainet.water.service.PlumberOtpService;

@Service
public class PlumberOtpServiceImpl implements PlumberOtpService {

    private static final long TTL_SECONDS = 5 * 60;     // 5 minutes
    private static final long COOLDOWN_MS = 60 * 1000;  // 60s between sends

    private static final class Key {
        final long orgId;
        final long userId;
        final long plumberId;
        Key(long orgId, long userId, long plumberId) {
            this.orgId = orgId; this.userId = userId; this.plumberId = plumberId;
        }
        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Key)) return false;
            Key k = (Key) o;
            return orgId == k.orgId && userId == k.userId && plumberId == k.plumberId;
        }
        @Override public int hashCode() {
            return Objects.hash(orgId, userId, plumberId);
        }
    }

    private static final class Entry {
        final String otp;
        final long   createdEpochSec;
        volatile long lastSendMs;
        Entry(String otp, long createdEpochSec, long lastSendMs) {
            this.otp = otp; this.createdEpochSec = createdEpochSec; this.lastSendMs = lastSendMs;
        }
    }

    private final ConcurrentHashMap<Key, Entry> store = new ConcurrentHashMap<>();

    @Override
    public String generateAndStore(UserSession session, Long plumberId) {
        long orgId  = session.getOrganisation().getOrgid();
        long userId = session.getEmployee().getEmpId();
        Key key = new Key(orgId, userId, plumberId);

        long nowMs = System.currentTimeMillis();
        Entry existing = store.get(key);
        if (existing != null && (nowMs - existing.lastSendMs) < COOLDOWN_MS) {
            // respect cooldown but keep same OTP
            existing.lastSendMs = nowMs;
            return existing.otp;
        }

        String otp = sixDigits();
        Entry e = new Entry(otp, Instant.now().getEpochSecond(), nowMs);
        store.put(key, e);
        return otp;
    }

    @Override
    public boolean verify(UserSession session, Long plumberId, String enteredOtp) {
        long orgId  = session.getOrganisation().getOrgid();
        long userId = session.getEmployee().getEmpId();
        Key key = new Key(orgId, userId, plumberId);

        Entry e = store.get(key);
        if (e == null) return false;
        long now = Instant.now().getEpochSecond();
        if ((now - e.createdEpochSec) > TTL_SECONDS) {
            store.remove(key);
            return false;
        }
        boolean ok = e.otp.equals(enteredOtp);
        if (ok) store.remove(key); // one-time use
        return ok;
        }

    private static String sixDigits() {
        int n = ThreadLocalRandom.current().nextInt(0, 1_000_000);
        return String.format("%06d", n);
    }
}
