package com.abm.mainet.water.ui.model;

import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import javax.annotation.Resource;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.CFCApplicationAddressEntity;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.brms.datamodel.CheckListModel;
import com.abm.mainet.common.integration.brms.service.BRMSCommonService;
import com.abm.mainet.common.integration.dms.fileUpload.FileUploadUtility;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ICFCApplicationMasterService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.dto.LoiDetail;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.water.domain.PlumberMaster;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.PlumberLicenseResponseDTO;
import com.abm.mainet.water.service.DuplicatePlumberLicenseService;
import com.abm.mainet.water.service.PlumberLicenseService;

@Primary @Component
@Scope("session")
public class DuplicatePlumberLicenseModel extends AbstractFormModel implements Serializable {

	private static final long serialVersionUID = 7066690001782939196L;

	private static final Logger LOGGER = Logger.getLogger(DuplicatePlumberLicenseModel.class);

	@Autowired
	private PlumberLicenseService plumberLicenseService;

	@Autowired
	private ICFCApplicationMasterService cfcService;

	@Autowired
	private ICFCApplicationMasterService icfcApplicationMasterService;

	@Autowired
	private DuplicatePlumberLicenseService duplicatePlumberLicenseService;

	@Resource
	private ServiceMasterService iServiceMasterService;

	
	@Autowired
	private BRMSCommonService brmsCommonService;

	@Autowired
	private DepartmentService departmentService;

	private PlumberLicenseRequestDTO plumDto = new PlumberLicenseRequestDTO();

	private TbCfcApplicationMstEntity cfcEntity;

	private ApplicantDetailDTO applicantDetailDto;

	private PlumberMaster plumberMaster;

	private String serviceName;

	private Long applicationId;

	private Long plumberId;

	private String fileDownLoadPath;

	private String appovalStatus;

	private String eventName;

	private boolean hideRejection;

	private boolean loiStatus;

	private Double totalAmount;

	private String checkListNCharges;

	private List<DocumentDetailsVO> checkList;

	

	@Override
	public void populateApplicationData(final long applicationId) {
		Organisation organisation = new Organisation();
		applicantDetailDto = new ApplicantDetailDTO();
		setApplicationId(applicationId);
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		cfcEntity = icfcApplicationMasterService.getCFCApplicationByApplicationId(applicationId, orgId);
		if (null != cfcEntity) {
			applicantDetailDto.setGender(cfcEntity.getApmSex());
		}
		Long plumId = plumberLicenseService.getPlumMasId(applicationId);
		Long AppId1 = plumberLicenseService.getApplicationNumByPlumId(plumId);

		applicantDetailDto.setLangId(getUserSession().getLanguageId());

		if (this.getServiceName() != null
				&& this.getServiceName().equals(MainetConstants.WaterServiceShortCode.DUPLICATE_PLUMBER_LICENSE)) {
			setPlumberMaster(plumberLicenseService.getPlumberDetailsByAppId(AppId1, orgId));
		} else {
			setPlumberMaster(plumberLicenseService.getPlumberDetailsByAppId(applicationId, orgId));
		}

		if (null != plumberMaster) {
			plumberId = plumberMaster.getPlumId();

			final String outputPath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER
					+ MainetConstants.FILE_PATH_SEPARATOR + "SHOW_DOCS";
			setFileDownLoadPath(
					Utility.downloadedFileUrl(plumberMaster.getPlumImagePath() + MainetConstants.FILE_PATH_SEPARATOR
							+ plumberMaster.getPlumImage(), outputPath, getFileNetClient()));
		}

		ApplicantDetailDTO dto = getApplicantDetailDto();
		if (dto == null) {
			dto = new ApplicantDetailDTO();
		}
		applicantDetailDto = initializeApplicantAddressDetail(initializeApplicationDetail(dto, cfcEntity),
				cfcService.getApplicantsDetails(applicationId));

		String lookUpDesc = CommonMasterUtility
				.getNonHierarchicalLookUpObject(applicantDetailDto.getApplicantTitle(), organisation).getLookUpCode();

		plumDto.setPlumberFName(plumberMaster.getPlumFname());
		plumDto.setPlumCpdTitle(lookUpDesc);
		plumDto.setPlumberLicenceNo(plumberMaster.getPlumLicNo());
		// plumDto.setPlumLicFromDate(plumberMaster.getPlumLicFromDate());
		// plumDto.setPlumLicToDate(plumberMaster.getPlumLicToDate());
		plumDto.setPlumberMName(plumberMaster.getPlumMname());
		plumDto.setPlumberLName(plumberMaster.getPlumLname());
		plumDto.setPlumGender(applicantDetailDto.getGender());
		plumDto.setPlumContactNo(plumberMaster.getPlumContactNo());
		plumDto.setEmailId(plumberMaster.getEmailId());
		plumDto.setAadharNo(plumberMaster.getAadharNo());
		plumDto.setBuildingName(applicantDetailDto.getBuildingName());
		plumDto.setFlatBuildingNo(applicantDetailDto.getFloorNo());
		plumDto.setRoadName(applicantDetailDto.getRoadName());
		plumDto.setBlockName(applicantDetailDto.getBlockName());
		plumDto.setAreaName(applicantDetailDto.getAreaName());
		plumDto.setVillageTownSub(applicantDetailDto.getVillageTownSub());
		plumDto.setPinCode(Long.valueOf(applicantDetailDto.getPinCode()));
		plumDto.setPlumAppDate(new Date());

	}

	@Override
	public boolean saveForm() {
		PlumberLicenseResponseDTO responseDTO = new PlumberLicenseResponseDTO();
		if (hasValidationErrors()) {
			return false;
		}
		final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
				MainetConstants.STATUS.ACTIVE);
		getPlumDto().setDeptId(deptId);
		getPlumDto().setLangId(Long.valueOf(getUserSession().getLanguageId()));
		getPlumDto().setUserId(getUserSession().getEmployee().getEmpId());
		getPlumDto().setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
		this.setSuccessMessage("Application Is Saved Sucessfully");
		try {
			List<DocumentDetailsVO> docs = getCheckList();
			docs = setFileUploadMethod(docs);
			getPlumDto().setDocumentList(docs);
			responseDTO = duplicatePlumberLicenseService.saveDuplicatePlumberData(plumDto);
		} catch (final Exception e1) {
			throw new FrameworkException(
					"Sorry,Your application for Duplicate Plumber has not been saved due to some technical problem.",
					e1);
		}
		return true;
	}

	public List<DocumentDetailsVO> setFileUploadMethod(final List<DocumentDetailsVO> docs) {
		final Map<Long, String> listOfString = new HashMap<>();
		final Map<Long, String> fileName = new HashMap<>();
		if ((FileUploadUtility.getCurrent().getFileMap() != null)
				&& !FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
			for (final Iterator<Entry<Long, Set<File>>> it = FileUploadUtility.getCurrent().getFileMap().entrySet()
					.iterator(); it.hasNext();) {
				final Entry<Long, Set<File>> entry = it.next();
				if (entry.getKey().longValue() == 0) {
					it.remove();
					break;
				}
			}

			for (final Map.Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent().getFileMap().entrySet()) {
				final List<File> list = new ArrayList<>(entry.getValue());
				for (final File file : list) {
					try {
						final Base64 base64 = new Base64();
						final String bytestring = base64.encodeToString(FileUtils.readFileToByteArray(file));
						fileName.put(entry.getKey(), file.getName());
						listOfString.put(entry.getKey(), bytestring);
					} catch (final IOException e) {
						LOGGER.error("Exception has been occurred in file byte to string conversions", e);
						throw new FrameworkException("Exception has been occurred in file byte to string conversions", e);
					}
				}
			}
		}
		if (!docs.isEmpty() && !listOfString.isEmpty()) {
			for (final DocumentDetailsVO d : docs) {
				final long count = d.getDocumentSerialNo();
				if (listOfString.containsKey(count) && fileName.containsKey(count)) {
					d.setDocumentByteCode(listOfString.get(count));
					d.setDocumentName(fileName.get(count));
				}
			}
		}
		return docs;
	}

	private ApplicantDetailDTO initializeApplicantAddressDetail(final ApplicantDetailDTO dto,
			final CFCApplicationAddressEntity addressEntity) {
		dto.setMobileNo(addressEntity.getApaMobilno());
		dto.setEmailId(addressEntity.getApaEmail());
		dto.setFloorNo(addressEntity.getApaFloor());
		dto.setBuildingName(addressEntity.getApaBldgnm());
		dto.setRoadName(addressEntity.getApaRoadnm());
		dto.setAreaName(addressEntity.getApaAreanm());
		dto.setVillageTownSub(addressEntity.getApaCityName());
		dto.setBlockName(addressEntity.getApaBlockName());
		if (addressEntity.getApaPincode() != null) {
			dto.setPinCode(Long.toString(addressEntity.getApaPincode()));
		}
		return dto;
	}

	private ApplicantDetailDTO initializeApplicationDetail(final ApplicantDetailDTO dto,
			final TbCfcApplicationMstEntity entity) {
		dto.setApplicantTitle(entity.getApmTitle());
		dto.setApplicantFirstName(entity.getApmFname());
		dto.setApplicantMiddleName(entity.getApmMname());
		dto.setApplicantLastName(entity.getApmLname());
		if (entity.getApmBplNo() != null) {
			dto.setBplNo(entity.getApmBplNo());
			dto.setIsBPL(MainetConstants.PlumberLicense.YES);
		} else {
			dto.setIsBPL(MainetConstants.PlumberLicense.NO);
		}
		if (entity.getApmUID() != null) {
			dto.setAadharNo(entity.getApmUID().toString());
		}
		return dto;
	}

	public void getDuplicatePlumberDetails(Long applicationNumber) {
		setApplicationId(applicationNumber);
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		Long plumId = duplicatePlumberLicenseService.getPlumberMasterPlumId(applicationNumber, orgId);
		if (plumId != null) {
			final List<PlumberLicenseRequestDTO> plumberLicenseRequestDTO = duplicatePlumberLicenseService.getPlumberDetailsByPlumId(plumId, orgId,applicationNumber);
			if (plumberLicenseRequestDTO != null && !plumberLicenseRequestDTO.isEmpty()) {
				this.setPlumDto(plumberLicenseRequestDTO.get(0));
			}
		}

	}

	public boolean callWorkflow(String formUrl, String desgName) {
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
		Employee emp = UserSession.getCurrent().getEmployee();
		workFlowActionDto.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
		workFlowActionDto.setEmpId(emp.getEmpId());
		return duplicatePlumberLicenseService.saveDecision(formUrl, desgName, orgId, emp, workFlowActionDto,
				getPlumDto());
	}

	public void findApplicableCheckListAndCharges(final long serviceId, final long orgId, final String serviceCode) {

		// [START] BRMS call initialize model
		final WSRequestDTO dto = new WSRequestDTO();
		dto.setModelName("ChecklistModel");
		final WSRequestDTO initDTO = new WSRequestDTO();
		initDTO.setModelName(MainetConstants.NewWaterServiceConstants.CHECKLIST_WATERRATEMASTER_MODEL);
		WSResponseDTO response = brmsCommonService.initializeModel(initDTO);
		if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
			setCheckListNCharges(MainetConstants.FlagY);
			final List<Object> checklistModel = RestClient.castResponse(response, CheckListModel.class, 0);

			final CheckListModel checkListModel2 = (CheckListModel) checklistModel.get(0);

			checkListModel2.setOrgId(orgId);
			checkListModel2.setServiceCode(serviceCode);
			checkListModel2.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
			checkListModel2.setNoOfDays(0l);
			dto.setDataModel(checkListModel2);
			WSResponseDTO checklistRespDto = brmsCommonService.getChecklist(dto);
			if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(checklistRespDto.getWsStatus())
					|| MainetConstants.CommonConstants.NA.equalsIgnoreCase(checklistRespDto.getWsStatus())) {

				if (!MainetConstants.CommonConstants.NA.equalsIgnoreCase(checklistRespDto.getWsStatus())) {
					List<DocumentDetailsVO> checkListList = Collections.emptyList();
					checkListList = (List<DocumentDetailsVO>) checklistRespDto.getResponseObj();
					long cnt = 1;
					for (final DocumentDetailsVO doc : checkListList) {
						doc.setDocumentSerialNo(cnt);
						cnt++;
					}
					if ((checkListList != null) && !checkListList.isEmpty()) {
						setCheckList(checkListList);
					}
				}

			} else {
				throw new FrameworkException(
						"Problem while checking Application level charges and Checklist applicable or not.");
			}
		} else {
			throw new FrameworkException(
					"Problem while checking Application level charges and Checklist applicable or not.");
		}
	}

	public PlumberLicenseRequestDTO getPlumDto() {
		return plumDto;
	}

	public void setPlumDto(PlumberLicenseRequestDTO plumDto) {
		this.plumDto = plumDto;
	}

	public TbCfcApplicationMstEntity getCfcEntity() {
		return cfcEntity;
	}

	public void setCfcEntity(TbCfcApplicationMstEntity cfcEntity) {
		this.cfcEntity = cfcEntity;
	}

	public ApplicantDetailDTO getApplicantDetailDto() {
		return applicantDetailDto;
	}

	public void setApplicantDetailDto(ApplicantDetailDTO applicantDetailDto) {
		this.applicantDetailDto = applicantDetailDto;
	}

	public PlumberMaster getPlumberMaster() {
		return plumberMaster;
	}

	public void setPlumberMaster(PlumberMaster plumberMaster) {
		this.plumberMaster = plumberMaster;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public Long getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(Long applicationId) {
		this.applicationId = applicationId;
	}

	public Long getPlumberId() {
		return plumberId;
	}

	public void setPlumberId(Long plumberId) {
		this.plumberId = plumberId;
	}

	public String getFileDownLoadPath() {
		return fileDownLoadPath;
	}

	public void setFileDownLoadPath(String fileDownLoadPath) {
		this.fileDownLoadPath = fileDownLoadPath;
	}

	public String getAppovalStatus() {
		return appovalStatus;
	}

	public void setAppovalStatus(String appovalStatus) {
		this.appovalStatus = appovalStatus;
	}

	public String getEventName() {
		return eventName;
	}

	public void setEventName(String eventName) {
		this.eventName = eventName;
	}

	public boolean isHideRejection() {
		return hideRejection;
	}

	public void setHideRejection(boolean hideRejection) {
		this.hideRejection = hideRejection;
	}

	public boolean isLoiStatus() {
		return loiStatus;
	}

	public void setLoiStatus(boolean loiStatus) {
		this.loiStatus = loiStatus;
	}

	public Double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getCheckListNCharges() {
		return checkListNCharges;
	}

	public void setCheckListNCharges(String checkListNCharges) {
		this.checkListNCharges = checkListNCharges;
	}

	public List<DocumentDetailsVO> getCheckList() {
		return checkList;
	}

	public void setCheckList(List<DocumentDetailsVO> checkList) {
		this.checkList = checkList;
	}

	
}
