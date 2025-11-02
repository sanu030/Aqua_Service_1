package com.abm.mainet.water.service;


import java.util.List;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.water.dto.NewWaterConnectionResponseDTO;
import com.abm.mainet.water.dto.NoDuesChargeDTO;
import com.abm.mainet.water.dto.NoDuesChargesDTO;
import com.abm.mainet.water.dto.NoDuesCutOffDTO;
import com.abm.mainet.water.dto.NoDuesHcBillingDTO;
import com.abm.mainet.water.dto.NoDuesOutStandingDTO;
import com.abm.mainet.water.dto.NoDuesRemarkDTO;
import com.abm.mainet.water.dto.NoDuesRequestDTO;
import com.abm.mainet.water.dto.ProcessFourDTO;
import com.abm.mainet.water.dto.ProcessOneDTO;
import com.abm.mainet.water.dto.TbKLinkCcnDTO;

@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
public interface NoDuesService {    

    NewWaterConnectionResponseDTO saveNoDuesApplicationFormRequest(final NoDuesRequestDTO requestDTO);
    
    NoDuesRequestDTO getNoDuesDetailsByApplicationId(String applicationId,Long orgId);
    
    void saveNoDuesCharges(NoDuesChargesDTO chargeDto, Long smServiceId, String escOrEwc, String proRataFlag, String decision); 
    
    NoDuesCutOffDTO fetchStolenCharges(Long applicationId);
    
    NoDuesCutOffDTO fetchAllMeterCharges(Long applicationId);

    void saveNoDuesHcBilling(NoDuesHcBillingDTO dto, Long apmApplicationId);

    NoDuesHcBillingDTO fetchPriorOutstanding(Long applicationId);

    void uploadSiteMap(ProcessOneDTO processOneDTO, Long orgid, Long empId, Long applicationId, Long serviceId);

    void saveNoDuesStolenCharges(List<TbKLinkCcnDTO> linkDetails, NoDuesCutOffDTO cutDto, Long apmApplicationId, Long serviceId);

    NoDuesChargesDTO fetchProcessThreetData(String applicationId);

    void saveBillGeneration(List<NoDuesChargeDTO> chargeList);

    List<NoDuesChargeDTO> fetchBillTemplateData(Long applicationId);

    ReceivableDemandEntryDTO generateSupplimentaryBill(NoDuesRequestDTO noDuesDto, List<NoDuesChargeDTO> chargeList, final Organisation organisation,
            final Long empId, final Long serviceId, final String macAddress);

    ProcessFourDTO fetchMisuseAndFraudlentData(String applicationId);

    void saveMsRemarksWithCharges(List<TbKLinkCcnDTO> linkDetails, NoDuesCutOffDTO cutDto, ProcessFourDTO processFourDTO,
            Long apmApplicationId, Long serviceId);

    NoDuesOutStandingDTO fetchPrior2000OutStanding(String csCcn, Long orgId);
    
    NoDuesOutStandingDTO fetchAfter2000OutStanding(String csCcn);

    void saveApprovalRemark(NoDuesRemarkDTO remarkDTO, ApplicantDetailDTO applicantDetailDTO, Long empId, String emailIds, Organisation organisation, String flag);

    NoDuesRemarkDTO getNoDuesApprovalRemarkByApplicationId(String applicationId);

    ApplicantDetailDTO getApplicantDetailsByApplicationId(String applicationId, Long orgId);    
    
    String uploadReceipts(final NoDuesRequestDTO requestDTO);
    
    void NoDuesHcbVerificationRejectionNotification(NoDuesRequestDTO reqDto, Organisation organisation, Long empId,
            String remark);
    

}
