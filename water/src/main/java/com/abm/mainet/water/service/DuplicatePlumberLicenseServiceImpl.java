package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.MathContext;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.ws.rs.POST;
import javax.ws.rs.Path;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.cfc.loi.dto.TbLoiMas;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.RequestDTO;
import com.abm.mainet.common.service.ApplicationService;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.SeqGenFunctionUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.dto.LoiDetail;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.common.workflow.service.IWorkflowExecutionService;
import com.abm.mainet.common.workflow.service.IWorkflowTyepResolverService;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;
import com.abm.mainet.water.dao.DuplicatePlumberLicenseRepository;
import com.abm.mainet.water.dao.PlumberLicenseRepository;
import com.abm.mainet.water.domain.PlumberMaster;
import com.abm.mainet.water.domain.TbDuplicatePlumberLicenseEntity;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.PlumberLicenseResponseDTO;
import com.abm.mainet.water.repository.TbWtDuplicatePlumberLicenseRepository;

import io.swagger.annotations.Api;

@Primary @Service
@WebService(endpointInterface = "com.abm.mainet.water.service.DuplicatePlumberLicenseService")
@Api(value = "/duplicateplumberlicenseservice")
@Path("/duplicateplumberlicenseservice")
public class DuplicatePlumberLicenseServiceImpl implements DuplicatePlumberLicenseService {

	@Autowired
	DuplicatePlumberLicenseRepository duplicatePlumberLicenseRepository;

	@Resource
	private IWorkflowTyepResolverService iWorkflowTyepResolverService;

	@Resource
	private ServiceMasterService serviceMasterService;

	@Resource
	private IWorkflowExecutionService iWorkflowExecutionService;

	@Resource
	PlumberLicenseRepository plumberLicenseRepository;

	@Autowired
	private IFileUploadService fileUploadService;

	@Resource
	private CommonService commonService;

	@Autowired
	private ApplicationService applicationService;

	@Autowired
	private TbWtDuplicatePlumberLicenseRepository tbWtDuplicatePlumberLicenseRepository;

	@Autowired
	private PlumberLicenseService plumberLicenseService;

	@Autowired
	private ISMSAndEmailService ismsAndEmailService;

	@Autowired
	private IWorkflowActionService iWorkflowActionService;
	
	@Autowired
	private IChecklistVerificationService iChecklistVerificationService;
	
	 @Resource
	 private SeqGenFunctionUtility seqGenFunctionUtility;

	private static final Logger LOGGER = Logger.getLogger(DuplicatePlumberLicenseServiceImpl.class);

	@Override
	@POST
	@Path("/saveduplicateplumberlicense")
	public PlumberLicenseResponseDTO saveDuplicatePlumberData(PlumberLicenseRequestDTO requestDTO) {
		Organisation organisation = new Organisation();
		PlumberLicenseRequestDTO saveDuplicateData = saveDuplicatePlumberLicenseAndAttachFile(requestDTO);
		organisation.setOrgid(requestDTO.getOrgId());
		final PlumberLicenseResponseDTO responseDTO = new PlumberLicenseResponseDTO();
		responseDTO.setStatus(MainetConstants.Req_Status.SUCCESS);
		responseDTO.setApplicationId(saveDuplicateData.getApplicationId());
		if (PrefixConstants.NewWaterServiceConstants.SUCCESS.equals(responseDTO.getStatus())) {
			plumberLicenseService.initiateWorkFlowForFreeService(saveDuplicateData);
		}

		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		String fileName = MainetConstants.PlumberJasperFiles.DUP_PLUM_UNDERTAKING.getColDescription();
		// String jrxmlName =
		// MainetConstants.PlumberJasperFiles.PLUM_SUB_APP_REPORT.getColDescription();
		String menuURL = MainetConstants.URLBasedOnShortCode.DPL.getUrl();
		String type = PrefixConstants.SMS_EMAIL_ALERT_TYPE.SUBMITTED;
		final String jrxmlFileLocation = Filepaths.getfilepath() + "jasperReport" + MainetConstants.FILE_PATH_SEPARATOR;

		Map oParms = new HashMap();
		oParms.put("plum_id", saveDuplicateData.getPlumberId().toString());
	/*	oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
		oParms.put("apm_application_id", saveDuplicateData.getApplicationId().toString());*/
		generateJasperReportPDF(saveDuplicateData, outputStream, oParms, fileName, menuURL, type);
		/*
		 * plumberLicenseService.sendSMSandEMail(requestDTO,
		 * saveDuplicateData.getApplicationId(), null,
		 * MainetConstants.WaterServiceShortCode.DUPLICATE_PLUMBER_LICENSE,
		 * organisation);
		 */ return responseDTO;
	}

	@Override
	@Transactional(readOnly = true)
	public Long getPlumberMasterPlumId(Long applicationId, Long orgid) {
		Long plumId = duplicatePlumberLicenseRepository.findDuplicatePlumberIdByApplicationNumber(applicationId, orgid);
		PlumberLicenseRequestDTO plumDto = new PlumberLicenseRequestDTO();
		plumDto.setPlumberId(plumId);
		return plumId;
	}

	@Override
	@Transactional(readOnly = true)
	public List<PlumberLicenseRequestDTO> getPlumberDetailsByPlumId(Long plumberId, Long orgId, Long applicationNumber) {
		Organisation organisation = new Organisation();
		final List<PlumberMaster> list = duplicatePlumberLicenseRepository.getPlumberDetailsByPlumId(plumberId, orgId);
		final List<PlumberLicenseRequestDTO> plumRequestDto = new ArrayList<>();
		PlumberLicenseRequestDTO plumDto = new PlumberLicenseRequestDTO();
		if ((null != list) && !list.isEmpty()) {
			PlumberMaster plumberMaster = list.get(0);
			if (plumberMaster.getApplicantTitle() != null) {
				String titleCode = CommonMasterUtility
						.getNonHierarchicalLookUpObject(plumberMaster.getApplicantTitle(), organisation)
						.getLookUpCode();
				plumDto.setPlumCpdTitle(titleCode);
			}
			if (plumberMaster.getPlumSex() != null) {
				String genderCode = CommonMasterUtility
						.getNonHierarchicalLookUpObject(plumberMaster.getPlumSex(), organisation).getLookUpCode();
				plumDto.setPlumGender(genderCode);
			}
			plumDto.setPlumberFName(plumberMaster.getPlumFname());
			// plumDto.setPlumberFName(plumberMaster.getPlumFname());
			// plumDto.setApplicantTitle(plumberMaster.getApplicantTitle());
			plumDto.setPlumberLicenceNo(plumberMaster.getPlumLicNo());
			plumDto.setPlumberMName(plumberMaster.getPlumMname());
			plumDto.setPlumberLName(plumberMaster.getPlumLname());
			plumDto.setPlumberId(plumberMaster.getPlumId());
			plumDto.setPlumContactNo(plumberMaster.getPlumContactNo());
			plumDto.setEmailId(plumberMaster.getEmailId());
			plumDto.setAadharNo(plumberMaster.getAadharNo());
			plumDto.setApplicationId(plumberMaster.getApmApplicationId());
			plumDto.setPlumAddress(plumberMaster.getPlumAddress());
			plumDto.setPlumAppDate(new Date());
		}

		Object[] reciptMas = plumberLicenseRepository.getLicenseDetail(plumDto.getPlumberLicenceNo());
		if (reciptMas != null) {
			if (reciptMas[0] != null) {
				plumDto.setPlumberId(Long.valueOf(reciptMas[0].toString()));
			}
			if (reciptMas[1] != null) {
				plumDto.setApplicationId(Long.valueOf(reciptMas[1].toString()));
			}
			if (reciptMas[2] != null) {
				plumDto.setPlumLicFromDate((Date) reciptMas[2]);
			}
			if (reciptMas[3] != null) {

				plumDto.setPlumLicToDate((Date) reciptMas[3]);
			}
			if (plumDto.getPlumberId() != null) {
				Object[] renewMas = plumberLicenseRepository.getRenewDetail(plumDto.getPlumberId());
				if (renewMas != null) {
					if (renewMas[0] != null) {
						plumDto.setPlumLicFromDate((Date) renewMas[0]);
					}
					if (renewMas[1] != null) {
						plumDto.setPlumLicToDate((Date) renewMas[1]);
					}
				}
			}
		}
		//plumDto.setUploadedDocumentList(iChecklistVerificationService.getDocumentUploaded(applicationNumber,orgId));
		plumDto.setUploadedDocumentList(iChecklistVerificationService.getUploadedDocumentByDocumentStatus(applicationNumber, MainetConstants.Y_FLAG,orgId)); 
		plumRequestDto.add(plumDto);
		return plumRequestDto;
	}

	@Override
	@Transactional
	public void updateApprovalStatus(Long applicationNumber, String appovalStatus, Date date) {
		duplicatePlumberLicenseRepository.updateApprovalStatus(applicationNumber, appovalStatus, date);
	}

	@Override
	@Transactional(readOnly = true)
	public TbDuplicatePlumberLicenseEntity findLatestDuplicateLicenseByPlumId(Long plumId, Long orgid) {

		return duplicatePlumberLicenseRepository.findLatestDuplicateLicenseByPlumId(plumId, orgid);
	}

	@Override
	@Transactional
	public Object[] getPlumberApplicationDetail(String licNo, PlumberLicenseRequestDTO plumDto) {
		// TODO Auto-generated method stub
		Object[] reciptMas = plumberLicenseRepository.getLicenseDetail(licNo);
		if (reciptMas != null) {
			if (reciptMas[0] != null) {
				plumDto.setPlumberId(Long.valueOf(reciptMas[0].toString()));
			}
			if (reciptMas[1] != null) {
				plumDto.setApplicationId(Long.valueOf(reciptMas[1].toString()));
			}
			if (reciptMas[2] != null) {
				plumDto.setPlumLicFromDate((Date) reciptMas[2]);
			}
			if (reciptMas[3] != null) {
				plumDto.setPlumLicToDate((Date) reciptMas[3]);
			}
			if (plumDto.getPlumberId() != null) {
				Object[] renewMas = plumberLicenseRepository.getRenewDetail(plumDto.getPlumberId());
				if (renewMas != null) {
					if (renewMas[0] != null) {
						plumDto.setPlumRenewToDate((Date) renewMas[0]);
					}
					if (renewMas[1] != null) {
						plumDto.setPlumRenewFromDate((Date) renewMas[1]);
					}
				}
			}
		}
		return reciptMas;
	}

	@Override
	@Transactional
	public PlumberLicenseRequestDTO saveDuplicatePlumberLicenseAndAttachFile(PlumberLicenseRequestDTO requestDTO) {

		final RequestDTO applicantDetailDTO = new RequestDTO();
		applicantDetailDTO.setTitleId(requestDTO.getApplicantTitle());
		applicantDetailDTO.setfName(requestDTO.getPlumberFName());
		applicantDetailDTO.setmName(requestDTO.getPlumberMName());
		applicantDetailDTO.setlName(requestDTO.getPlumberLName());
		applicantDetailDTO.setMobileNo(requestDTO.getPlumContactNo());
		applicantDetailDTO.setEmail(requestDTO.getEmailId());
		applicantDetailDTO.setAreaName(requestDTO.getAreaName());
		applicantDetailDTO.setFlatBuildingNo(requestDTO.getFlatBuildingNo());
		applicantDetailDTO.setBlockName(requestDTO.getBlockName());
		applicantDetailDTO.setCityName(requestDTO.getVillageTownSub());
		applicantDetailDTO.setPincodeNo(requestDTO.getPinCode());
		applicantDetailDTO.setServiceId(requestDTO.getServiceId());
		applicantDetailDTO.setDeptId(requestDTO.getDeptId());
		applicantDetailDTO.setUserId(requestDTO.getUserId());
		applicantDetailDTO.setOrgId(requestDTO.getOrgId());
		applicantDetailDTO.setLangId((long) requestDTO.getLangId());
		applicantDetailDTO.setPayStatus(MainetConstants.FlagF);

		final Organisation organisation = new Organisation();
		organisation.setOrgid(requestDTO.getOrgId());
		applicantDetailDTO.setGender(requestDTO.getPlumGender());
		if ((null != requestDTO.getAadharNo()) && !MainetConstants.BLANK.equals(requestDTO.getAadharNo())) {
			final String aadhar = requestDTO.getAadharNo().replaceAll("\\s+", MainetConstants.BLANK);
			final Long aadhaarNo = Long.parseLong(aadhar);
			applicantDetailDTO.setUid(aadhaarNo);
		}
		  final Long SeqNo = seqGenFunctionUtility.generateSequenceNo(MainetConstants.PlumberLicense.TB_CFC_APPLICATION_MST_TABLE.MODULE,
	                MainetConstants.PlumberLicense.TB_CFC_APPLICATION_MST_TABLE.TABLE, MainetConstants.PlumberLicense.TB_CFC_APPLICATION_MST_TABLE.COLUMN,
	                requestDTO.getOrgId(), MainetConstants.RECEIPT_MASTER.Reset_Type, null);
	        
	        SimpleDateFormat formatter = new SimpleDateFormat("ddMMyyyy");
	        String strDate= formatter.format(new Date());
	        final String refNo = MainetConstants.HE+MainetConstants.WINDOWS_SLASH+MainetConstants.WaterServiceShortCode.DUPLICATE_PLUMBER_LICENSE+MainetConstants.WINDOWS_SLASH+SeqNo+MainetConstants.WINDOWS_SLASH+strDate;
	        applicantDetailDTO.setReferenceId(refNo);
	        requestDTO.setRefNum(refNo);
		
	        final Long applicationId = applicationService.createApplication(applicantDetailDTO);
		requestDTO.setApplicationId(applicationId);
		
		

		// Save Duplicate Plumber License Details.......

		TbDuplicatePlumberLicenseEntity entity = new TbDuplicatePlumberLicenseEntity();
		entity.setApmApplicationId(requestDTO.getApplicationId());
		entity.setPlumId(requestDTO.getPlumberId());
		entity.setIssueDate(new Date());
		entity.setOrgId(requestDTO.getOrgId());
		entity.setCreatedBy(requestDTO.getUserId());
		entity.setCreatedDate(new Date());
		entity.setLgIpMac(requestDTO.getLgIpMac());
		entity.setApprovalFlag(MainetConstants.FlagP);
		tbWtDuplicatePlumberLicenseRepository.save(entity);
		applicantDetailDTO.setApplicationId(applicationId);
		if ((requestDTO.getDocumentList() != null) && !requestDTO.getDocumentList().isEmpty()) {
			fileUploadService.doFileUpload(requestDTO.getDocumentList(), applicantDetailDTO);
		}
		return requestDTO;
	}

	@Override
	@Transactional(readOnly=true)
	public byte[] generateJasperReportPDF(PlumberLicenseRequestDTO plumDto, ByteArrayOutputStream outputStream,
			Map oParms, String fileName, final String menuURL, final String type) {
		// TODO Auto-generated method stub
		Organisation organisation = new Organisation();
		organisation.setOrgid(plumDto.getOrgId());
		//FileOutputStream fos = null;
		File someFile = null;
		final SMSAndEmailDTO dto = new SMSAndEmailDTO();
		byte[] bytes = plumberLicenseRepository.generateJasperReportPDF(plumDto, outputStream, oParms, fileName);
		try {
			if (bytes.length > 1) {
				String genFilName = fileName.substring(0, fileName.length() - 6);
				final String pdfNameGenarated = Filepaths.getfilepath() + MainetConstants.PDFFOLDERNAME
						+ MainetConstants.FILE_PATH_SEPARATOR + genFilName + "_" + +plumDto.getApplicationId() + "_"
						+ Utility.getTimestamp() + MainetConstants.PDF_EXTENSION;
				someFile = new File(pdfNameGenarated);

				Utility.writeOutputStream(someFile, bytes);

				// String serviceShortCode =
				// MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE;
				dto.setReferenceNo(plumDto.getRefNum());
				//USER ID ADDED IN SMSEMAIL DTO..BECAUSE OF THIS SMS AND EMAIL NOT SEND
				dto.setUserId(plumDto.getUserId());
				dto.setAppNo(plumDto.getApplicationId().toString());
				dto.setEmail(plumDto.getEmailId());
				dto.setMobnumber(plumDto.getPlumContactNo());
				dto.setLangId(Integer.parseInt(plumDto.getLangId().toString()));
				dto.setAppName(
						plumDto.getPlumberFName() + "" + plumDto.getPlumberMName() + "" + plumDto.getPlumberLName());
				dto.getFilesForAttach().add(someFile);
				dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
				ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER, menuURL, type, dto,
						organisation, Integer.parseInt(plumDto.getLangId().toString()));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {System.out.println("inside finally block");
			/*if (fos != null) {
				try {
					fos.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}*/
		}
		return bytes;
	}

	@Override
	@Transactional
	public void updateAuthStatus(String authStatus, Long authBy, Date authDate, Long applicationId, Long orgId) {
		plumberLicenseRepository.updateAuthStatus(authStatus, authBy, authDate, applicationId, orgId);
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public boolean getchecklistStatusInApplicationMaster(Long plumId, Long orgid) {
		TbDuplicatePlumberLicenseEntity duplicatePlumberDetails = duplicatePlumberLicenseRepository
				.findLatestDuplicateLicenseByPlumId(plumId, orgid);// findLatestDuplicateLicenseByPlumId(plumId, orgid);
		boolean checkListFlag = false;
		String chckFlag = null;
		if (duplicatePlumberDetails != null) {
			Object result = duplicatePlumberLicenseRepository.getchecklistStatusInApplicationMaster(
					duplicatePlumberDetails.getApmApplicationId(), duplicatePlumberDetails.getOrgId());
			if (result != null) {
				chckFlag = result.toString();
				if (duplicatePlumberDetails.getApprovalFlag() != null) {
					if (duplicatePlumberDetails.getApprovalFlag().equals("P") && chckFlag.equals("N")) {
						checkListFlag = false;
					} else {
						if (duplicatePlumberDetails.getApprovalFlag().equals("P") && chckFlag.equals("Y")) {
							checkListFlag = true;
						}
					}
				}
			} else {
				if (duplicatePlumberDetails.getApprovalFlag().equals("P") && chckFlag == null) {
					checkListFlag = true;
				}
			}
		}
		return checkListFlag;
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public boolean saveDecision(String formUrl, String desgName, Long orgId, Employee emp,
			WorkflowTaskAction workFlowActionDto, PlumberLicenseRequestDTO plumDto) {

		ServiceMaster sm = serviceMasterService
				.getServiceMasterByShortCode(MainetConstants.WaterServiceShortCode.DUPLICATE_PLUMBER_LICENSE, orgId);

		if (desgName != null && desgName.equals(MainetConstants.Water.AO)
				&& workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {

			updateAuthStatus(MainetConstants.Water.APPROVAL_STATUS_APPROVED, workFlowActionDto.getEmpId(), new Date(),
					workFlowActionDto.getApplicationId(), workFlowActionDto.getOrgId());
			updateApprovalStatus(workFlowActionDto.getApplicationId(), MainetConstants.Water.APPROVAL_STATUS_APPROVED,
					new Date());

			/* LOI Generation Start */

			List<LoiDetail> loiDetails = new ArrayList<>(0);
			LoiDetail loi = new LoiDetail();
			TbLoiMas loiMas = plumberLicenseService.loiCalculation(workFlowActionDto.getApplicationId(),
					sm.getSmServiceId(), orgId, workFlowActionDto.getEmpId(),
					MainetConstants.WaterServiceShortCode.DUPLICATE_PLUMBER_LICENSE, plumDto.getPlumLicToDate());
			
			if(loiMas!=null && loiMas.getLoiNo()!=null) {
			plumDto.setLoiStatus(MainetConstants.SUCCESS);
			loi.setLoiNumber(loiMas.getLoiNo());
			}else {
				plumDto.setLoiStatus(MainetConstants.FAILED);
			}
			loi.setIsApprovalLetterGenerationApplicable(false);
			loi.setIsComplianceApplicable(false);
			loi.setLoiPaymentApplicable(true);
			
			loiDetails.add(loi);
			workFlowActionDto.setLoiDetails(loiDetails);
			

			/* LOI Generation End */

		} else if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)) {
			updateAuthStatus(MainetConstants.Water.APPROVAL_STATUS_REJECT, workFlowActionDto.getEmpId(), new Date(),
					workFlowActionDto.getApplicationId(), workFlowActionDto.getOrgId());
			updateApprovalStatus(workFlowActionDto.getApplicationId(), MainetConstants.Water.APPROVAL_STATUS_REJECT,
					new Date());
		} else {
			updateApprovalStatus(workFlowActionDto.getApplicationId(), MainetConstants.Water.APPROVAL_STATUS_PENDING,
					new Date());
		}

		iWorkflowActionService.updateWorkFlow(workFlowActionDto, emp, orgId, sm.getSmServiceId());

		return true;
	}

		@Override
	    @Transactional
	    public void sendSMSandEMail(PlumberLicenseRequestDTO applicantDto, Long applicationNo,
	            String serviceShortCode, Organisation organisation) {
	        // TODO Auto-generated method stub
	        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
	        dto.setAppNo(applicationNo.toString());
	        dto.setEmail(applicantDto.getEmailId());
	        dto.setMobnumber(applicantDto.getPlumContactNo());
	        dto.setLangId(Integer.parseInt(applicantDto.getLangId().toString()));
	        dto.setAppName(applicantDto.getPlumberFName() + "" + applicantDto.getPlumberMName() + ""
	                + applicantDto.getPlumberLName());
	        dto.setReferenceNo(applicantDto.getRefNum());
	        dto.setDate(new Date());
	        dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
	        dto.setUserId(applicantDto.getUserId());
	        ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER,
	                MainetConstants.URLBasedOnShortCode.valueOf(serviceShortCode).getUrl(),
	                PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL, dto, organisation,
	                Integer.parseInt(applicantDto.getLangId().toString()));
	    }
}
