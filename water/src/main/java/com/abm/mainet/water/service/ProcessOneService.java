package com.abm.mainet.water.service;

import java.util.List;
import java.util.Map;

import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.water.dto.ComplianceDetailsDto;
import com.abm.mainet.water.dto.Form32DTO;
import com.abm.mainet.water.dto.NewWaterConnectionReqDTO;
import com.abm.mainet.water.dto.ProcessFourDTO;
import com.abm.mainet.water.dto.ProcessOneDTO;
import com.abm.mainet.water.dto.ProcessThreeBlockPeriodDTO;
import com.abm.mainet.water.dto.ProcessThreeDTO;
import com.abm.mainet.water.dto.ProcessThreeESCEWCAreaDTO;
import com.abm.mainet.water.dto.ProcessThreeESCEligibleAreaDTO;
import com.abm.mainet.water.dto.ProcessThreeEligibilityDTO;
import com.abm.mainet.water.dto.ProcessThreeOccupancyDTO;
import com.abm.mainet.water.dto.ProcessThreeProRataDTO;
import com.abm.mainet.water.dto.ProcessThreeTotalAreaDTO;
import com.abm.mainet.water.dto.ProcessTwoDetDTO;
import com.abm.mainet.water.dto.ProcessTwoMasDTO;
import com.abm.mainet.water.dto.TbMeterMas;
import com.abm.mainet.water.dto.TbWtAdcrComplianceDetailDTO;
import com.abm.mainet.water.dto.TbWtAdcrComplianceMasterDTO;
import com.abm.mainet.water.dto.TbWtComplianceRejectionDto;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtPformDTO;
import com.abm.mainet.water.dto.TbWtPformMasterDto;
import com.abm.mainet.water.dto.TbWtProc3iDTO;

public interface ProcessOneService {

    void saveProcessOne(ProcessOneDTO processOneDTO, TbWtCsmrInfoDTO tbWtCsmrInfoDTO, Long serviceId, String decision);

    void saveProcessTwoData(TbWtCsmrInfoDTO csmrInfo, ProcessTwoMasDTO processTwoMasDTO, List<ProcessTwoDetDTO> processTwoDetDTO,
            Long serviceId, String decision);

    void saveProcessThreeData(TbWtCsmrInfoDTO csmrInfo, ProcessThreeDTO processThreeDTO, Long smServiceId, String escOrEwc,
            String proRata, String decision);

    void saveProcessFourData(TbWtCsmrInfoDTO csmrInfo, List<ProcessFourDTO> proceeFourMap, Long smServiceId,
            Organisation organisation,
            Long empId, String macAddress, String decision);

    Double fechTotalBuiltUpArea(String idnNo, long orgid);

    TbWtCsmrInfoDTO saveApprovalProcess(TbWtCsmrInfoDTO csmrInfo,TbMeterMas meterMas, Long serviceId, Long empId, Organisation organisation, String refNo);

    void saveMemberApproval(TbWtCsmrInfoDTO csmrInfo, Long serviceId, Long empId, String decision);

    void saveProcessFiveData(TbWtCsmrInfoDTO csmrInfo, Map<Long, List<TbWtPformDTO>> pform, Long serviceId, Long empId,
            Organisation organisation, String decision);
    
    void updateProcessFiveData(TbWtCsmrInfoDTO csmrInfo, Map<Long, List<TbWtPformDTO>> pform,final Long serviceId,final Long empId,
            Organisation organisation,final String flag);

    List<ProcessFourDTO> getProcessFourData(String applicationId, Organisation organisation);

    ProcessThreeDTO getProcessThreeData(String applicationId);

    ProcessOneDTO getProcessOneData(String applicationId);

    ProcessTwoMasDTO getProcessTwoMasDto(String string);

    List<ProcessTwoDetDTO> getProcessTwoDetDto(String string);

    ProcessThreeBlockPeriodDTO getBlockPeriod(String string);

    ProcessThreeEligibilityDTO getEligibilityDTO(String string);

    List<ProcessThreeESCEligibleAreaDTO> getEscDTO(String string);

    List<ProcessThreeESCEWCAreaDTO> getEscEwcDTO(String string);

    ProcessThreeOccupancyDTO getOccupancy(String string);

    List<ProcessThreeProRataDTO> getProRataDTO(String string);

    ProcessThreeTotalAreaDTO getTotalAreaDTO(String string);

    List<TbWtPformMasterDto> fetchPformMaster(Long serviceId, Long csCcnCategory1);

    List<TbWtPformDTO> getPformEditData(String appNO,String connType, long orgid, List<TbWtPformMasterDto> master);

    List<ReceivableDemandEntryDTO> saveProcessApproval(TbWtCsmrInfoDTO csmrInfo, Long serviceId, Long empId,
            Organisation organisation,
            Map<Long, List<TbWtPformDTO>> pformmap, List<TbTaxMas> taxList, String macAddress, String decision);

    TbWtProc3iDTO getAbmProc3iMaster(String string);

    List<TbWtAdcrComplianceMasterDTO> fetchComplianceMaster();
    
    void saveOldComplianceCertificate(List<TbWtAdcrComplianceDetailDTO> complianceDetail, long orgid, String IdnNO);

    void saveComplianceCertificate(List<TbWtAdcrComplianceDetailDTO> complianceFileDetails,List<ComplianceDetailsDto> complianceList, long orgid, String IdnNO);

    ProcessFourDTO fetchProcessFourByMasterId(Long processFourMasId, Organisation organisation);

	List<Object[]> findAllRolesByOrg(Long orgId);
	
	List<ProcessThreeTotalAreaDTO> getEscEwcTotalAreaDTO(String applicationId);

	String saveNewCCNMaster(NewWaterConnectionReqDTO reqstDto, TbMeterMas meterMas, Long serviceId, Long empId,	Organisation organisation);
	
	List<Employee> getEmployeeListBygmIdandLocId(Long gmid, Long locId);
	
	List<ComplianceDetailsDto> fetchComplianceFormDetails(String applicationId);
	
	void sendSmsEmailForForm32and270(TbWtCsmrInfoDTO csmrInfo,Organisation organisation,Long empId, boolean isApplicableFor270A,String locName,String link);
	
	boolean isApplicableFor270AForm(Long applicationId);
	
	void saveForm32(final Form32DTO form32);
	
	Form32DTO getForm32Details (String refNo , Long csId);

	String complianceDocumentRejectionNotification(TbWtCsmrInfoDTO csmrInfo, Organisation organisation, Long empId ,String remark);
	
	Object[] fetchConSizenMeterSize(String csCcn);

    TbWtCsmrInfoDTO saveComplianceApprovalProcess(TbWtCsmrInfoDTO csmrInfo, TbMeterMas meterMas, Long serviceId, Long empId,
            Organisation organisation, String refNo, String ApprovalFlag);
    
    void saveCompRejectionRemarks(List<TbWtComplianceRejectionDto> remarkList);
    
    List<TbWtComplianceRejectionDto> getCompRejectionRemarks(Long idnId, String refNo);

}
