/**
 *
 */
package com.abm.mainet.common.integration.rest.ui.controller;

import java.io.File;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.annotation.HttpMethodConstraint;
import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.ServletSecurity.TransportGuarantee;
import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.Assert;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.abm.mainet.cfc.challan.domain.ChallanMaster;
import com.abm.mainet.cfc.challan.dto.ChallanDetailsDTO;
import com.abm.mainet.cfc.challan.service.IChallanAtULBCounterService;
import com.abm.mainet.cfc.challan.service.IChallanBankDetailsService;
import com.abm.mainet.cfc.challan.service.IChallanService;
import com.abm.mainet.cfc.loi.service.TbLoiMasService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.dto.OfflineBankDto;
import com.abm.mainet.common.integration.payment.service.IPostPaymentService;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;

/**
 * @author Rahul.Yadav
 *
 */
@Primary
@ServletSecurity(httpMethodConstraints = {
        @HttpMethodConstraint(value = "POST", transportGuarantee = TransportGuarantee.CONFIDENTIAL) })
@RestController
@RequestMapping("/ChallanNumberGenerationController")
public class ChallanNumberGenerationController {

    private static final Logger logger = LoggerFactory.getLogger(ChallanNumberGenerationController.class);

    @Resource
    private IChallanService iChallanService;

    @Resource
    private IChallanBankDetailsService iChallanBankDetailsService;
    
    @Autowired
    private IChallanAtULBCounterService iChallanAtULBCounterService;

    @Resource
    private IFinancialYearService iFinancialYearService;
    
    @Autowired
    IPostPaymentService  iPostPaymentService;
    
    @Autowired
    private ILocationMasService iLocationMasService;
    
    @Autowired
    ISMSAndEmailService ismsAndEmailService;
    
    @Autowired
    private TbLoiMasService tbLoiMasService;
    
    @Autowired
    private IReceivableDemandEntryService receivableDemandEntryService;

    @RequestMapping(value = "/generateChallanNumber", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public Object generateChallanNumber(@RequestBody final CommonChallanDTO requestDTO,
            final HttpServletRequest request, final BindingResult bindingResult) {
        Assert.notNull(requestDTO, "Request DTO Can not be null");
        if (!bindingResult.hasErrors()) {

            try {
                final Object[] finData = iFinancialYearService.getFinacialYearByDate(new Date());
                if ((finData != null) && (finData.length > 0)) {
                    requestDTO.setFinYearEndDate((Date) finData[2]);
                    requestDTO.setFinYearStartDate((Date) finData[1]);
                    requestDTO.setFaYearId(finData[0].toString());
                }
                final ChallanMaster challanNumber = iChallanService.InvokeGenerateChallan(requestDTO);
                requestDTO.setChallanNo(challanNumber.getChallanNo());
                requestDTO.setChallanValidDate(challanNumber.getChallanValiDate());
            } catch (final Exception ex) {
                logger.error("Exception in generate Challan number" + ex);
            }
        }
        return requestDTO;

    }

    // this method is called via POS for all payment through card , cheque or cash
    @RequestMapping(value = "/insertIntoReceiptMaster", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public Object insertIntoReceiptMaster(@RequestBody final CommonChallanDTO requestDTO,
            final HttpServletRequest request, final BindingResult bindingResult) {
        Assert.notNull(requestDTO, "Request DTO Can not be null");
        if (!bindingResult.hasErrors()) {
            try {
            	//Code Commented as Bank Employee Id set at Common Payment Controller for all banks
            	/*
            	if(requestDTO.getOnlineOfflineCheck().equalsIgnoreCase("Y")) {
            		 Organisation org = new Organisation();
            	        org.setOrgid(1L);
            		
            		 Employee emp = employeeService.getEmployeeByLoginName(MainetConstants.NewWaterServiceConstants.SBI_LOGIN_NAME,org, "0");
            		 requestDTO.setUserId(emp.getEmpId());            		
            		
            	}
            	*/
                final Object[] finData = iFinancialYearService.getFinacialYearByDate(new Date());
                if ((finData != null) && (finData.length > 0)) {
                    requestDTO.setFaYearId(finData[0].toString());
                }
                //for online payment location id is head office 
                Long locId=iLocationMasService.getLocIdByLocName(MainetConstants.Location.HEAD_OFFICE);
                requestDTO.setLoggedLocId(locId);
                //because receipt is not generated within transaction so put code of smsemail after tranaction---by default sendSmsEmailFlag=false
                requestDTO.setSendSmsEmailFlag(true);
                TbServiceReceiptMasEntity entity =null;               
                if(MainetConstants.ReceivableDemandEntry.CHALLAN.equals(requestDTO.getApplicationType())) {
                    entity = iChallanService.updateChallanDetailsForOlPayment(requestDTO);
                }else {
                    entity = iChallanService.updateDataAfterPayment(requestDTO);
                }
                if(requestDTO.getRecptId().isEmpty()) {
                    requestDTO.getRecptId().add(entity.getRmRcptid());
                }
                if (entity != null) {
                    requestDTO.setManualReceiptNo(entity.getRmRcptno());
                    requestDTO.setManualReeiptDate(new Date());
                }
                updateSupplementaryBill(requestDTO, requestDTO.getServiceName());
                sendSMSAndEmail(requestDTO, requestDTO.getServiceName());

            } catch (final Exception ex) {
                logger.error("Exception in insert in to receipt master" + ex);
                throw new FrameworkException(ex.getMessage());
            }
        }
        return requestDTO;

    }

    @RequestMapping(value = "/updatePaymentFailureStatus", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    public ResponseEntity<?> updatePaymentFailureStatus(@RequestBody final CommonChallanDTO requestDTO) {
        ResponseEntity<?> responseEntity = null;
        try {
            final Object[] finData = iFinancialYearService.getFinacialYearByDate(new Date());
            if ((finData != null) && (finData.length > 0)) {
                requestDTO.setFaYearId(finData[0].toString());
            }
            iPostPaymentService.postPaymentFailure(requestDTO);
            responseEntity = ResponseEntity.status(HttpStatus.OK).body(requestDTO);
        } catch (final Exception ex) {
            responseEntity = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Exception in updating payment failure status " + ex.getMessage());
            logger.error("Exception in updating payment failure status " + ex);
        }
        return responseEntity;

    }

    @RequestMapping(value = "/getULBBanksForChallanAtBank", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public Object getUlbBanks(@RequestBody final CommonChallanDTO requestDTO, final HttpServletRequest request,
            final BindingResult bindingResult) {
        Assert.notNull(requestDTO, "Request DTO Can not be null");
        List<String> data = null;
        if (!bindingResult.hasErrors()) {

            try {
                data = iChallanService.getBankDetailsList(requestDTO.getBankaAccId(), requestDTO.getOrgId());
                requestDTO.setBankData(data);
            } catch (final Exception ex) {
                logger.error("Exception in getULBBanksForChallanAtBank" + ex);
            }
        }
        return requestDTO;
    }

    @RequestMapping(value = "/getUlbBanksList", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public Object getUlbBanks(@RequestBody final OfflineBankDto requestDTO, final HttpServletRequest request,
            final BindingResult bindingResult) {
        Assert.notNull(requestDTO, "Request DTO Can not be null");
        if (!bindingResult.hasErrors()) {
            final Organisation org = new Organisation();
            org.setOrgid(requestDTO.getOrgId());
            try {
                final Map<Long, String> data = iChallanBankDetailsService.getBankList(org);
                requestDTO.setBankData(data);
                requestDTO.setStatus(MainetConstants.FlagS);
            } catch (final Exception ex) {
                requestDTO.setStatus(MainetConstants.RnLCommon.F_FLAG);
                logger.error("Exception in getUlbBanksList" + ex);
            }
        }
        return requestDTO;
    }
    
    /**
     * this method is used for send SMS and Email to applicant for service payment
     * @param receiptMaster
     * @param offline
     * @param serviceName
     */
    private void sendSMSAndEmail(CommonChallanDTO offline, String serviceName) {
        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
        File file=null;
        dto.setAppName(offline.getApplicantName());
        dto.setMobnumber(offline.getMobileNumber());
        dto.setRmRcptno(offline.getRmRcptno());
        dto.setTxnDateTime(offline.getTxnDateTime());
        dto.setTxnId(offline.getTxnId());
        dto.setEmail(offline.getEmailId());
        dto.setConnectionNo(offline.getConnectionNo());
        if (offline.getApplNo() != null) {
            dto.setAppNo(offline.getApplNo().toString());
        }
        dto.setChallanAmt(offline.getAmountToPay());
        if(offline.getRebateAmt()!=null) { 
            dto.setAmount((Double.valueOf(offline.getAmountToPay())-offline.getRebateAmt()));   // actual payAmount
        }else {            
            dto.setAmount(Double.valueOf(offline.getAmountToPay()));
        }
        dto.setServName(serviceName);
        dto.setUserId(offline.getUserId());
        String paymentUrl = MainetConstants.SMS_EMAIL_URL.CHALLAN_AT_ULB_COUNTER;
        if (offline.getLoiNo() != null && !offline.getLoiNo().isEmpty()) {
            dto.setLoiNo(offline.getLoiNo());
            paymentUrl = MainetConstants.SMS_EMAIL_URL.LOI_PAYMENT;
        }
        if (serviceName != null) {
            if (!offline.getSupplementryBillList().isEmpty() && !offline.getRecptId().isEmpty()) {
                if (offline.getApplNo() != 0) {
                    file = new File(Filepaths.getfilepath() + receivableDemandEntryService
                            .printSupplementryBill(offline.getRecptId().get(0), MainetConstants.ReceivableDemandEntry.IDN,null,null,null));
                } else {
                    file = new File(Filepaths.getfilepath() + receivableDemandEntryService
                            .printSupplementryBill(offline.getRecptId().get(0), MainetConstants.ReceivableDemandEntry.CCN,null,null,null));
                }
            } else if ((serviceName.equals(MainetConstants.NewWaterServiceConstants.WSC)
                    || serviceName.equals(MainetConstants.NewWaterServiceConstants.WNC)) && !offline.getRecptId().isEmpty()) {
                logger.info("==========Calling printSupplementryBill() Method==========");
                file = new File(Filepaths.getfilepath() + receivableDemandEntryService
                        .printSupplementryBill(offline.getRecptId().get(0), MainetConstants.ReceivableDemandEntry.CHALLAN,null,null,null));
            } else {
                logger.info("==========Calling generateReceiptAfterPayment() Method==========");
                file = new File(Filepaths.getfilepath()
                        + tbLoiMasService.generateReceiptAfterPayment(offline.getManualReceiptNo(), offline.getServiceId(),null,null));
            }
        }
        if(file!=null) {
        dto.getFilesForAttach().add(file);
        }
        Organisation org = new Organisation();
        org.setOrgid(offline.getOrgId());
        int langId = Utility.getDefaultLanguageId(org);
        ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.CFC_CENTER, paymentUrl,
                PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL, dto, org, langId);
    }
    
    private void updateSupplementaryBill(CommonChallanDTO offline, String serviceName) {
        if (serviceName != null) {
            if (!offline.getSupplementryBillList().isEmpty() && !offline.getRecptId().isEmpty()) {
                receivableDemandEntryService.updateReceivableDemandEntryAfterOlPayment(offline);
            }
        }
    }
    
    @RequestMapping(value = "/getChallanDetails", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public ChallanDetailsDTO getChallanDetails(@RequestBody final CommonChallanDTO requestDTO,
            final HttpServletRequest request, final BindingResult bindingResult) {        
        ChallanDetailsDTO challan = null;
        if (!bindingResult.hasErrors()) {
            try {                
                final ChallanMaster challanMaster = iChallanService.getchallanOfflineType(Long.valueOf(requestDTO.getUniquePrimaryId()), requestDTO.getOrgId());
                challan = iChallanAtULBCounterService.getChallanDetails(Long.valueOf(challanMaster.getChallanNo()),Long.valueOf(requestDTO.getUniquePrimaryId()), requestDTO.getOrgId(), requestDTO.getLangId());
            } catch (final Exception ex) {
                logger.error("Exception in getting Challan details" + ex);
                throw new FrameworkException("Exception Occured While fetching Challan Details for :" +requestDTO.getUniquePrimaryId() , ex);
            }
        }
        return challan;
    }
    
  
    
    
    
}
