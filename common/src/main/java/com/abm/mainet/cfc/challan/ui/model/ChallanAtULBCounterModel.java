/**
 *
 */
package com.abm.mainet.cfc.challan.ui.model;

import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.util.ClassUtils;
import org.springframework.util.ReflectionUtils;

import com.abm.mainet.cfc.challan.dto.ChallanDetailsDTO;
import com.abm.mainet.cfc.challan.dto.ChallanReceiptPrintDTO;
import com.abm.mainet.cfc.challan.dto.ChallanRegenerateDTO;
import com.abm.mainet.cfc.challan.service.IChallanAtULBCounterService;
import com.abm.mainet.cfc.challan.service.IChallanService;
import com.abm.mainet.cfc.challan.ui.validator.CommonOfflineMasterValidator;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.CFCApplicationAddressEntity;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.payment.dto.PaymentRequestDTO;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbCfcApplicationMstService;
import com.abm.mainet.common.service.ICFCApplicationAddressService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;

/**
 * @author Lalit.Prusti
 *
 */
@Primary @Component
@Scope(value = "session")
public class ChallanAtULBCounterModel extends
        AbstractFormModel {

    private static final long serialVersionUID = -4698420347491208550L;

    @Autowired
    private IChallanAtULBCounterService iChallanAtULBCounterService;

    @Autowired
    private IChallanService iChallanService;

    @Autowired
    private ICFCApplicationAddressService iCFCApplicationAddressService;
    
    @Autowired
    private ServiceMasterService serviceMasterService;
    
    @Autowired
    private MessageSource messageSource;
    
    @Resource
    private DepartmentService departmentService;
    

    @Autowired
    private TbCfcApplicationMstService tbCfcApplicationMstService;

    private String applicationNo;
    private Long challanNo;
    private ChallanDetailsDTO challanDetails;
    private CommonChallanDTO offline;
     

    private String pageUrlFlag;

    private boolean expiredFlag;
    
    private boolean redirectFromIndex=false;

    @Override
    public boolean saveForm() {
        boolean result = false;
        if(getOffline().getCharges()!=null&&(challanDetails.getChallanAmount()!=getOffline().getCharges())) {
        	addValidationError("Partial Payment Is Not Allowed");
        	return false;
        }
        final CommonChallanDTO offlineMaster = getOffline();
        UserSession session = UserSession.getCurrent();
        Employee emp = session.getEmployee();
        if (MainetConstants.PAYMENT.PAY_AT_ULB_COUNTER.equalsIgnoreCase(getOffline().getOnlineOfflineCheck())) {
            offlineMaster.setOnlineOfflineCheck(MainetConstants.PAYMENT.PAY_AT_ULB_COUNTER);
        } else {
        	offlineMaster.setOnlineOfflineCheck(MainetConstants.PAYMENT_TYPE.PAY_BY_POS);
        }
        offlineMaster.setLoggedLocId(session.getLoggedLocId());
        offlineMaster.setCuCounterid(emp.getCounterId());
        
        ServiceMaster servicemst= serviceMasterService.getServiceMaster(challanDetails.getMasterServiceId(),session.getOrganisation().getOrgid());
        final SimpleDateFormat sdf1 = new SimpleDateFormat(MainetConstants.YEAR_FORMAT1);
        final String startYear = sdf1.format(session.getFinStartDate());
        final String endYaer = sdf1.format(session.getFinEndDate());
        if(servicemst.getSmShortdesc().equals(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE)||servicemst.getSmShortdesc().equals(MainetConstants.WaterServiceShortCode.DUPLICATE_PLUMBER_LICENSE)||servicemst.getSmShortdesc().equals(MainetConstants.WaterServiceShortCode.New_Consultant_LICENSE)) {
             offlineMaster.setRecptPrefix(startYear + endYaer + MainetConstants.WOR);
        }else if(servicemst.getSmShortdesc().equals(MainetConstants.WaterServiceShortCode.REGULAR_RENEWAL)||servicemst.getSmShortdesc().equals(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL)||servicemst.getSmShortdesc().equals(MainetConstants.WaterServiceShortCode.CONSULTANT_LICENSE_RENEWAL)) {
        	 offlineMaster.setRecptPrefix(startYear + endYaer + MainetConstants.WOD);
        }
        validateBean(getOffline(), CommonOfflineMasterValidator.class);
        if (!hasValidationErrors()) {
        	
        	if (offlineMaster.getOnlineOfflineCheck().equals(MainetConstants.PAYMENT_TYPE.PAY_BY_POS)) {
                Long modeId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.PAYMENT_TYPE.PAY_BY_POS, "PAY", session.getOrganisation())
                        .getLookUpId();
                offlineMaster.getMultiModeList().get(0).setPayModeIn(modeId);
                offlineMaster.getMultiModeList().get(0).setAmount(Double.valueOf(offlineMaster.getAmountToPay()));
            }
        	
            offlineMaster.setLgIpMac(emp.getEmppiservername());
            challanDetails.setUserId(UserSession.getCurrent().getEmployee().getEmpId());
            final TbServiceReceiptMasEntity serviceReceiptMaster = iChallanAtULBCounterService
                    .updateChallanDetailsWithsmsEmail(
                            challanDetails,
                            offlineMaster, session
                                    .getOrganisation(),
                            this.getTaskId(), emp.getEmplType(), emp.getEmpId(), emp.getEmpname());
          
            if (serviceReceiptMaster != null) {
                final ChallanReceiptPrintDTO printDTO = iChallanService.setValuesAndPrintReport(serviceReceiptMaster,
                        challanDetails);
                printDTO.setSmServiceId(serviceReceiptMaster.getSmServiceId());
                setReceiptDTO(printDTO);
                
                iChallanAtULBCounterService.sendMail(challanDetails,serviceReceiptMaster,session.getOrganisation());
                
                if(servicemst.getSmShortdesc().equalsIgnoreCase("CLR")) {
                String deptCode = null;
                
                try {
                
                if(offlineMaster.getApplNo() != null ) {
                    String serviceClassName = null;
                	Class<?> clazz = null;
                	deptCode= departmentService.getDeptCode(offlineMaster.getDeptId());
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
                                new Object[] { offlineMaster.getApplNo(), printDTO.getReceiptId() });
                  }
                }
                
                }catch (Exception e) {
                    //LOGGER.error("Exception while finding reference Number  :" + offline.getApplNo(), e);
                   // return result;
                }
                }
                
                setSuccessMessage("Challan amount paid successfully.Proceed to print receipt.");
                result = true;
            }
        }
        return result;
    }

    public void searchChallanDetails(boolean isFromDashboard) {
        if ((null == applicationNo) && (null == challanNo)) {
            addValidationError(getAppSession().getMessage(
                    "search.criteria"));
        } else {
            final long orgId = UserSession.getCurrent()
                    .getOrganisation().getOrgid();
            final long langId = UserSession.getCurrent()
                    .getLanguageId();
              ChallanDetailsDTO challan=null;
            if(this.getApplicationNo()!=null &&  !this.getApplicationNo().equals(MainetConstants.BLANK) && !this.getApplicationNo().matches("[0-9]+")) {
            final Long applicationId = tbCfcApplicationMstService.fetchApplicationIdByRefNum(this.getApplicationNo(), UserSession.getCurrent().getOrganisation().getOrgid());
            this.setApmApplicationId(applicationId); 
            challan = iChallanAtULBCounterService
                    .getChallanDetails(challanNo,
                    		applicationId, orgId, langId);
            }else {
            	if(this.getApplicationNo()!=null && !this.getApplicationNo().equals(MainetConstants.BLANK)) {
            		challan = iChallanAtULBCounterService
                            .getChallanDetails(challanNo,Long.valueOf(this.getApplicationNo()), orgId, langId);
            		if(challan !=null)
                	 this.setApmApplicationId(challan.getApplicationId()); 
            	}else {
            		challan = iChallanAtULBCounterService
                            .getChallanDetails(challanNo,null, orgId, langId);
            		if(challan !=null) {
                	 this.setApmApplicationId(challan.getApplicationId()); 
            		}
            	}
            	
        }
            
             
            if (null != challan) {                
                ServiceMaster servicemst = serviceMasterService.getServiceMaster(challan.getMasterServiceId(), orgId);//Enhancement #138165
                if (!isFromDashboard && servicemst != null && (MainetConstants.NewWaterServiceConstants.WSC.equals(servicemst.getSmShortdesc())
                        || MainetConstants.NewWaterServiceConstants.WNC.equals(servicemst.getSmShortdesc()))) {
                    addValidationError("Kindly pay challan payment from dashboard only");
                } else {
                setChallanDetails(challan);
                final SimpleDateFormat dateFormatter = new SimpleDateFormat(MainetConstants.COMMON_DATE_FORMAT);
                Date today = null;
                Date challanExpDate = null;
                String challanExpDateStr = null;
                try {
                    today = dateFormatter.parse(dateFormatter.format(new Date()));
                    challanExpDateStr = dateFormatter.format(challan.getChallanExpierdDate());
                    challanExpDate = dateFormatter.parse(challanExpDateStr);
                } catch (final ParseException e) {
                    e.printStackTrace();
                }
                if (today.after(challanExpDate)) {
                    setExpiredFlag(true);
                    addValidationError(getAppSession().getMessage("Challan has expired on date: " + challanExpDateStr));
                }
                }
            } else {
                addValidationError(getAppSession().getMessage("challan.noRecord"));
            }
        }
    }
    //Added For Pos
    public void redirectToPayDetails(final HttpServletRequest httpServletRequest,
            final PaymentRequestDTO payURequestDTO) {
        payURequestDTO.setUdf3("AdminHome.html");
        // payURequestDTO.setUdf5(MainetConstants.NewWaterServiceConstants.WNC);
        payURequestDTO.setServiceId(challanDetails.getSmServiceId());
        payURequestDTO.setApplicationId(String.valueOf(challanDetails.getApplicationId()));
        payURequestDTO.setDueAmt(new BigDecimal(challanDetails.getChallanAmount()));
        payURequestDTO.setEmail(challanDetails.getEmailId());
        payURequestDTO.setMobNo(challanDetails.getMobileNo());
        String name = challanDetails.getApplicantName();
        payURequestDTO.setApplicantName(name.trim());

    }

    

    public String getApplicationNo() {
		return applicationNo;
	}

	public void setApplicationNo(String applicationNo) {
		this.applicationNo = applicationNo;
	}

	public Long getChallanNo() {
        return challanNo;
    }

    public void setChallanNo(final Long challanNo) {
        this.challanNo = challanNo;
    }

    public ChallanDetailsDTO getChallanDetails() {
        return challanDetails;
    }

    public void setChallanDetails(
            final ChallanDetailsDTO challanDetails) {
        this.challanDetails = challanDetails;
    }

    public CommonChallanDTO getOffline() {
        return offline;
    }

    public void setOffline(final CommonChallanDTO offline) {
        this.offline = offline;
    }

    public String getPageUrlFlag() {
        return pageUrlFlag;
    }

    public void setPageUrlFlag(final String pageUrlFlag) {
        this.pageUrlFlag = pageUrlFlag;
    }

    public boolean isExpiredFlag() {
        return expiredFlag;
    }

    public void setExpiredFlag(final boolean expiredFlag) {
        this.expiredFlag = expiredFlag;
    }

    /**
     * @param applicationNo
     * @param challanNo
     * @return
     * @throws LinkageError
     * @throws ClassNotFoundException
     */
    public boolean regenerateChallan() throws ClassNotFoundException, LinkageError {
        boolean result = false;
        final ChallanRegenerateDTO dto = iChallanAtULBCounterService.calculateChallanAmount(getChallanDetails());
        if (dto != null) {
            final CommonChallanDTO challanData = iChallanAtULBCounterService.regenerateChallanAndInactiveOld(getChallanDetails(),
                    dto);
            final CFCApplicationAddressEntity address = iCFCApplicationAddressService
                    .getApplicationAddressByAppId(challanData.getApplNo(), UserSession.getCurrent().getOrganisation().getOrgid());
            challanData.setEmailId(address.getApaEmail());
            challanData.setMobileNumber(address.getApaMobilno());
            setApplicationNo(challanData.getApplNo().toString());
            setChallanNo(Long.valueOf(challanData.getChallanNo()));
            setOfflineDTO(challanData);
            result = true;
        }
        return result;
    }

	public boolean isRedirectFromIndex() {
		return redirectFromIndex;
	}

	public void setRedirectFromIndex(boolean redirectFromIndex) {
		this.redirectFromIndex = redirectFromIndex;
	}
	
	
	 public void searchReceiptDetails() {
	        if ((null == applicationNo) && (null == challanNo)) {
	            addValidationError(getAppSession().getMessage(
	                    "search.criteria"));
	        } else {
	            if(this.getApplicationNo()!=null &&  !this.getApplicationNo().equals(MainetConstants.BLANK) && !this.getApplicationNo().matches("[0-9]+")) {
	            final Long applicationId = tbCfcApplicationMstService.fetchApplicationIdByRefNum(this.getApplicationNo(), UserSession.getCurrent().getOrganisation().getOrgid());
	            this.setApmApplicationId(applicationId); 
	           
	            }
	        
	        }
	    }
	
	

}
