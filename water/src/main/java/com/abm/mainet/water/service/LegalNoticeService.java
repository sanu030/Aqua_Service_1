package com.abm.mainet.water.service;

import java.util.Date;
import java.util.List;

import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.water.dto.LegalNoticeDto;

public interface LegalNoticeService {

    // public LegalNoticeDto createLegalNotice(LegalNoticeDto legalNoticeDto);

    LegalNoticeDto saveLegalNotice(LegalNoticeDto legalNoticeDto);

    LegalNoticeDto updateLegalNotice(LegalNoticeDto legalNoticeDto);

    LegalNoticeDto getLegalNotice(Long legalNoticeId);

    LegalNoticeDto getLegalNoticeChargesFromBill(LegalNoticeDto legalNoticeDto);

    LegalNoticeDto getLegalNoticeDetails(String chequeNo, String micrCode, Date chequeDate);

    void sendSmsEmail(LegalNoticeDto legalNoticeDto, Long empId, Organisation organisation);

    List<LegalNoticeDto> getLegalNoticeApprovalData(String desgnshrtCode,Date startDate,List<Long> locIds);

    String generateALONotice(LegalNoticeDto legalNoticeDto);
    
    List<LegalNoticeDto> getGeneratedLegalNoticeList(Long locId);

}
