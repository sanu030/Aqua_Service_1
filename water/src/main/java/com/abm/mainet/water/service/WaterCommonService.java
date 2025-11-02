package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Map;

import com.abm.mainet.cfc.scrutiny.dto.ScrutinyLableValueDTO;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.water.domain.PlumberMaster;
import com.abm.mainet.water.domain.TbKCsmrInfoMH;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.CustomerInfoDTO;
import com.abm.mainet.water.dto.PFormDTO;
import com.abm.mainet.water.dto.TbCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtFpLetterDTO;
import com.abm.mainet.water.dto.TbWtSlumRejectionLetterDTO;

public interface WaterCommonService {

    public TbWtCsmrInfoEntity getConnectionDetail(final long orgId, final String connectionNumber);

    /**
     * Gets the connection detail.
     *
     * @param orgId the org id
     * @param connectionNumber the connection number
     * @return the connection detail
     */
    CustomerInfoDTO getConnectionDetailDto(long orgId, String connectionNumber);

    /**
     * @param applicationId
     * @param l
     */
    TbWtCsmrInfoDTO getApplicantInformationById(long applicationId, long orgId);

    public void updateCsmrInfo(final TbWtCsmrInfoEntity master, final ScrutinyLableValueDTO lableValueDTO);

    /**
     * @param applicationId
     * @param orgId
     * @param serviceShortCode
     * @return
     */
    TbWtCsmrInfoDTO getApplicantInformationByAppId(long applicationId, long orgId, String serviceShortCode);

    TbCsmrInfoDTO fetchConnectionDetailsByConnNo(String csCcn, Long orgid, String active);

    public TbKCsmrInfoMH fetchConnectionDetailsByConnNo(String csCcn, Long orgid);

    public TbKCsmrInfoMH getWaterConnectionDetailsById(final Long csIdn,
            final Long orgId);

    public TbWtCsmrInfoEntity getTbWaterConnectionDetailsById(final Long csIdn,
            final Long orgId);

    public PlumberMaster getPlumberDetailsById(final Long pluberId);

    /**
     * @param plumbId
     * @return
     */
    String getPlumberLicenceNumber(Long plumbId);

    Map<String, String> validateAndFetchProperty(final String propertyNo, final Long orgId);

    public boolean fetchConnectionFromOldCcnNumber(String csOldccn, long orgid);
  

    public TbWtCsmrInfoDTO fetchApplicationForApproval(long appNo, long orgid);

    public void updateWorkFlow(long orgid, Employee empId, WorkflowTaskAction workflowActionDto, Long serviceId);

    public void uploadScrutinyDocs(Long apmApplicationId, long orgid, Long empId, Long serviceId, String referenceNo);
    
    List<PFormDTO> getPFormDetails(Long apmApplicationId,Long orgId);
    
    void saveFpLetter(List<TbWtFpLetterDTO> fpLatterList);
    
    public String printLetter(Long idnId,String flag,Long orgId,Integer langId,String designation,Long empId ,boolean sendSms);
    
    public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms,String fileName,SMSAndEmailDTO dto,String flag,String designation,Long empId,boolean sendSms);
    
    void saveRejectionLetter(List<TbWtSlumRejectionLetterDTO> rejectionLetterList,long orgid, Employee empId, WorkflowTaskAction workflowActionDto, Long serviceId);
    
    List<Object[]> getAllCommentsFromWorkFlowByApplicationNo(Long appNo);
    
    List<TbWtSlumRejectionLetterDTO> getRejectionLetterbyAppId (Long applicationId);
    
    List<Object[]> getPFormNumNDate(Long applicationId,Long ProcessFourId,Long orgId);

    List<Object[]> getAllCommentsFromWorkFlowByApplicationNoandRefNo(Long appNo, String referenceNo);
    
    public String printNoDuesReport(Long idnId,String flag,Long orgId,Integer langId,String designation,Long empId,boolean sendSms);
    
    List<Object[]> getAllCommentsFromWorkFlowByRefNo(String refNo);
    
    List<Object[]> getRejectedNewWaterApplications(Long locId);

    Long getActualOwnerByTaskId(Long taskId);

    List<Object[]> getGeneratedCcnList(Long locId);

    String getBPMDeploymentVesionBytaskId(Long taskId);
    
    String getBPMDeploymentVesionByApplicationId(Long applicationId);
    
    List<String> getWorkflowtaskListByApplicationId(Long applicationId);
    
}
