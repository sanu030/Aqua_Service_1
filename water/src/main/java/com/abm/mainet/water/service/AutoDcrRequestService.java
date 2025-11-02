package com.abm.mainet.water.service;

import java.util.List;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.water.domain.TbWtAdcrPaymentRequestDto;
import com.abm.mainet.water.dto.AutoDCRRequestDTO;
import com.abm.mainet.water.dto.AutoDcrEscEwcRequestDTO;
import com.abm.mainet.water.dto.NewWaterConnectionReqDTO;
import com.abm.mainet.water.dto.TbWtAdcrComplianceMasterDTO;

@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
public interface AutoDcrRequestService {
    
    String saveNewWaterConnectionRequest(AutoDCRRequestDTO autoDCRRequestDTO);
    
    void updateAutoDcrPaymentFlag(Long auqaUid);
    
    String updateRoadTrenchDetails(AutoDCRRequestDTO autoDCRRequestDTO, String uid, Long auqaUid);

    String updateOcStatus(String uid, Long auqaUid, String ocuid);
    
    Response generatePFormCetificate(Long auqaUid);
    
    String saveComplianceDetailsRequest(AutoDCRRequestDTO autoDCRRequestDTO);

    Response generatePForm(Long auqaUid, Long fkId);
        
    List<DocumentDetailsVO> getByApplicationId(Long applicationId);
        
    List<DocumentDetailsVO> getAdcrComplianceDocsByIdnId(Long applicationId, String refId); 
        
    AutoDCRRequestDTO getDetailsByApplicationId(Long applicationId);

    Response getLatestReceiptByAppllicationId(Long applicationId);

    List<TbWtAdcrComplianceMasterDTO> fetchComplianceMaster();

    String saveComplianceDetailsFromPortal(NewWaterConnectionReqDTO reqDto);

    AutoDcrEscEwcRequestDTO getEscEwcCalculation(AutoDcrEscEwcRequestDTO autoDcrEscEwcRequestDTO);

    String savePaymentResponse(TbWtAdcrPaymentRequestDto autoDCRRequestDTO);

    Response generate270ACertificate(Long fkId);

    void updateDocsToAutoDcr(Long aquaUid, String docType, Long fkId,String path);

	TbWtAdcrPaymentRequestDto getAutoDcrReceiptDetails(String rcptNo);

	TbWtAdcrPaymentRequestDto getAdcrReceiptDataByChallan(String challanNo);
    
}
