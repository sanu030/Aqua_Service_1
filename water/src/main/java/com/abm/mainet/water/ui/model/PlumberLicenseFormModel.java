package com.abm.mainet.water.ui.model;

import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.cfc.loi.dto.TbLoiDet;
import com.abm.mainet.cfc.loi.dto.TbLoiMas;
import com.abm.mainet.cfc.loi.service.TbLoiMasService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.CFCApplicationAddressEntity;
import com.abm.mainet.common.domain.FinancialYear;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.brms.datamodel.CheckListModel;
import com.abm.mainet.common.integration.brms.service.BRMSCommonService;
import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.integration.dms.fileUpload.FileUploadUtility;
import com.abm.mainet.common.integration.dto.ChargeDetailDTO;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ICFCApplicationMasterService;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.dto.LoiDetail;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.datamodel.WaterRateMaster;
import com.abm.mainet.water.domain.PlumberMaster;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.PlumberLicenseResponseDTO;
import com.abm.mainet.water.dto.PlumberQualificationDTO;
import com.abm.mainet.water.service.BRMSWaterService;
import com.abm.mainet.water.service.PlumberLicenseService;

/**
 * @author kemburu.jagadeesh
 *
 */
@Primary @Component
@Scope("session")
public class PlumberLicenseFormModel extends AbstractFormModel implements
        Serializable {

    /**
     * 
     */

    @Autowired
    BRMSCommonService brmsCommonService;
    @Autowired
    private TbLoiMasService iTbLoiMasService;
    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private BRMSWaterService brmsWaterService;

    @Autowired
    private PlumberLicenseService plumberLicenseService;
    
    @Autowired
    IFinancialYearService iFinancialYearService;

    /*
     * @Autowired private ICFCApplicationMasterService icfcApplicationMasterService;
     * @Autowired private IChecklistVerificationService iChecklistVerificationService;
     */

   

    private List<CFCAttachment> documentList = null;

    private TbCfcApplicationMstEntity cfcEntity;

    private List<PlumberQualificationDTO> plumberQualificationDTOList = new ArrayList<>();

    private static final long serialVersionUID = 1L;

    private PlumberLicenseRequestDTO plumDto = new PlumberLicenseRequestDTO();
    // private TbServiceReceiptMasBean reciptDto = new TbServiceReceiptMasBean();
    private String checkListNCharges;
    private List<DocumentDetailsVO> checkList;
    private List<PlumberQualificationDTO> plumberQualfication = new ArrayList<>();
    private String isFree;
    private Map<Long, Double> chargesMap = new HashMap<>();
    boolean lastProcess;

    private String receiptNo;

    private String eventName;

    private Long applicationId;
    private Long plumberId;
    private String loiId;
    private String loiNum;

    private TbLoiMas entity = new TbLoiMas();

    @Autowired
    private ICFCApplicationMasterService cfcService;

    private String fileDownLoadPath;

    private double amountToPay;

    private PlumberMaster plumberMaster;
    private boolean scrutinyApplicable;
    private boolean serviceFlag;
    private ApplicantDetailDTO applicantDetailDto;

    private String serviceName;

    private Double total = new Double(0d);
    private String hideConditionFlag;
    
    private ServiceMaster serviceMaster;
    
    private Integer totalAmt = new Integer(0);

    /**
     * This method is used for view Application Details on Scrutiny level
     */
    /*
     * @Override public void populateApplicationData(final long applicationId) { if (null != plumQualDeletedRow) {
     * plumQualDeletedRow.isEmpty(); } if (null != plumExpDeletedRow) { plumExpDeletedRow.isEmpty(); } Organisation organisation =
     * new Organisation(); setApplicationId(applicationId); final Long orgId =
     * UserSession.getCurrent().getOrganisation().getOrgid(); applicantDetailDto = new ApplicantDetailDTO(); cfcEntity =
     * icfcApplicationMasterService.getCFCApplicationByApplicationId(applicationId, orgId); if (null != cfcEntity) {
     * setServiceId(cfcEntity.getTbServicesMst().getSmServiceId()); applicantDetailDto.setGender(cfcEntity.getApmSex()); } Long
     * plumId = plumberLicenseService.getPlumMasId(applicationId); Long AppId1 =
     * plumberLicenseService.getApplicationNumByPlumId(plumId); applicantDetailDto.setLangId(getUserSession().getLanguageId()); if
     * (this.getServiceName() != null &&
     * this.getServiceName().equals(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL)) {
     * setPlumberMaster(plumberLicenseService.getPlumberDetailsByAppId(AppId1, orgId)); } else {
     * setPlumberMaster(plumberLicenseService.getPlumberDetailsByAppId(applicationId, orgId)); } if (null != plumberMaster) {
     * plumberId = plumberMaster.getPlumId(); final String outputPath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER +
     * MainetConstants.FILE_PATH_SEPARATOR + "SHOW_DOCS"; setFileDownLoadPath(Utility.downloadedFileUrl(
     * plumberMaster.getPlumImagePath() + MainetConstants.FILE_PATH_SEPARATOR + plumberMaster.getPlumImage(), outputPath,
     * getFileNetClient())); setDocumentList(iChecklistVerificationService.getDocumentUploaded(applicationId, orgId)); }
     * ApplicantDetailDTO dto = getApplicantDetailDto(); if (dto == null) { dto = new ApplicantDetailDTO(); } applicantDetailDto =
     * initializeApplicantAddressDetail(initializeApplicationDetail(dto, cfcEntity),
     * cfcService.getApplicantsDetails(applicationId)); List<PlumberQualificationDTO> plumberQualificationDTOs =
     * plumberLicenseService .getPlumberQualificationDetails(plumberMaster, orgId);
     * setPlumberQualificationDTOList(plumberQualificationDTOs); String lookUpDesc = CommonMasterUtility
     * .getNonHierarchicalLookUpObject(applicantDetailDto.getApplicantTitle(), organisation) .getLookUpCode();
     * plumDto.setPlumberFName(plumberMaster.getPlumFname()); plumDto.setPlumCpdTitle(lookUpDesc);
     * plumDto.setPlumberLicenceNo(plumberMaster.getPlumLicNo()); plumDto.setPlumLicFromDate(plumberMaster.getPlumLicFromDate());
     * plumDto.setPlumLicToDate(plumberMaster.getPlumLicToDate()); plumDto.setPlumberMName(plumberMaster.getPlumMname());
     * plumDto.setPlumberLName(plumberMaster.getPlumLname()); plumDto.setPlumGender(applicantDetailDto.getGender());
     * plumDto.setPlumContactNo(plumberMaster.getPlumContactNo()); plumDto.setEmailId(plumberMaster.getEmailId());
     * plumDto.setAadharNo(plumberMaster.getAadharNo()); plumDto.setBuildingName(applicantDetailDto.getBuildingName());
     * plumDto.setFlatBuildingNo(applicantDetailDto.getFloorNo()); plumDto.setRoadName(applicantDetailDto.getRoadName());
     * plumDto.setBlockName(applicantDetailDto.getBlockName()); plumDto.setAreaName(applicantDetailDto.getAreaName());
     * plumDto.setVillageTownSub(applicantDetailDto.getVillageTownSub());
     * plumDto.setPinCode(Long.valueOf(applicantDetailDto.getPinCode())); plumDto.setPlumAppDate(new Date()); final ServiceMaster
     * service = cfcEntity.getTbServicesMst(); if (MainetConstants.MENU.Y.equals(service.getSmScrutinyApplicableFlag())) {
     * setScrutinyApplicable(true); } }
     */
    private ApplicantDetailDTO initializeApplicationDetail(final ApplicantDetailDTO dto, final TbCfcApplicationMstEntity entity) {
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
        // dto.setDwzid1(addressEntity.getApaZoneNo());
        // dto.setDwzid2(addressEntity.getApaWardNo());
        return dto;
    }

    public void findApplicableCheckListAndCharges(final long serviceId, final long orgId, final String serviceCode) {

        // [START] BRMS call initialize model
        final WSRequestDTO dto = new WSRequestDTO();
        dto.setModelName("ChecklistModel");
        final WSRequestDTO initDTO = new WSRequestDTO();
        initDTO.setModelName(MainetConstants.NewWaterServiceConstants.CHECKLIST_WATERRATEMASTER_MODEL);
        WSResponseDTO response = brmsCommonService.initializeModel(initDTO);
        // List<DocumentDetailsVO> checkListList = new ArrayList<>();
        if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
            setCheckListNCharges(MainetConstants.FlagY);
            final List<Object> checklistModel = RestClient.castResponse(response, CheckListModel.class, 0);
            // final List<Object> waterRateMasterList = RestClient.castResponse(response, WaterRateMaster.class, 1);
            final CheckListModel checkListModel2 = (CheckListModel) checklistModel.get(0);
            // final WaterRateMaster WaterRateMaster = (WaterRateMaster) waterRateMasterList.get(0);
            checkListModel2.setOrgId(orgId);
            checkListModel2.setServiceCode(serviceCode);
            // checkListModel2.setIsBPL(getApplicantDetailDto().getIsBPL());
            checkListModel2.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
            checkListModel2.setNoOfDays(0l);
            dto.setDataModel(checkListModel2);
            WSResponseDTO checklistRespDto = brmsCommonService.getChecklist(dto);
            if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(checklistRespDto.getWsStatus())
                    || MainetConstants.CommonConstants.NA.equalsIgnoreCase(checklistRespDto.getWsStatus())) {

                if (!MainetConstants.CommonConstants.NA.equalsIgnoreCase(checklistRespDto.getWsStatus())) {
                    List<DocumentDetailsVO> checkListList = Collections.emptyList();
                    // final List<?> docs = RestClient.castResponse(checklistRespDto, DocumentDetailsVO.class);
                    checkListList = (List<DocumentDetailsVO>) checklistRespDto.getResponseObj();// docs;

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

    private void populateChargeModel(final WaterRateMaster master1) {
        // master1.setIsBPL(getApplicantDetailDto().getIsBPL());
        // master1.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        // master1.setRateStartDate(new Date().getTime());
        master1.setTaxSubCategory(getSubCategoryDesc(master1.getTaxSubCategory(), UserSession.getCurrent().getOrganisation()));
    }

    private void setChargesMap(final List<ChargeDetailDTO> charges) {
        final Map<Long, Double> chargesMap = new HashMap<>();
        for (final ChargeDetailDTO dto : charges) {
            chargesMap.put(dto.getChargeCode(), dto.getChargeAmount());
        }
        this.setChargesMap(chargesMap);

    }

    private double chargesToPay(final List<ChargeDetailDTO> charges) {
        double amountSum = 0.0;
        for (final ChargeDetailDTO charge : charges) {
            amountSum = amountSum + charge.getChargeAmount();
        }
        return amountSum;
    }

    private String getSubCategoryDesc(final String taxsubCategory, final Organisation org) {
        String subCategoryDesc = MainetConstants.BLANK;
        final List<LookUp> subCategryLookup = CommonMasterUtility.getLevelData(PrefixConstants.WATERMODULEPREFIX.TAC,
                MainetConstants.INDEX.TWO, org);
        for (final LookUp lookup : subCategryLookup) {
            if (lookup.getLookUpCode().equals(taxsubCategory)) {
                subCategoryDesc = lookup.getDescLangFirst();
            }
        }
        return subCategoryDesc;
    }

    public boolean saveForm() {
        PlumberLicenseResponseDTO responseDTO = new PlumberLicenseResponseDTO();
      

        // PlumberLicenseResponseDTO requestDTO = new PlumberLicenseResponseDTO();
        final Long deptId = departmentService.getDepartmentIdByDeptCode(
                MainetConstants.WATER_DEPARTMENT_CODE, MainetConstants.STATUS.ACTIVE);
        getPlumDto().setDeptId(deptId);
        getPlumDto().setLangId(Long.valueOf(getUserSession().getLanguageId()));
        getPlumDto().setUserId(getUserSession().getEmployee().getEmpId());
        // getPlumDto().setLangId(getUserSession().getLanguageId().);

        try {
            List<DocumentDetailsVO> docs = getCheckList();
            docs = setFileUploadMethod(docs);
            getPlumDto().setDocumentList(docs);
            responseDTO = plumberLicenseService.savePlumberLicenseDetails(getPlumDto());
            this.setSuccessMessage("Application Is Saved Sucessfully");
        } catch (final Exception e1) {
            throw new FrameworkException(
                    "Sorry,Your application for Plumber has not been saved due to some technical problem.", e1);
        }

        return true;
    }

    public List<DocumentDetailsVO> setFileUploadMethod(
            final List<DocumentDetailsVO> docs) {
        final Map<Long, String> listOfString = new HashMap<>();
        final Map<Long, String> fileName = new HashMap<>();
        if ((FileUploadUtility.getCurrent().getFileMap() != null)
                && !FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
            for (final Iterator<Entry<Long, Set<File>>> it = FileUploadUtility
                    .getCurrent().getFileMap().entrySet().iterator(); it
                            .hasNext();) {
                final Entry<Long, Set<File>> entry = it.next();
                if (entry.getKey().longValue() == 0) {
                    it.remove();
                    break;
                }
            }

            for (final Map.Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent()
                    .getFileMap().entrySet()) {
                final List<File> list = new ArrayList<>(entry.getValue());
                for (final File file : list) {
                    try {
                        final Base64 base64 = new Base64();
                        final String bytestring = base64.encodeToString(FileUtils
                                .readFileToByteArray(file));
                        fileName.put(entry.getKey(), file.getName());
                        listOfString.put(entry.getKey(), bytestring);
                    } catch (final IOException e) {
                        logger.error(
                                "Exception has been occurred in file byte to string conversions",
                                e);
                    }
                }
            }
        }
        if (!docs.isEmpty() && !listOfString.isEmpty()) {
            for (final DocumentDetailsVO d : docs) {
                final long count = d.getDocumentSerialNo();
                if (listOfString.containsKey(count)
                        && fileName.containsKey(count)) {
                    d.setDocumentByteCode(listOfString.get(count));
                    d.setDocumentName(fileName.get(count));
                }
            }
        }
        return docs;
    }

    public boolean saveLoiData() {
        boolean status;
        final UserSession session = UserSession.getCurrent();
        final List<TbLoiDet> loiDetails = new ArrayList<>(0);
        Long serviceId = this.getServiceId();
        boolean loiPayFlag = false;
        Map<Long, Double> loiCharges = plumberLicenseService.getLoiCharges(applicationId, serviceId,
                session.getOrganisation().getOrgid(),
                this.getServiceName(), getPlumDto().getPlumLicToDate());
        TbLoiDet loiDet = null;
        if (loiCharges != null) {
            final Long payType = CommonMasterUtility
                    .getValueFromPrefixLookUp(MainetConstants.FlagC, PrefixConstants.LookUpPrefix.LPT)
                    .getLookUpId();
            Long feeId = null;
            Double value = 0d;
            Double ammount = 0d;
            for (final Entry<Long, Double> entry : loiCharges.entrySet()) {
                feeId = entry.getKey();
                value = entry.getValue();
                loiDet = new TbLoiDet();
                if (value != null &&
                        value > 0) {
                    loiPayFlag = true;
                    loiDet.setLoiAmount(BigDecimal.valueOf(value));
                }
                loiDet.setLoiChrgid(feeId);
                loiDet.setLgIpMac(Utility.getMacAddress());
                loiDet.setOrgid(session.getOrganisation().getOrgid());
                loiDet.setUserId(session.getEmployee().getEmpId());
                loiDet.setLmoddate(new Date());
                loiDet.setLoiCharge(MainetConstants.Common_Constant.YES);
                loiDet.setLoiPaytype(payType);
                loiDetails.add(loiDet);
                ammount = ammount + entry.getValue();
                setTotal(ammount);
            }
        }
        getEntity().setLgIpMac(Utility.getMacAddress());
        getEntity().setLoiServiceId(serviceId);
        getEntity().setOrgid(session.getOrganisation().getOrgid());
        getEntity().setUserId(session.getEmployee().getEmpId());
        getEntity().setLoiDate(new Date());
        getEntity().setLmoddate(new Date());
        getEntity().setLoiPaid(MainetConstants.Common_Constant.NO);
        getEntity().setLoiStatus(MainetConstants.FlagA);
        final Calendar calendar = Calendar.getInstance();
        getEntity().setLoiYear(calendar.get(Calendar.YEAR));
        getEntity().setLoiRefId(applicationId);
        getEntity().setLoiAmount(BigDecimal.valueOf(getTotal()));
        status = iTbLoiMasService.saveLoiDetails(entity, loiDetails, null);
        setLoiId(entity.getLoiNo());
        return status;
    }

    public boolean getLoiChargesForNewConsultant() {
        boolean status;
        final UserSession session = UserSession.getCurrent();
        final List<TbLoiDet> loiDetails = new ArrayList<>(0);
        Long serviceId = this.getServiceId();
        boolean loiPayFlag = false;
        Map<Long, Double> loiCharges = plumberLicenseService.getLoiCharges(applicationId, serviceId,
                session.getOrganisation().getOrgid(),
                this.getServiceName(), getPlumDto().getPlumLicToDate());
        TbLoiDet loiDet = null;
        if (loiCharges != null) {
            final Long payType = CommonMasterUtility
                    .getValueFromPrefixLookUp(MainetConstants.FlagC, PrefixConstants.LookUpPrefix.LPT)
                    .getLookUpId();
            Long feeId = null;
            Double value = 0d;
            Double ammount = 0d;
            for (final Entry<Long, Double> entry : loiCharges.entrySet()) {
                feeId = entry.getKey();
                value = entry.getValue();
                loiDet = new TbLoiDet();
                if (value != null &&
                        value > 0) {
                    loiPayFlag = true;
                    loiDet.setLoiAmount(BigDecimal.valueOf(value));
                }
               // loiDet.setLoiChrgid(feeId);
                //loiDet.setLgIpMac(Utility.getMacAddress());
                //loiDet.setOrgid(session.getOrganisation().getOrgid());
                //loiDet.setUserId(session.getEmployee().getEmpId());
               // loiDet.setLmoddate(new Date());
               // loiDet.setLoiCharge(MainetConstants.Common_Constant.YES);
               // loiDet.setLoiPaytype(payType);
                loiDetails.add(loiDet);
                ammount = ammount + entry.getValue();
                setTotal(ammount);
               
            }
        }
      /*  getEntity().setLgIpMac(Utility.getMacAddress());
        getEntity().setLoiServiceId(serviceId);
        getEntity().setOrgid(session.getOrganisation().getOrgid());
        getEntity().setUserId(session.getEmployee().getEmpId());
        getEntity().setLoiDate(new Date());
        getEntity().setLmoddate(new Date());
        getEntity().setLoiPaid(MainetConstants.Common_Constant.NO);
        getEntity().setLoiStatus(MainetConstants.FlagA);
        final Calendar calendar = Calendar.getInstance();
        getEntity().setLoiYear(calendar.get(Calendar.YEAR));
        getEntity().setLoiRefId(applicationId);
        getEntity().setLoiAmount(BigDecimal.valueOf(getTotal()));*/
        //status = iTbLoiMasService.saveLoiDetails(entity, loiDetails, null);
        //setLoiId(entity.getLoiNo());
        status=true;
        return status;
    }
    
    
 
    public boolean getPlumRenewalLoiCharges() {
        // TODO Auto-generated method stub

        boolean status;
        final UserSession session = UserSession.getCurrent();
        Long serviceId = this.getServiceId();
        
        Organisation org = new Organisation();
        org.setOrgid(session.getOrganisation().getOrgid());
        final List<TbLoiDet> loiDetails = new ArrayList<>(0);
        final TbLoiMas entity = new TbLoiMas();
        boolean loiPayFlag = false;
        
        Double total = 0d;
        
        
    
        Map<Long, List<Object>> loiCharges = plumberLicenseService.getRenewalLoiCharges(applicationId, serviceId, session.getOrganisation().getOrgid(), this.getServiceName(),
        		getPlumDto().getPlumLicToDate(), new Date());
        TbLoiDet loiDet = null;
        if (loiCharges != null) {
            final Long payType =  CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.FlagC, PrefixConstants.LookUpPrefix.LPT, org).getLookUpId();
              Long feeId = null;
            List<Object> value = null;
            Double ammount = 0d;
            final FinancialYear finYear=  iFinancialYearService.getFinYrByDate(getPlumDto().getPlumLicToDate());
            
            final List<FinancialYear> finYrList = iFinancialYearService.getFinanceYearListAfterByFyId(session.getOrganisation().getOrgid(), finYear.getFaYear());
            
            long fyidcount= finYrList.stream().filter(fyid -> fyid.getFaYear() <=25 ).count();
            
            long fyidcountgrt= finYrList.stream().filter(fyid -> fyid.getFaYear() > 25 ).count();

            for (final Entry<Long, List<Object>> entry : loiCharges.entrySet()) {
                // if
                // (!serviceName.equals(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL))
                // {
                feeId = entry.getKey();
                value = entry.getValue();
                loiDet = new TbLoiDet();
                Double lateFee = 0d;
                Double RenewalNewFee = 0d;
                Double serviceFee = 0d;
                Double penalityFee = 0d;

                if (value != null && value != null) {
                    loiPayFlag = true;
                    // loiDet.setLoiAmount(value.get(1).toString());
                }

                loiDet.setLoiChrgid(feeId);
                loiDet.setLgIpMac(Utility.getMacAddress());
                //loiDet.setOrgid(orgId);
                //loiDet.setUserId(userUId);
                loiDet.setLmoddate(new Date());
                loiDet.setLoiCharge(MainetConstants.Common_Constant.YES);
                loiDet.setLoiPaytype(payType);
                String taxNameCode = CommonMasterUtility
                        .getNonHierarchicalLookUpObject(Long.valueOf(value.get(2).toString()), org).getLookUpCode();
                BigDecimal amount = BigDecimal.valueOf(Double.valueOf(value.get(1).toString()));
                int diffYear = Integer.parseInt(value.get(0).toString());
                if (taxNameCode.equals("MF")) {
                	/*if(diffYear==0) {
                		 loiPayFlag = true;
                         serviceFee = amount.doubleValue()- MainetConstants.PLUMBER_RENEWAL_CHARGE;
                         loiDet.setLoiAmount(BigDecimal.valueOf(serviceFee));
                	}else {
                		
                	}*/
                    loiPayFlag = true;
                    serviceFee = amount.doubleValue();
                    loiDet.setLoiAmount(BigDecimal.valueOf(serviceFee));
                	

                }
                if (taxNameCode.equals("RC")) {
                    loiPayFlag = true;
                   
                    if(diffYear==0) {
                    	 lateFee = amount.doubleValue();
                   
                    }else {
                    	
                    	if(fyidcountgrt !=0) {
                    		RenewalNewFee = fyidcountgrt * (amount.doubleValue());
                    		
                    	}
                    	if(fyidcount !=0) {
                    		lateFee = fyidcount * (amount.doubleValue()- MainetConstants.PLUMBER_RENEWAL_CHARGE2);
                    	}
                    	
                    }
                    loiDet.setLoiAmount(BigDecimal.valueOf(lateFee+RenewalNewFee));

                }
                if (taxNameCode.equals("PDR")) {
                    penalityFee = (diffYear - 1) * amount.doubleValue();
                    loiDet.setLoiAmount(BigDecimal.valueOf(penalityFee));
                }
                loiDetails.add(loiDet);
                total = total + serviceFee + lateFee + penalityFee + RenewalNewFee;
            }
        }

        entity.setLgIpMac(Utility.getMacAddress());
        entity.setLoiServiceId(serviceId);
        //entity.setOrgid(orgId);
       // entity.setUserId(userUId);
        entity.setLoiDate(new Date());
        entity.setLmoddate(new Date());
        entity.setLoiPaid(MainetConstants.Common_Constant.NO);
        entity.setLoiStatus(MainetConstants.FlagA);
        final Calendar calendar = Calendar.getInstance();
        entity.setLoiYear(calendar.get(Calendar.YEAR));
        entity.setLoiRefId(applicationId);
        entity.setLoiAmount(BigDecimal.valueOf(total));
         //iTbLoiMasService.saveLoiDetails(entity, loiDetails, null);
        // setLoiId(entity.getLoiNo());
       // return entity;
       // setTotal(total);
        setTotalAmt(total.intValue());
         status=true;
         return status;

    }
    
    
    public boolean plumberUpdateAction(Long serviceId) {

        WorkflowTaskAction wfAction = this.getWorkflowActionDto();
        UserSession userSession = UserSession.getCurrent();
        Long empId = userSession.getEmployee().getEmpId();
        String empName = userSession.getEmployee().getEmpname();

        wfAction.setCreatedBy(empId);
        wfAction.setEmpName(empName);
        wfAction.setCreatedDate(new Date());
        wfAction.setDateOfAction(new Date());
        wfAction.setIsFinalApproval(MainetConstants.FAILED);
        wfAction.setIsObjectionAppealApplicable(MainetConstants.FAILED);
        wfAction.setEmpId(empId);
        wfAction.setOrgId(userSession.getOrganisation().getOrgid());

        List<LoiDetail> loiDetails = new ArrayList<>(0);
        LoiDetail loi = new LoiDetail();
        loi.setIsApprovalLetterGenerationApplicable(false);
        loi.setIsComplianceApplicable(false);
        loi.setLoiPaymentApplicable(true);
         //loi.setLoiNumber(getLoiNum());
        loiDetails.add(loi);
        wfAction.setLoiDetails(loiDetails);
        // plumberLicenseService.executeWfAction(wfAction);
        return plumberLicenseService.executeWfAction(wfAction, this.getEventName(), serviceId);

    }
    
    public boolean consultantUpdateAction(Long serviceId) {

        WorkflowTaskAction wfAction = this.getWorkflowActionDto();
        UserSession userSession = UserSession.getCurrent();
        Long empId = userSession.getEmployee().getEmpId();
        String empName = userSession.getEmployee().getEmpname();

        wfAction.setCreatedBy(empId);
        wfAction.setEmpName(empName);
        wfAction.setCreatedDate(new Date());
        wfAction.setDateOfAction(new Date());
        wfAction.setIsFinalApproval(MainetConstants.FAILED);
        wfAction.setIsObjectionAppealApplicable(MainetConstants.FAILED);
        wfAction.setEmpId(empId);
        wfAction.setOrgId(userSession.getOrganisation().getOrgid());

        List<LoiDetail> loiDetails = new ArrayList<>(0);
        LoiDetail loi = new LoiDetail();
        loi.setIsApprovalLetterGenerationApplicable(false);
        loi.setIsComplianceApplicable(false);
        loi.setLoiPaymentApplicable(true);
         //loi.setLoiNumber(getLoiNum());
        loiDetails.add(loi);
        wfAction.setLoiDetails(loiDetails);
        // plumberLicenseService.executeWfAction(wfAction);
        return plumberLicenseService.executeWfActionConsultant(wfAction, this.getEventName(), serviceId);

    }
    
    public boolean saveFormEdit() {
    	boolean status=false;
        try {
        	boolean updateFlag = plumberLicenseService.updatePlumberDetail(getPlumDto());
        	if(updateFlag) {
        		status=true;
        		this.setSuccessMessage("Application Is Saved Sucessfully");	
        	}else {
        		this.setSuccessMessage("Application Is Not Saved!!!!");
        	}
        } catch (final Exception e1) {
            throw new FrameworkException(
                    "Sorry,Your application for Plumber has not been saved due to some technical problem.", e1);
        }
        return status;
    }
    
    public boolean saveFormRenewalEdit() {
        boolean status=false;
        try {
            boolean updateFlag = plumberLicenseService.updatePlumberRenewalDetail(getPlumDto());
            if(updateFlag) {
                status=true;
                this.setSuccessMessage("Application Is Saved Sucessfully");    
            }else {
                this.setSuccessMessage("Application Is Not Saved!!!!");
            }
        } catch (final Exception e1) {
            throw new FrameworkException(
                    "Sorry,Your application for Plumber has not been saved due to some technical problem.", e1);
        }
        return status;
    }

  /*  public boolean saveFormRenewalEdit() {
    	boolean status=false;
        try {
        	boolean updateFlag = plumberLicenseService.updatePlumberRenewalDetail(getPlumDto());
        	if(updateFlag) {
        		status=true;
        		this.setSuccessMessage("Application Is Saved Sucessfully");	
        	}else {
        		this.setSuccessMessage("Application Is Not Saved!!!!");
        	}
        } catch (final Exception e1) {
            throw new FrameworkException(
                    "Sorry,Your application for Plumber has not been saved due to some technical problem.", e1);
        }
        return status;
    }
    */
	
    public List<Object[]> getRrceiptDetails() {

        List<Object[]> receiptMas = plumberLicenseService.getReceiptDetails(plumDto);
        return receiptMas;

    }

    public PlumberLicenseRequestDTO getPlumDto() {
        return plumDto;
    }

    public void setPlumDto(PlumberLicenseRequestDTO plumDto) {
        this.plumDto = plumDto;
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

    public BRMSCommonService getBrmsCommonService() {
        return brmsCommonService;
    }

    public void setBrmsCommonService(BRMSCommonService brmsCommonService) {
        this.brmsCommonService = brmsCommonService;
    }

    public BRMSWaterService getBrmsWaterService() {
        return brmsWaterService;
    }

    public void setBrmsWaterService(BRMSWaterService brmsWaterService) {
        this.brmsWaterService = brmsWaterService;
    }

    public String getIsFree() {
        return isFree;
    }

    public void setIsFree(String isFree) {
        this.isFree = isFree;
    }

    public Map<Long, Double> getChargesMap() {
        return chargesMap;
    }

    public void setChargesMap(Map<Long, Double> chargesMap) {
        this.chargesMap = chargesMap;
    }

    public double getAmountToPay() {
        return amountToPay;
    }

    public void setAmountToPay(double amountToPay) {
        this.amountToPay = amountToPay;
    }

    public List<CFCAttachment> getDocumentList() {
        return documentList;
    }

    public void setDocumentList(List<CFCAttachment> documentList) {
        this.documentList = documentList;
    }

    public TbCfcApplicationMstEntity getCfcEntity() {
        return cfcEntity;
    }

    public void setCfcEntity(TbCfcApplicationMstEntity cfcEntity) {
        this.cfcEntity = cfcEntity;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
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

    public List<PlumberQualificationDTO> getPlumberQualificationDTOList() {
        return plumberQualificationDTOList;
    }

    public void setPlumberQualificationDTOList(List<PlumberQualificationDTO> plumberQualificationDTOList) {
        this.plumberQualificationDTOList = plumberQualificationDTOList;
    }

    public ICFCApplicationMasterService getCfcService() {
        return cfcService;
    }

    public void setCfcService(ICFCApplicationMasterService cfcService) {
        this.cfcService = cfcService;
    }

    public boolean isScrutinyApplicable() {
        return scrutinyApplicable;
    }

    public void setScrutinyApplicable(boolean scrutinyApplicable) {
        this.scrutinyApplicable = scrutinyApplicable;
    }

    public boolean isLastProcess() {
        return lastProcess;
    }

    public void setLastProcess(boolean lastProcess) {
        this.lastProcess = lastProcess;
    }

    public TbLoiMas getEntity() {
        return entity;
    }

    public void setEntity(TbLoiMas entity) {
        this.entity = entity;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public String getLoiId() {
        return loiId;
    }

    public void setLoiId(String loiId) {
        this.loiId = loiId;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public boolean isServiceFlag() {
        return serviceFlag;
    }

    public void setServiceFlag(boolean serviceFlag) {
        this.serviceFlag = serviceFlag;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public List<PlumberQualificationDTO> getPlumberQualfication() {
        return plumberQualfication;
    }

    public void setPlumberQualfication(List<PlumberQualificationDTO> plumberQualfication) {
        this.plumberQualfication = plumberQualfication;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

	public String getHideConditionFlag() {
		return hideConditionFlag;
	}

	public void setHideConditionFlag(String hideConditionFlag) {
		this.hideConditionFlag = hideConditionFlag;
	}

	public String getLoiNum() {
		return loiNum;
	}

	public void setLoiNum(String loiNum) {
		this.loiNum = loiNum;
	}

	public ServiceMaster getServiceMaster() {
		return serviceMaster;
	}

	public void setServiceMaster(ServiceMaster serviceMaster) {
		this.serviceMaster = serviceMaster;
	}

	public Integer getTotalAmt() {
		return totalAmt;
	}

	public void setTotalAmt(Integer totalAmt) {
		this.totalAmt = totalAmt;
	}
    
    

}
