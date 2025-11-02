package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.cfc.challan.domain.ChallanMaster;
import com.abm.mainet.cfc.challan.dto.ChallanReceiptPrintDTO;
import com.abm.mainet.cfc.challan.service.IChallanService;
import com.abm.mainet.cfc.challan.ui.validator.CommonOfflineMasterValidator;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.CFCApplicationAddressEntity;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.integration.dms.fileUpload.FileUploadUtility;
import com.abm.mainet.common.integration.dto.ChargeDetailDTO;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.master.repository.TbCfcApplicationAddressJpaRepository;
import com.abm.mainet.common.master.repository.TbCfcApplicationMstJpaRepository;
import com.abm.mainet.common.service.ICFCApplicationMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.ui.validator.CommonApplicantDetailValidator;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.ui.validator.CheckerActionValidator;
import com.abm.mainet.water.domain.TBCsmrrCmdMas;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.AdditionalOwnerInfoDTO;
import com.abm.mainet.water.dto.NewWaterConnectionReqDTO;
import com.abm.mainet.water.dto.NewWaterConnectionResponseDTO;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.TbKLinkCcnDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.service.WaterServiceMapper;
import com.abm.mainet.water.ui.validator.NewWaterConnectionFormValidator;

@Primary @Component
@Scope("session")
public class NewWaterConnectionFormModel extends AbstractFormModel {

    private static final long serialVersionUID = -7087904014932198341L;

    private TbWtCsmrInfoDTO csmrInfo = new TbWtCsmrInfoDTO();
    private List<TbKLinkCcnDTO> linkDetails = null;

    private TBCsmrrCmdMas csmrrCmd = new TBCsmrrCmdMas();

    private ApplicantDetailDTO applicantDetailDto = new ApplicantDetailDTO();
    
	//added for generate supplementary bill challan
    ReceivableDemandEntryDTO receivableDemandEntryDto = new ReceivableDemandEntryDTO();

    private String scrutinyFlag;

    private String serviceName;
    
    private String serviceShrtName;

    private String serviceDuration;

    private String siteAddress;

    @Autowired
    private NewWaterConnectionService waterService;

    @Autowired
    private ICFCApplicationMasterService cfcService;

    @Autowired
    private WaterServiceMapper waterMapper;

    @Resource
    private TbCfcApplicationAddressJpaRepository tbCfcApplicationAddressJpaRepository;

    @Resource
    private TbCfcApplicationMstJpaRepository tbCfcApplicationMstJpaRepository;

    @Resource
    private WaterCommonService waterCommonService;

    private boolean scrutinyApplicable = false;

    private String plumberNo;

    private Long serviceId;

    private Long orgId;

    private Long deptId;

    private Long langId;

    private String noOfFamilyorUser;

    private List<DocumentDetailsVO> checkList = new ArrayList<>();

    private List<CFCAttachment> documentList = new ArrayList<>();

    private Double charges = 0.0d;

    private String free = "O";

    private Map<Long, Double> chargesMap = new HashMap<>();

    private boolean isDocumentSubmitted;

    private NewWaterConnectionReqDTO reqDTO = new NewWaterConnectionReqDTO();

    private NewWaterConnectionResponseDTO responseDTO = new NewWaterConnectionResponseDTO();

    private List<ChargeDetailDTO> chargesInfo;

    private int rowCount;

    private boolean authView;

    private String saveMode = MainetConstants.NewWaterServiceConstants.NO;

    private String isBillingSame = MainetConstants.NewWaterServiceConstants.YES;

    private String isConsumerSame = MainetConstants.NewWaterServiceConstants.YES;

    private List<DocumentDetailsVO> checkListForPreview = new ArrayList<>();

    private List<LookUp> location = null;
    List<PlumberLicenseRequestDTO> plumberList = null;
    
    private String slumNonSlum;
    
    private String prior2001Conn;
    
    private String oldReceiptNo;

    @Resource
    private IChallanService iChallanService;

    private ServiceMaster serviceMaster = null;
    
    private List<CFCAttachment> attachmentList = new ArrayList<>(0);
    private List<LookUp> documentsList = new ArrayList<>();
    private String path;
    private int fileSize;
    
    private List<String> remarkList = new ArrayList<>();

    private List<String> desgnNameList = new ArrayList<>();

    @Override
    public void populateApplicationData(final long applicationId) {

        setApmApplicationId(applicationId);
        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        setOrgId(orgId);
        NewWaterConnectionReqDTO reqDto = waterService.fetchApplicationDataForViewAndScrutiny(applicationId, orgId);
        setApplicantDetailDto(reqDto.getApplicantDTO());
        setCsmrInfo(reqDto.getCsmrInfo());
        setScrutinyFlag(MainetConstants.FlagY);
        setAuthView(true);
    }

    @Override
    public String getConnectioNo(final long applicationid, final long serviceid) {

        final String connectionString = waterService.setConnectionNoDetails(applicationid,
                UserSession.getCurrent().getOrganisation().getOrgid(), serviceid,
                UserSession.getCurrent().getEmployee().getEmpId());
        return connectionString;
    }

    @Override
    protected final String findPropertyPathPrefix(final String parentCode) {

        switch (parentCode) {

        case PrefixConstants.NewWaterServiceConstants.TRF:
            return "csmrInfo.csTrmGroup";

        case PrefixConstants.NewWaterServiceConstants.WWZ:
            if (isAuthView()) {
                return "csmrInfo.codDwzid";
            } else {
                return "applicantDetailDto.dwzid";
            }

        case PrefixConstants.WATERMODULEPREFIX.CCG:
            return "csmrInfo.csCcncategory";

        }
        return null;
    }

    @Override
    public boolean saveForm() {
        final TbWtCsmrInfoDTO csmrInfo = getCsmrInfo();
        csmrInfo.setPmPropNo(getReqDTO().getPropertyNo());
        final TbWtCsmrInfoDTO savedMaster = waterCommonService.getApplicantInformationById(getCsmrInfo().getApmApplicationId(),
                getCsmrInfo().getOrgId());
        final List<AdditionalOwnerInfoDTO> existingOwnerList = savedMaster.getOwnerList();
        final List<AdditionalOwnerInfoDTO> updatedOwnerList = getCsmrInfo().getOwnerList();
        updateAuditFields(csmrInfo);
        if (existingOwnerList != null && !existingOwnerList.isEmpty()) {
            for (final AdditionalOwnerInfoDTO owner : existingOwnerList) {
                owner.setIsDeleted(PrefixConstants.NewWaterServiceConstants.YES);
                owner.setUpdatedBy(UserSession.getCurrent().getEmployee().getEmpId());
                owner.setUpdatedDate(new Date());
            }
        }
        updatedOwnerList.addAll(existingOwnerList);
        getCsmrInfo().setOwnerList(updatedOwnerList);
        CFCApplicationAddressEntity cfcAddress = cfcService.getApplicantsDetails(csmrInfo.getApmApplicationId());
        TbCfcApplicationMstEntity cfcApplicationMst = cfcService.getCFCApplicationByApplicationId(csmrInfo.getApmApplicationId(),
                orgId);
        setApplicantDetails(cfcAddress, cfcApplicationMst);
        final TbWtCsmrInfoEntity master = waterMapper.mapTbKCsmrInfoDTOToTbKCsmrInfoEntity(csmrInfo);
        if (scrutinyApplicable) {
            waterCommonService.updateCsmrInfo(master, null);
        } else {
            final String connectionNo = waterService.generateWaterConnectionNumber(master.getApmApplicationId(), getServiceId(),
                    getOrgId(), master.getLocId());
            master.setCsCcn(connectionNo);
            waterCommonService.updateCsmrInfo(master, null);
        }

        tbCfcApplicationAddressJpaRepository.save(cfcAddress);
        tbCfcApplicationMstJpaRepository.save(cfcApplicationMst);

        final List<AdditionalOwnerInfoDTO> tempOwnerList = new ArrayList<>();
        final List<TbKLinkCcnDTO> tempLinkList = new ArrayList<>();
        for (final AdditionalOwnerInfoDTO owner : csmrInfo.getOwnerList()) {
            if ((owner.getIsDeleted() != null) && !owner.getIsDeleted().equals(PrefixConstants.NewWaterServiceConstants.YES)
                    && (owner.getCaoNewTitle() != null)) {
                if (owner.getOwnerFirstName() == null) {
                    owner.setOwnerFirstName(owner.getCaoNewFName());
                }
                if (owner.getOwnerMiddleName() == null) {
                    owner.setOwnerMiddleName(owner.getCaoNewMName());
                }
                if (owner.getOwnerLastName() == null) {
                    owner.setOwnerLastName(owner.getCaoNewLName());
                }
                if ((owner.getOwnerTitle() == null) && (owner.getCaoNewTitle() != null)) {
                    owner.setOwnerTitle(owner.getCaoNewTitle().toString());
                }
                /*
                 * if (owner.getGender() == null) { owner.setGender(owner.getCaoNewGender()); } if (owner.getCao_id() == null) {
                 * owner.setCaoUID(owner.getCaoNewUID()); }
                 */
                tempOwnerList.add(owner);
            }
        }

        getCsmrInfo().setOwnerList(tempOwnerList);

        return false;
    }

    /**
     * @param cfcApplicationMst
     * @param cfcAddress
     * 
     */
    private void setApplicantDetails(CFCApplicationAddressEntity cfcAddress, TbCfcApplicationMstEntity cfcApplicationMst) {
        final TbWtCsmrInfoDTO master = getCsmrInfo();

        ApplicantDetailDTO applicant = getApplicantDetailDto();
        cfcApplicationMst.setApmFname(applicant.getApplicantFirstName());
        cfcApplicationMst.setApmMname(applicant.getApplicantMiddleName());
        cfcApplicationMst.setApmLname(applicant.getApplicantLastName());
        cfcApplicationMst.setApmTitle(applicant.getApplicantTitle());
        cfcAddress.setApaMobilno(applicant.getMobileNo());
        cfcAddress.setApaEmail(applicant.getEmailId());
        cfcAddress.setApaFlatBuildingNo(applicant.getFlatBuildingNo());
        cfcAddress.setApaBldgnm(applicant.getBuildingName());
        cfcAddress.setApaAreanm(applicant.getAreaName());
        cfcAddress.setApaRoadnm(applicant.getRoadName());
        if (applicant.getAadharNo() != null && !applicant.getAadharNo().isEmpty()) {
            cfcApplicationMst.setApmUID(Long.valueOf(applicant.getAadharNo()));
            master.setCsUid(Long.valueOf(applicant.getAadharNo()));
        }
        cfcApplicationMst.setApmBplNo(applicant.getBplNo());
        cfcAddress.setApaZoneNo(applicant.getDwzid1());
        cfcAddress.setApaWardNo(applicant.getDwzid2());

        /*
         * master.setCodDwzid1(applicant.getDwzid1()); master.setCodDwzid2(applicant.getDwzid2());
         * master.setCodDwzid3(applicant.getDwzid3()); master.setCodDwzid4(applicant.getDwzid4());
         * master.setCodDwzid5(applicant.getDwzid5()); master.setBplFlag(applicant.getIsBPL());
         * master.setBplNo(applicant.getBplNo());
         */

    }

    /**
     * @param csmrInfo2
     */
    private void updateAuditFields(final TbWtCsmrInfoDTO master) {

        if (master.getOwnerList() != null && !master.getOwnerList().isEmpty()) {
            for (final AdditionalOwnerInfoDTO owner : master.getOwnerList()) {
                owner.setOrgid(getOrgId());
                owner.setUserId(UserSession.getCurrent().getEmployee().getEmpId());
                owner.setLangId((long) UserSession.getCurrent().getLanguageId());
                owner.setLgIpMac(UserSession.getCurrent().getEmployee().getEmppiservername());
                owner.setLmoddate(new Date());
                owner.setCsIdn(master);
                owner.setIsDeleted(PrefixConstants.NewWaterServiceConstants.NO);

            }
        }

    }

    public boolean save() {

        final CommonChallanDTO offline = getOfflineDTO();
        final String modeDesc = getNonHierarchicalLookUpObject(offline.getOflPaymentMode()).getLookUpCode();
        offline.setOfflinePaymentText(modeDesc);
        getReqDTO().setPayMode(offline.getOnlineOfflineCheck());
        if (((offline.getOnlineOfflineCheck() != null)
                && offline.getOnlineOfflineCheck().equals(PrefixConstants.NewWaterServiceConstants.NO)) || (getCharges() > 0d)) {
            offline.setApplNo(responseDTO.getApplicationNo());
            offline.setAmountToPay(Double.toString(Math.round(getCharges())));
            offline.setUserId(UserSession.getCurrent().getEmployee().getEmpId());
            offline.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
            offline.setLangId(UserSession.getCurrent().getLanguageId());
            offline.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED);
            if ((FileUploadUtility.getCurrent().getFileMap() != null)
                    && !FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
                offline.setDocumentUploaded(true);
            } else {
                offline.setDocumentUploaded(false);
            }
            offline.setEmpType(UserSession.getCurrent().getEmployee().getEmplType());
            offline.setFaYearId(UserSession.getCurrent().getFinYearId());
            offline.setFinYearStartDate(UserSession.getCurrent().getFinStartDate());
            offline.setFinYearEndDate(UserSession.getCurrent().getFinEndDate());
            offline.setServiceId(getServiceId());
            offline.setApplicantName(getApplicantDetailDto().getApplicantFirstName());
            offline.setMobileNumber(getApplicantDetailDto().getMobileNo());
            offline.setEmailId(getApplicantDetailDto().getEmailId());
            for (final Map.Entry<Long, Double> entry : getChargesMap().entrySet()) {
                offline.getFeeIds().put(entry.getKey(), entry.getValue());
            }
            offline.setLgIpMac(UserSession.getCurrent().getEmployee().getEmppiservername());
            offline.setLoggedLocId(UserSession.getCurrent().getLoggedLocId());
            offline.setDeptId(getDeptId());
            offline.setOfflinePaymentText(CommonMasterUtility.getNonHierarchicalLookUpObject(
                    offline.getOflPaymentMode(),
                    UserSession.getCurrent().getOrganisation()).getLookUpCode());
           
            if ((offline.getOnlineOfflineCheck() != null)
                    && offline.getOnlineOfflineCheck().equals(PrefixConstants.NewWaterServiceConstants.NO)) {
                final ChallanMaster challanNumber = iChallanService.InvokeGenerateChallan(offline);
                offline.setChallanNo(challanNumber.getChallanNo());
                offline.setChallanValidDate(challanNumber.getChallanValiDate());
                setOfflineDTO(offline);
            } else if ((offline.getOnlineOfflineCheck() != null)
                    && offline.getOnlineOfflineCheck().equals(MainetConstants.PAYMENT_TYPE.PAY_AT_COUNTER)) {
                final ChallanReceiptPrintDTO printDto = iChallanService.savePayAtUlbCounter(offline);
                setReceiptDTO(printDto);
                setSuccessMessage(getAppSession().getMessage("water.receipt"));
            }
        }
        return true;
    }

    public boolean validateInputs() {
        validateBean(getApplicantDetailDto(), CommonApplicantDetailValidator.class);
        validateBean(this, NewWaterConnectionFormValidator.class);
        if (getSaveMode().equals(MainetConstants.NewWaterServiceConstants.YES)) {
            if (MainetConstants.NewWaterServiceConstants.NO.equals(getFree())) {
                validateBean(getOfflineDTO(), CommonOfflineMasterValidator.class);
            }
        }
        if (hasValidationErrors()) {
            return false;
        }
        return true;
    }

    /**
     * @return the csmrrCmd
     */
    public TBCsmrrCmdMas getCsmrrCmd() {
        return csmrrCmd;
    }

    /**
     * @param csmrrCmd the csmrrCmd to set
     */
    public void setCsmrrCmd(final TBCsmrrCmdMas csmrrCmd) {
        this.csmrrCmd = csmrrCmd;
    }

    @Override
    public String getServiceName() {
        return serviceName;
    }

    @Override
    public void setServiceName(final String serviceName) {
        this.serviceName = serviceName;
    }

    public TbWtCsmrInfoDTO getCsmrInfo() {
        return csmrInfo;
    }

    public void setCsmrInfo(final TbWtCsmrInfoDTO csmrInfo) {
        this.csmrInfo = csmrInfo;
    }

    public ICFCApplicationMasterService getCfcService() {
        return cfcService;
    }

    public void setCfcService(final ICFCApplicationMasterService cfcService) {
        this.cfcService = cfcService;
    }

    public boolean isScrutinyApplicable() {
        return scrutinyApplicable;
    }

    public void setScrutinyApplicable(final boolean scrutinyApplicable) {
        this.scrutinyApplicable = scrutinyApplicable;
    }

    public String getPlumberNo() {
        return plumberNo;
    }

    public void setPlumberNo(final String plumberNo) {
        this.plumberNo = plumberNo;
    }

    public ApplicantDetailDTO getApplicantDetailDto() {
        return applicantDetailDto;
    }

    public void setApplicantDetailDto(final ApplicantDetailDTO applicantDetailDto) {
        this.applicantDetailDto = applicantDetailDto;
    }

    @Override
    public Long getServiceId() {
        return serviceId;
    }

    @Override
    public void setServiceId(final Long serviceId) {
        this.serviceId = serviceId;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(final Long orgId) {
        this.orgId = orgId;
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(final Long deptId) {
        this.deptId = deptId;
    }

    public Long getLangId() {
        return langId;
    }

    public void setLangId(final Long langId) {
        this.langId = langId;
    }

    public String getNoOfFamilyorUser() {
        return noOfFamilyorUser;
    }

    public void setNoOfFamilyorUser(final String noOfFamilyorUser) {
        this.noOfFamilyorUser = noOfFamilyorUser;
    }

    public List<DocumentDetailsVO> getCheckList() {
        return checkList;
    }

    public void setCheckList(final List<DocumentDetailsVO> checkList) {
        this.checkList = checkList;
    }

    public Double getCharges() {
        return charges;
    }

    public void setCharges(final Double charges) {
        this.charges = charges;
    }

    /**
     * @return the free
     */
    public String getFree() {
        return free;
    }

    /**
     * @param free the free to set
     */
    public void setFree(final String free) {
        this.free = free;
    }

    public Map<Long, Double> getChargesMap() {
        return chargesMap;
    }

    public void setChargesMap(final Map<Long, Double> chargesMap) {
        this.chargesMap = chargesMap;
    }

    public boolean isDocumentSubmitted() {
        return isDocumentSubmitted;
    }

    public void setDocumentSubmitted(final boolean isDocumentSubmitted) {
        this.isDocumentSubmitted = isDocumentSubmitted;
    }

    public NewWaterConnectionReqDTO getReqDTO() {
        return reqDTO;
    }

    public void setReqDTO(final NewWaterConnectionReqDTO reqDTO) {
        this.reqDTO = reqDTO;
    }

    @Override
    public List<ChargeDetailDTO> getChargesInfo() {
        return chargesInfo;
    }

    @Override
    public void setChargesInfo(final List<ChargeDetailDTO> chargesInfo) {
        this.chargesInfo = chargesInfo;
    }

    public NewWaterConnectionResponseDTO getResponseDTO() {
        return responseDTO;
    }

    public void setResponseDTO(final NewWaterConnectionResponseDTO responseDTO) {
        this.responseDTO = responseDTO;
    }

    public ServiceMaster getServiceMaster() {
        return serviceMaster;
    }

    public void setServiceMaster(final ServiceMaster serviceMaster) {
        this.serviceMaster = serviceMaster;
    }

    /**
     * @return the rowCount
     */
    @Override
    public int getRowCount() {
        return rowCount;
    }

    /**
     * @param rowCount the rowCount to set
     */
    @Override
    public void setRowCount(final int rowCount) {
        this.rowCount = rowCount;
    }

    /**
     * @return the authView
     */
    public boolean isAuthView() {
        return authView;
    }

    /**
     * @param authView the authView to set
     */
    public void setAuthView(final boolean authView) {
        this.authView = authView;
    }

    public String getSaveMode() {
        return saveMode;
    }

    public void setSaveMode(final String saveMode) {
        this.saveMode = saveMode;
    }

    public String getIsBillingSame() {
        return isBillingSame;
    }

    public void setIsBillingSame(final String isBillingSame) {
        this.isBillingSame = isBillingSame;
    }

    public String getIsConsumerSame() {
        return isConsumerSame;
    }

    public void setIsConsumerSame(String isConsumerSame) {
        this.isConsumerSame = isConsumerSame;
    }

    public List<DocumentDetailsVO> getCheckListForPreview() {
        return checkListForPreview;
    }

    public void setCheckListForPreview(List<DocumentDetailsVO> checkListForPreview) {
        this.checkListForPreview = checkListForPreview;
    }

    public String getScrutinyFlag() {
        return scrutinyFlag;
    }

    public void setScrutinyFlag(String scrutinyFlag) {
        this.scrutinyFlag = scrutinyFlag;
    }

    public String getServiceDuration() {
        return serviceDuration;
    }

    public void setServiceDuration(String serviceDuration) {
        this.serviceDuration = serviceDuration;
    }

    public List<LookUp> getLocation() {
        return location;
    }

    public void setLocation(List<LookUp> location) {
        this.location = location;
    }

    public List<TbKLinkCcnDTO> getLinkDetails() {
        return linkDetails;
    }

    public void setLinkDetails(List<TbKLinkCcnDTO> linkDetails) {
        this.linkDetails = linkDetails;
    }

    public String getSiteAddress() {
        return siteAddress;
    }

    public void setSiteAddress(String siteAddress) {
        this.siteAddress = siteAddress;
    }

    public boolean validateSiteMap() {
        if (FileUploadUtility.getCurrent().getFileMap() == null ||
                FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
            addValidationError("Please upload Site map");
        }
        final WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
        validateBean(workFlowActionDto, CheckerActionValidator.class);
        if (hasValidationErrors()) {
            return false;
        }
        return true;
    }

    public boolean validateMsRemark() {
        if (getSiteAddress() == null || getSiteAddress().isEmpty()) {
            addValidationError("Please enter site address.");
        }
        final WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
        validateBean(workFlowActionDto, CheckerActionValidator.class);
        if (hasValidationErrors()) {
            return false;
        }
        return true;
    }
    
    public List<LookUp> getDocumentsList() {
        final List<LookUp> documentDetailsList = new ArrayList<>(0);
        setPath(attachmentList.get(0).getAttPath());
        LookUp lookUp = null;
        for (final CFCAttachment temp : attachmentList) {
            lookUp = new LookUp(temp.getAttId(), temp.getAttPath());
            lookUp.setDescLangFirst(temp.getClmDescEngl());
            lookUp.setDescLangSecond(temp.getClmDesc());
            lookUp.setDefaultVal(temp.getAttPath());
            lookUp.setLookUpCode(temp.getAttFname());
            lookUp.setLookUpType(temp.getDmsDocId());
            lookUp.setLookUpParentId(temp.getAttId());            
            lookUp.setOtherField(temp.getMandatory());
            lookUp.setExtraStringField1(temp.getClmRemark());// reject message
            documentDetailsList.add(lookUp);
        }
        fileSize = 0;
        if (!documentDetailsList.isEmpty()) {
            fileSize = documentDetailsList.size();
        }
        return documentDetailsList;
    }

    public List<CFCAttachment> getDocumentList() {
        return documentList;
    }

    public void setDocumentList(List<CFCAttachment> documentList) {
        this.documentList = documentList;
    }

    public List<PlumberLicenseRequestDTO> getPlumberList() {
        return plumberList;
    }

    public void setPlumberList(List<PlumberLicenseRequestDTO> plumberList) {
        this.plumberList = plumberList;
    }

    public ReceivableDemandEntryDTO getReceivableDemandEntryDto() {
        return receivableDemandEntryDto;
    }

    public void setReceivableDemandEntryDto(ReceivableDemandEntryDTO receivableDemandEntryDto) {
        this.receivableDemandEntryDto = receivableDemandEntryDto;
    }

	public String getSlumNonSlum() {
		return slumNonSlum;
	}

	public void setSlumNonSlum(String slumNonSlum) {
		this.slumNonSlum = slumNonSlum;
	}

	public String getServiceShrtName() {
		return serviceShrtName;
	}

	public void setServiceShrtName(String serviceShrtName) {
		this.serviceShrtName = serviceShrtName;
	}

	public String getPrior2001Conn() {
		return prior2001Conn;
	}

	public void setPrior2001Conn(String prior2001Conn) {
		this.prior2001Conn = prior2001Conn;
	}

	public String getOldReceiptNo() {
		return oldReceiptNo;
	}

	public void setOldReceiptNo(String oldReceiptNo) {
		this.oldReceiptNo = oldReceiptNo;
	}

	public List<CFCAttachment> getAttachmentList() {
		return attachmentList;
	}

	public void setAttachmentList(List<CFCAttachment> attachmentList) {
		this.attachmentList = attachmentList;
	}

	public void setDocumentsList(List<LookUp> documentsList) {
		this.documentsList = documentsList;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public int getFileSize() {
		return fileSize;
	}

	public void setFileSize(int fileSize) {
		this.fileSize = fileSize;
	}

    public List<String> getRemarkList() {
        return remarkList;
    }

    public List<String> getDesgnNameList() {
        return desgnNameList;
    }

    public void setRemarkList(List<String> remarkList) {
        this.remarkList = remarkList;
    }

    public void setDesgnNameList(List<String> desgnNameList) {
        this.desgnNameList = desgnNameList;
    }

    
}
