package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.cfc.loi.dto.LoiPaymentSearchDTO;
import com.abm.mainet.cfc.loi.dto.TbLoiMas;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.WardZoneBlockDTO;
import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.workflow.domain.WorkflowTask;
import com.abm.mainet.common.workflow.dto.WorkflowProcessParameter;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.domain.PlumberMaster;
import com.abm.mainet.water.domain.TbPlumberExperience;
import com.abm.mainet.water.domain.TbPlumberQualification;
import com.abm.mainet.water.dto.AuditReceiptDTO;
import com.abm.mainet.water.dto.HearingNoticeDTO;
import com.abm.mainet.water.dto.NoticesDTO;
import com.abm.mainet.water.dto.PlumLicenseRenewalSchDTO;
import com.abm.mainet.water.dto.PlumberDTO;
import com.abm.mainet.water.dto.PlumberExperienceDTO;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.PlumberLicenseResponseDTO;
import com.abm.mainet.water.dto.PlumberQualificationDTO;

/**
 * @author Arun.Chavda
 *
 */
@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
public interface PlumberLicenseService {

    PlumberLicenseResponseDTO savePlumberLicenseDetails(PlumberLicenseRequestDTO requestDTO);

    Optional<WorkflowTask> findByTaskIdAndApplicationId(Long taskId, Long applicationId);
    
    Optional<WorkflowTask> findByTaskIdAndReferenceId(Long taskId, String refId);
    

    PlumberMaster getPlumberDetailsByAppId(long applicationId, Long orgId);

    List<PlumberQualificationDTO> getPlumberQualificationDetails(PlumberMaster plumberMaster, Long orgId);

    List<PlumberExperienceDTO> getPlumberExperienceDetails(Long plumberId, Long orgId);

    WardZoneBlockDTO getWordZoneBlockByApplicationId(Long applicationId, Long serviceId, Long orgId);

    Map<Long, Double> getLoiCharges(Long applicationId, Long serviceId, Long orgId, String serviceName, Date LicTodate);
    Map<Long, List<Object>> getRenewalLoiCharges(final Long applicationId, final Long serviceId,
            final Long orgId, String serviceName, Date LicTodate,Date appDate);

    void updatedPlumberLicenseDetailsOnScrutiny(PlumberMaster plumberMaster, List<TbPlumberQualification> qualificationDTO,
            List<TbPlumberExperience> experienceDTO);

    void updatedQualAndExpIsDeletedFlag(String[] qualRowId, String[] expRowId);

    PlumLicenseRenewalSchDTO updatedUserTaskAndPlumberLicenseExecutionDetails(PlumberMaster master,
            WorkflowProcessParameter taskDefDto);

    PlumberDTO fetchPlumberByPlumberId(Long plumId);

    void initiateWorkFlowForFreeService(PlumberLicenseRequestDTO requestDTO);

    boolean executeWfAction(WorkflowTaskAction wfAction, String eventName, Long serviceId);

    List<Object[]> getReceiptDetails(PlumberLicenseRequestDTO plumDto);

    boolean updateLicNumber(PlumberLicenseRequestDTO plumDto);

    boolean updateValiDates(PlumberLicenseRequestDTO plumDto);

    String getplumLicenseNo(Long applicationId);

    void sendSMSandEMail(final PlumberLicenseRequestDTO applicantDto, final Long applicationNo,
            final Double payAmount, final String serviceShortCode, final Organisation organisation);

    Object[] getPlumberApplicationDetail(String licNo, PlumberLicenseRequestDTO plumDto);

    PlumberLicenseResponseDTO savePlumberRenewalData(PlumberLicenseRequestDTO plumDto);

    PlumberLicenseRequestDTO savePlumberLicenseRenewDataAndAttachFile(PlumberLicenseRequestDTO requestDTO);

    Long getPlumMasId(Long applicationId);

    Long getApplicationNumByPlumId(Long plumId);

    PlumberLicenseRequestDTO populateApplicationData(Long applicationId, Long orgId, int langId,
            String serviceName, Long serviceId, double amount, Date licFromDate, Date licToDate);

    PlumberLicenseRequestDTO getValidDates(Long applicationId);

    TbLoiMas savePlumRenewalLoiData(Long applicationId, Long serviceId, Long orgId, Long userUId, String serviceName,
            Date LicTodate,Date appDate);

    PlumberLicenseRequestDTO savePlumberLicenseAndAttachFile(PlumberLicenseRequestDTO requestDTO);

    TbLoiMas loiCalculation(Long applicationId, Long serviceId, Long orgId, Long userUId, String serviceName,
            Date LicTodate);

    PlumberLicenseRequestDTO getPlumberDetailsByLicenseNumber(Long orgId, String licenseNumber);

    public byte[] generateJasperReportPDF(PlumberLicenseRequestDTO plumDto, ByteArrayOutputStream outputStream, Map oParms,
            String fileName, String menuURL, String type);

    List<PlumberLicenseRequestDTO> getAllVerifiedPlumber();
    
    List<Object[]> getPlumberLicenceDetailsForScheduler();
    PlumberLicenseRequestDTO getPlumberDetailsByRefNumber( String refNo,
           Long orgId);

	List<CFCAttachment> preparePreviewOfFileUpload(List<CFCAttachment> downloadDocs, List<DocumentDetailsVO> docs);

	PlumberLicenseRequestDTO getUnderTakingForm(PlumberLicenseRequestDTO requestDTO);


	public boolean updatePlumberDetail(PlumberLicenseRequestDTO plumDto);
	
	 /* boolean updatePlumberRenewalDetail(PlumberLicenseRequestDTO plumDto);*/

	PlumberLicenseResponseDTO saveConsultantLicenseDetails(PlumberLicenseRequestDTO requestDTO);

	PlumberLicenseRequestDTO saveConsultantLicenseAndAttachFile(PlumberLicenseRequestDTO requestDTO);

	PlumberLicenseRequestDTO consultantPopulateApplicationData(Long applicationId, Long orgId, int langId,
			String serviceName, Long serviceId, double amount, Date licFromDate, Date licToDate);

	Long getConsultantPlumMasId(Long applicationId);

	boolean executeWfActionConsultant(WorkflowTaskAction wfAction, String eventName, Long serviceId);

	boolean updatePlumberRenewalDetail(PlumberLicenseRequestDTO plumDto);

	PlumberLicenseRequestDTO saveConsultantLicenseRenewDataAndAttachFile(PlumberLicenseRequestDTO requestDTO);

	PlumberLicenseResponseDTO saveConsultantRenewalData(PlumberLicenseRequestDTO requestDTO);

	PlumberLicenseRequestDTO getConsultantPlumberDetailsByConsultantLicenseNumber(Long orgId, String licenseNumber);

	TbLoiMas saveConsultantRenewalLoiData(Long applicationId, Long serviceId, Long orgId, Long userUId,
			String serviceName, Date LicTodate, Date appDate);

	boolean updateConsultantValiDates(PlumberLicenseRequestDTO plumDto);

	PlumberLicenseRequestDTO getConsultantRenewalValidDates(Long applicationId);

	PlumberLicenseRequestDTO populateConsultantRenewalApplicationData(Long applicationId, Long orgId, int langId,
			String serviceName, Long serviceId, double amount, Date licFromDate, Date licToDate);

	Long getConsultantRenewalPlumId(Long applicationId);

	String getConsultantlicfromPlumId(Long plumId);

	HearingNoticeDTO getHearingNoticeData(String objectionNo);

	String printHearingNotice(HearingNoticeDTO hearingNoticeData);

	PlumberLicenseRequestDTO populateNewConsultantRenewalApplicationData(Long applicationId, Long orgId, int langId,
			String serviceName, Long serviceId, double amount, Date licFromDate, Date licToDate);

	boolean updateNewConsultantValiDates(PlumberLicenseRequestDTO plumDto);

	  void  updateConsultantRenewalReceiptid(Long applicationId, Long receiptId);

	NoticesDTO saveNotices(NoticesDTO noticesDTO);

	void updateNoticesReminder(NoticesDTO noticesDTO);

	
    public boolean saveAuditReceipt(AuditReceiptDTO auditReceiptDTO);

    void getAllAuditReceiptData(AuditReceiptDTO auditReceiptDTO);

	
	
	//LoiPaymentSearchDTO generateChallanJasper(LoiPaymentSearchDTO requestDTO);
}
