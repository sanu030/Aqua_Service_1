package com.abm.mainet.water.service;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.water.dto.EKYCUpdateDTO;
import com.abm.mainet.water.dto.RTSRequestDTO;

@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
public interface RTSService {   

    RTSRequestDTO getCcnDetailsByCsCcn(RTSRequestDTO requestDto);

    RTSRequestDTO savePrepareWaterBillApplication(RTSRequestDTO requestDTO);

    RTSRequestDTO getRTSapplicationData(Long applicationId, Long orgId);

    void updatePrepareWaterBillApplication(RTSRequestDTO requestDto, String type );

    void UploadDocument(RTSRequestDTO requestDto,String docName);

    RTSRequestDTO saveComaplaintWaterPressureApplication(RTSRequestDTO requestDTO);

    RTSRequestDTO getComplaintWaterPressureAppData(Long applicationId, Long orgId);

    void updateComplaintWaterPressureAppData(RTSRequestDTO requestDto, String type );    
    
    RTSRequestDTO saveChangeOwnershipApplication(RTSRequestDTO requestDTO);
    
    void updateChangeOwnershipApplication(RTSRequestDTO requestDto, String type );   

    void updateDisconectWaterConnectionApplication(RTSRequestDTO requestDto, String type);
    
    RTSRequestDTO getChangeOwnershipApplicationData(Long applicationId, Long orgId);

    void uploadAndSaveDocument(RTSRequestDTO requestDto, String docName);
    
    RTSRequestDTO getRTSunauthorisedApplicationData(Long applicationId, Long orgId);

    RTSRequestDTO saveConnectionRestorationApplication(RTSRequestDTO requestDTO);
    
    void updateConnectionRestorationApplication(RTSRequestDTO requestDto, String type );  
    
    RTSRequestDTO getConnectionRestorationApplicationData(Long applicationId, Long orgId);
    
    RTSRequestDTO saveChangeInUseApplication(RTSRequestDTO requestDTO);    
	
    ReceivableDemandEntryDTO saveGenerateSuppBill(RTSRequestDTO requestDto, String type );
    
    RTSRequestDTO saveCompaintOfNonWorkingMeterApps(RTSRequestDTO requestDTO,String type);
    
    EKYCUpdateDTO getCcnDetailsByCsCcn1(EKYCUpdateDTO eKYCDto);
    
    EKYCUpdateDTO saveKYCDetails(EKYCUpdateDTO eKYCDto);
    
    EKYCUpdateDTO updateKYC(EKYCUpdateDTO eKYCDto);
    
    EKYCUpdateDTO getCcnDetailsByAppId(Long applicationId, Long orgId);

    void triggerRejectionNotification(EKYCUpdateDTO eKYCDto);
}
