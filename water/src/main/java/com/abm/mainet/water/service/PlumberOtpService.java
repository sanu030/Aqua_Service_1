package com.abm.mainet.water.service;
import com.abm.mainet.common.utility.UserSession;


public interface PlumberOtpService {
	String generateAndStore(UserSession session, Long plumberId);
    boolean verify(UserSession session, Long plumberId, String enteredOtp);

}
