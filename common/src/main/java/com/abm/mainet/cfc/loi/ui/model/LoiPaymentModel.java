/**
 *
 */
package com.abm.mainet.cfc.loi.ui.model;

import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;

import javax.annotation.Resource;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.util.ClassUtils;
import org.springframework.util.ReflectionUtils;

import com.abm.mainet.cfc.challan.domain.ChallanMaster;
import com.abm.mainet.cfc.challan.dto.ChallanReceiptPrintDTO;
import com.abm.mainet.cfc.challan.service.IChallanService;
import com.abm.mainet.cfc.loi.dto.LoiPaymentSearchDTO;
import com.abm.mainet.cfc.loi.dto.LoiPrintDTO;
import com.abm.mainet.cfc.loi.dto.TbLoiDet;
import com.abm.mainet.cfc.loi.dto.TbLoiMas;
import com.abm.mainet.cfc.loi.service.TbLoiDetService;
import com.abm.mainet.cfc.loi.service.TbLoiMasService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dao.ICFCApplicationMasterDAO;
import com.abm.mainet.common.domain.CFCApplicationAddressEntity;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.master.dto.TbServicesMst;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbCfcApplicationMstService;
import com.abm.mainet.common.master.service.TbServicesMstService;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ICFCApplicationAddressService;
import com.abm.mainet.common.service.ICFCApplicationMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowRequest;
import com.abm.mainet.common.workflow.service.IWorkflowRequestService;



/**
 * @author Rahul.Yadav
 *
 */
@Primary @Component
@Scope("session")
public class LoiPaymentModel extends AbstractFormModel {

    private static final long serialVersionUID = 918120968839859874L;

    private static final Logger logger = LoggerFactory.getLogger(LoiPaymentModel.class);

    @Autowired
    private TbLoiMasService itbLoiMasService;

    @Autowired
    private TbLoiDetService itbLoidetService;

    @Autowired
    private IChallanService iChallanService;

    @Autowired
    private ICFCApplicationMasterService iCFCApplicationMasterService;

    @Autowired
    private TbServicesMstService iTbServicesMstService;

    @Autowired
    private ICFCApplicationAddressService iCFCApplicationAddressService;
    
    @Autowired
    private   TbCfcApplicationMstService tbCfcApplicationMstService;
    
    @Autowired
    private MessageSource messageSource;
    
    @Autowired
    private ICFCApplicationMasterDAO iCFCApplicationMasterDAO;

    @Autowired
    private IWorkflowRequestService workflowRequestService;
    
    @Autowired
    private CommonService commonService;
    
    @Resource
    private DepartmentService departmentService;

    private TbLoiMas loiMaster = new TbLoiMas();

    private LoiPaymentSearchDTO searchDto = new LoiPaymentSearchDTO();

    private List<TbLoiDet> loiDetail = null;

    private ChallanReceiptPrintDTO receiptDto = null;

    private Long applicationId;

    private String loiNo;

    private Date loiDate;

    private String pageUrl;
    
    private String refNum;

    /**
     * @return
     */
    public boolean getLoiData() {

        logger.info("start the  getLoiData()");
        LoiPaymentSearchDTO dto = null;
        final LoiPaymentSearchDTO searchdata = getSearchDto();
        final ApplicationSession appSession = ApplicationSession.getInstance();

        if ((searchdata.getApplicationId() == null) && ((searchdata.getLoiNo() == null) || searchdata.getLoiNo().isEmpty())
                && (searchdata.getLoiDate() == null)) {
            setLoiMaster(new TbLoiMas());
            addValidationError(appSession.getMessage("loiPay.msg.appId"));
            return false;
        } else if ((searchdata.getLoiNo() != null) && !searchdata.getLoiNo().isEmpty() && (searchdata.getLoiDate() == null)) {
            setLoiMaster(new TbLoiMas());
            addValidationError(appSession.getMessage("loiPay.msg.appId"));
            return false;
        } else if (((searchdata.getLoiNo() == null) || searchdata.getLoiNo().isEmpty()) && (searchdata.getLoiDate() != null)) {
            setLoiMaster(new TbLoiMas());
            addValidationError(appSession.getMessage("loiPay.msg.appId"));
            return false;
        }
        getSearchDto().setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());

        final TbLoiMas master = itbLoiMasService.findLoiMasBySearchCriteria(searchdata);

        if (master != null) {
            dto = itbLoidetService.findLoiDetailsByLoiMasAndOrgId(master, searchdata.getOrgId());
            final TbCfcApplicationMstEntity applicationMaster = iCFCApplicationMasterService
                    .getCFCApplicationByApplicationId(master.getLoiRefId(), searchdata.getOrgId());
            String userName = (applicationMaster.getApmFname() == null ? MainetConstants.BLANK
                    : applicationMaster.getApmFname() + MainetConstants.WHITE_SPACE);
            userName += applicationMaster.getApmMname() == null ? MainetConstants.BLANK
                    : applicationMaster.getApmMname() + MainetConstants.WHITE_SPACE;
            userName += applicationMaster.getApmLname() == null ? MainetConstants.BLANK : applicationMaster.getApmLname();
            getSearchDto().setApplicantName(userName);
            final TbServicesMst serviceMst = iTbServicesMstService.findById(master.getLoiServiceId());
            if (serviceMst != null) {
                getSearchDto().setServiceId(serviceMst.getSmServiceId());
                getSearchDto().setServiceName(serviceMst.getSmServiceName());
                getSearchDto().setServiceDays(serviceMst.getSmServiceDuration());
                	if(serviceMst.getSmShortdesc()!=null && (serviceMst.getSmShortdesc().equals(MainetConstants.WaterServiceShortCode.REGULAR_RENEWAL) || 
                			serviceMst.getSmShortdesc().equals(MainetConstants.WaterServiceShortCode.DUPLICATE_PLUMBER_LICENSE))) {
                	Long licNumber=	tbCfcApplicationMstService.fetchLicNumByApplicationId(applicationMaster.getApmApplicationId(), serviceMst.getSmShortdesc(), searchdata.getOrgId());
                	 getSearchDto().setLicNum(licNumber);
                	}
            }
            
            final CFCApplicationAddressEntity address = iCFCApplicationAddressService
                    .getApplicationAddressByAppId(master.getLoiRefId(), searchdata.getOrgId());
            if (address != null) {
                getSearchDto().setEmail(address.getApaEmail());
                getSearchDto().setMobileNo(address.getApaMobilno());
            }
        }

        getSearchDto().setLoiMasData(master);
        if (dto != null) {
            getSearchDto().setChargeDesc(dto.getChargeDesc());
            getSearchDto().setTotal(dto.getTotal());
            getSearchDto().setLoiCharges(dto.getLoiCharges());
            getOfflineDTO().setAmountToShow(dto.getTotal());
        }

        if ((searchdata != null) && (searchdata.getLoiMasData() != null)) {
            setLoiMaster(searchdata.getLoiMasData());
            getLoiMaster().setLoiRecordFound(MainetConstants.Common_Constant.YES);
            return true;
        }
        setLoiMaster(new TbLoiMas());
        getLoiMaster().setLoiRecordFound(MainetConstants.Common_Constant.NO);
        return false;
    }

    @Override
    public boolean saveForm() {

        logger.info("start the  saveForm()");
        final CommonChallanDTO offline = getOfflineDTO();
        /*
         * final String modeDesc = getNonHierarchicalLookUpObject( offline.getOflPaymentMode()).getLookUpCode();
         * offline.setOfflinePaymentText(modeDesc);
         */
        // validateBean(offline, CommonOfflineMasterValidator.class);

        final ApplicationSession appSession = ApplicationSession.getInstance();
        
        if(offline.getCharges()!=null&&(offline.getAmountToShow().longValue()!=offline.getCharges().longValue())) {
        	addValidationError("Partial Payment Is Not Allowed");
        	return false;
        }

        /*
         * if (hasValidationErrors()) { return false; }
         */
        setChallanDToandSaveChallanData(offline, getSearchDto());
        
       TbCfcApplicationMstEntity applicationMaster = iCFCApplicationMasterDAO.getCFCApplicationMasterByApplicationId(offline.getApplNo(), offline.getOrgId());
        if (null != applicationMaster.getAapleSarkarId()) {
			try {
				WorkflowRequest workflowRequest = workflowRequestService.getWorkflowRequestByAppIdOrRefId(
						offline.getApplNo(), null,
						UserSession.getCurrent().getOrganisation().getOrgid());
				if (workflowRequest.getStatus().equalsIgnoreCase("CLOSED")) {
					logger.info("Status Closed need to update status for" + offline.getApplNo());
					commonService.updateAapleSarakarAfterApproval(String.valueOf(offline.getApplNo()),
							UserSession.getCurrent().getOrganisation().getOrgid(), String.valueOf(getSearchDto().getServiceDays()), null);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
        
        setSuccessMessage(appSession.getMessage("loi.Payment.sucess")
                + getLoiMaster().getLoiNo());
        return true;
    }

    private void setChallanDToandSaveChallanData(final CommonChallanDTO offline, final LoiPaymentSearchDTO loiPaymentSearchDTO) {
        offline.setTaskId(this.getTaskId());
        offline.setApplNo(loiPaymentSearchDTO.getLoiMasData().getLoiRefId());
        offline.setAmountToPay(loiPaymentSearchDTO.getLoiMasData().getLoiAmount().toString());
        offline.setEmailId(loiPaymentSearchDTO.getEmail());
        offline.setApplicantName(loiPaymentSearchDTO.getApplicantName());
        offline.setMobileNumber(loiPaymentSearchDTO.getMobileNo());
        offline.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED);
        offline.setServiceId(loiPaymentSearchDTO.getLoiMasData().getLoiServiceId());
        offline.setDocumentUploaded(false);
        offline.setLoiNo(loiPaymentSearchDTO.getLoiMasData().getLoiNo());
        offline.setMultipleReciptFlag(MainetConstants.SUCCESS);
        offline.setUserId(UserSession.getCurrent().getEmployee().getEmpId());
        offline.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
        offline.setLangId(UserSession.getCurrent().getLanguageId());
        offline.setLgIpMac(UserSession.getCurrent().getEmployee().getEmppiservername());
        offline.setFaYearId(UserSession.getCurrent().getFinYearId());
        offline.setFinYearStartDate(UserSession.getCurrent().getFinStartDate());
        offline.setFinYearEndDate(UserSession.getCurrent().getFinEndDate());
        offline.setEmpType(UserSession.getCurrent().getEmployee().getEmplType());
        offline.setCuCounterid(UserSession.getCurrent().getEmployee().getCounterId());
        offline.setLoggedLocId(UserSession.getCurrent().getLoggedLocId());
        final SimpleDateFormat sdf1 = new SimpleDateFormat(MainetConstants.YEAR_FORMAT1);
        final String startYear = sdf1.format(UserSession
                .getCurrent().getFinStartDate());
        final String endYaer = sdf1.format(UserSession
                .getCurrent().getFinEndDate());
        offline.setRecptPrefix(startYear + endYaer + MainetConstants.HE + MainetConstants.FlagP);
        if (loiPaymentSearchDTO.getLoiCharges() != null) {
            for (final Entry<Long, Double> entry : loiPaymentSearchDTO.getLoiCharges().entrySet()) {
                offline.getFeeIds().put(entry.getKey(), entry.getValue());
            }
        }
        if (offline.getOnlineOfflineCheck().equals(MainetConstants.PAYMENT_TYPE.PAY_BY_POS)) {
            Long modeId = CommonMasterUtility
                    .getValueFromPrefixLookUp(MainetConstants.PAYMENT_TYPE.PAY_BY_POS, "PAY", UserSession.getCurrent().getOrganisation())
                    .getLookUpId();
            // modeDto.setPayModeIn(modeId);
            // modeDto.setAmount(this.getPayAmount().longValue());
            offline.getMultiModeList().get(0).setPayModeIn(modeId);
            offline.getMultiModeList().get(0).setAmount(loiPaymentSearchDTO.getLoiMasData().getLoiAmount().doubleValue());
        }
        final TbServicesMst serviceMst = iTbServicesMstService.findById(getSearchDto().getServiceId());
        offline.setDeptId(serviceMst.getCdmDeptId());
        offline.setOfflinePaymentText(CommonMasterUtility
                .getNonHierarchicalLookUpObject(offline.getOflPaymentMode(),
                        UserSession.getCurrent().getOrganisation())
                .getLookUpCode());
        if ((offline.getOnlineOfflineCheck() != null)
                && offline.getOnlineOfflineCheck().equals(MainetConstants.PAYMENT_TYPE.OFFLINE)) {
            final ChallanMaster master = iChallanService.InvokeGenerateChallan(offline);
            offline.setChallanValidDate(master.getChallanValiDate());
            offline.setChallanNo(master.getChallanNo());
        } else if ((offline.getOnlineOfflineCheck() != null)
                && (offline.getOnlineOfflineCheck().equals(MainetConstants.PAYMENT_TYPE.PAY_AT_COUNTER) || offline.getOnlineOfflineCheck().equals(MainetConstants.PAYMENT_TYPE.PAY_BY_POS))) {
            final ChallanReceiptPrintDTO printDto = iChallanService.savePayAtUlbCounter(offline);
            setReceiptDTO(printDto);
        }
        setOfflineDTO(offline);
        
        final TbServicesMst serviceMst1 = iTbServicesMstService.findById(offline.getServiceId());
        
        if(serviceMst.getSmShortdesc().equalsIgnoreCase("CLR")) {
        String deptCode = null;
        
        try {
        
        if(offline.getApplNo() != null ) {
           //deptCode = departmentService.getDeptCode(serviceReceiptMaster.getDpDeptId());
        	CommonChallanDTO result = new CommonChallanDTO();
        	String serviceClassName = null;
        	Class<?> clazz = null;
        	
        	deptCode= departmentService.getDeptCode(offline.getDeptId());
        	Object dynamicServiceInstance = null;
        	
            serviceClassName = messageSource.getMessage(
                    ApplicationSession.getInstance().getMessage(MainetConstants.ReceivableDemandEntry.GET_CONSULTANT_RENEWAL_DETAILS)+ deptCode,
                    new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH);
            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName )) {
                clazz = ClassUtils.forName(serviceClassName,
                        ApplicationContextProvider.getApplicationContext().getClassLoader());
                dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getAutowireCapableBeanFactory()
                        .autowire(clazz, 2, false);
                final Method method = ReflectionUtils.findMethod(clazz,
                        MainetConstants.ReceivableDemandEntry.GET_CONSULTANT_RENEWAL_RECEIPTID,
                        new Class[] { Long.class, Long.class });
                 ReflectionUtils.invokeMethod(method, dynamicServiceInstance,
                        new Object[] { offline.getApplNo(), offline.getRecptId().get(0) });
                //result.setStatus(MainetConstants.ReceivableDemandEntry.CONNECTION);
                
            }
        }
        
        }catch (Exception e) {
            //LOGGER.error("Exception while finding reference Number  :" + offline.getApplNo(), e);
           // return result;
        }
        }
    }

    public List<LoiPrintDTO> getLoiPrintingData(final long gmId, final long orgid) {

        logger.info("start the getLoiPrintingData()");
        List<LoiPrintDTO> list = null;
        final List<TbLoiMas> loimas = itbLoiMasService.getLoiPrintIngData(orgid);
        if (loimas != null) {
            list = new ArrayList<>();
            LoiPrintDTO printDTO = null;

            for (final TbLoiMas master : loimas) {
                printDTO = new LoiPrintDTO();
                final TbServicesMst serviceMst = iTbServicesMstService.findById(master.getLoiServiceId());
                if ((serviceMst != null) && master.getLoiPaid().equalsIgnoreCase(MainetConstants.Common_Constant.NO)) {
                    printDTO.setLoiServiceId(serviceMst.getSmServiceId());
                    printDTO.setServiceName(serviceMst.getSmServiceName());
                    printDTO.setLoiAmount(master.getLoiAmount().doubleValue());
                    printDTO.setLoiApplicationId(master.getLoiApplicationId());
                    printDTO.setLoiDate(master.getLoiDate());
                    printDTO.setLoiId(master.getLoiId());
                    printDTO.setLoiNo(master.getLoiNo());
                    printDTO.setLoiRefId(master.getLoiRefId());
                    printDTO.setLoiServiceId(master.getLoiServiceId());
                    printDTO.setLoiPaid(MainetConstants.PAYMENT_STATUS.PENDING);
                    list.add(printDTO);
                }
            }
        }

        return list;
    }

    public TbLoiMas getLoiMaster() {
        return loiMaster;
    }

    public void setLoiMaster(final TbLoiMas loiMaster) {
        this.loiMaster = loiMaster;
    }

    public List<TbLoiDet> getLoiDetail() {
        return loiDetail;
    }

    public void setLoiDetail(final List<TbLoiDet> loiDetail) {
        this.loiDetail = loiDetail;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(final Long applicationId) {
        this.applicationId = applicationId;
    }

    public String getLoiNo() {
        return loiNo;
    }

    public void setLoiNo(final String loiNo) {
        this.loiNo = loiNo;
    }

    public Date getLoiDate() {
        return loiDate;
    }

    public void setLoiDate(final Date loiDate) {
        this.loiDate = loiDate;
    }

    public LoiPaymentSearchDTO getSearchDto() {
        return searchDto;
    }

    public void setSearchDto(final LoiPaymentSearchDTO searchDto) {
        this.searchDto = searchDto;
    }

    public String getPageUrl() {
        return pageUrl;
    }

    public void setPageUrl(final String pageUrl) {
        this.pageUrl = pageUrl;
    }

    public ChallanReceiptPrintDTO getReceiptDto() {
        return receiptDto;
    }

    public void setReceiptDto(final ChallanReceiptPrintDTO receiptDto) {
        this.receiptDto = receiptDto;
    }

	public String getRefNum() {
		return refNum;
	}

	public void setRefNum(String refNum) {
		this.refNum = refNum;
	}

}
