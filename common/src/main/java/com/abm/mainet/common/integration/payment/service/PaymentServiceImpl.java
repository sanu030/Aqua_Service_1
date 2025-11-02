/**
 *
 */
package com.abm.mainet.common.integration.payment.service;

import java.io.File;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.joda.time.DateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ClassUtils;
import org.springframework.util.ReflectionUtils;

import com.abm.mainet.bill.service.BillDetailsService;
import com.abm.mainet.cfc.challan.service.IChallanAtULBCounterService;
import com.abm.mainet.cfc.challan.service.IChallanService;
import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.cfc.loi.service.TbLoiMasService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.MainetConstants.PAYMENT_POSTING_API;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.dao.IDepartmentDAO;
import com.abm.mainet.common.dao.IOrganisationDAO;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.CommonChallanPayModeDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDetailsDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.integration.dto.PaymentDetailSearchDTO;
import com.abm.mainet.common.integration.dto.PaymentDetailsResponseDTO;
import com.abm.mainet.common.integration.dto.PaymentPostingDto;
import com.abm.mainet.common.integration.dto.ResponseMessageDto;
import com.abm.mainet.common.integration.payment.dao.PaymentDAO;
import com.abm.mainet.common.integration.payment.dto.PaymentRequestDTO;
import com.abm.mainet.common.integration.payment.entity.PGBankDetail;
import com.abm.mainet.common.integration.payment.entity.PGBankParameter;
import com.abm.mainet.common.integration.payment.entity.PaymentTransactionMas;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.EncryptionAndDecryption;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@Primary @Service
@Scope(proxyMode = ScopedProxyMode.INTERFACES)
@EnableTransactionManagement
public class PaymentServiceImpl implements PaymentService {

    protected Logger LOG = Logger.getLogger(PaymentServiceImpl.class);
    
    private ObjectMapper mapper = new ObjectMapper();

    @Resource
    private PaymentDAO paymentDAO;

    @Resource
    IOrganisationDAO orgDAO;
    
    @Resource
    private IChallanService iChallanService;
    
    @Resource
    IDepartmentDAO departmentDAO;

    @Resource
    private IFinancialYearService iFinancialYearService;
    
    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @Resource
    private ServiceMasterService serviceMasterService;
    
    @Autowired
    private ILocationMasService iLocationMasService;
    
    @Autowired
    ISMSAndEmailService ismsAndEmailService;
    
    @Autowired
    private TbLoiMasService tbLoiMasService;
    
    @Autowired
    private IReceivableDemandEntryService receivableDemandEntryService;
    
    @Autowired
    private IEmployeeService employeeService;
    
    @Resource
    private DepartmentService departmentService;

    @Autowired
    private MessageSource messageSource;
    
    @Autowired
    private IChallanAtULBCounterService iChallanAtULBCounterService;
    
    @Autowired
    private TbTaxMasService taxMasterService;

    /**
     * This function performs validation save {@link PaymentTransactionMas} When we send request to the respective merchants.
     *
     * @return
     * @throws IllegalAccessException
     * @throws IllegalArgumentException
     * @throws SecurityException
     * @throws NoSuchFieldException
     */

    @Override
    @Transactional
    public void proceesTransactionOnApplication(final HttpServletRequest httpServletRequest,
            final PaymentRequestDTO payURequestDTO) throws FrameworkException {
        final PaymentTransactionMas paymentTransactionMas = new PaymentTransactionMas();
        paymentTransactionMas.setLmodDate(new Date());
        paymentTransactionMas.setLgIpMac(Utility.getMacAddress());
        paymentTransactionMas.setOrgId(payURequestDTO.getOrgId());
        paymentTransactionMas.setUserId(payURequestDTO.getEmpId());
        paymentTransactionMas.setLangId(1);
        // paymentTransactionMas.setApmApplicationDate(new Date());
        paymentTransactionMas.setSmServiceId(payURequestDTO.getServiceId());
        paymentTransactionMas.setSendKey(MainetConstants.BankParam.KEY);
        paymentTransactionMas.setSendAmount(payURequestDTO.getDueAmt());
        paymentTransactionMas.setSendProductinfo(MainetConstants.FlagL);
        paymentTransactionMas.setSendFirstname(payURequestDTO.getApplicantName());
        paymentTransactionMas.setSendEmail(payURequestDTO.getEmail());
        paymentTransactionMas.setSendPhone(payURequestDTO.getMobNo());
        paymentTransactionMas.setSendSurl(payURequestDTO.getCancelUrl());
        paymentTransactionMas.setSendFurl(payURequestDTO.getFailUrl());
        paymentTransactionMas.setSendSalt(MainetConstants.BankParam.SALT);
        paymentTransactionMas.setSendHash(MainetConstants.BankParam.HASH);
        paymentTransactionMas.setPgType(MainetConstants.BankParam.PG);
        paymentTransactionMas.setReferenceId(payURequestDTO.getApplicationId());
        paymentTransactionMas.setSendUrl(MainetConstants.BankParam.SURL);
        paymentTransactionMas.setRecvStatus(MainetConstants.PAYU_STATUS.PENDING);
        paymentTransactionMas.setReferenceDate(new Date());
        paymentTransactionMas.setBillIds(payURequestDTO.getRegularBillIds());
        paymentTransactionMas.setMobileTransaction(payURequestDTO.getUdf9()); //To capture mobile transactions using UDF9 Field
        paymentDAO.savePaymentTransaction(paymentTransactionMas);
        payURequestDTO.setTxnid(paymentTransactionMas.getTranCmId());
    }

    @Override
    @Transactional
    public void proceesTransactionBeforePayment(final HttpServletRequest httpServletRequest,
            final PaymentRequestDTO payURequestDTO) throws FrameworkException {
        final PGBankDetail bankMaster = paymentDAO.getBankDetailByBankId(payURequestDTO.getBankId(),
                payURequestDTO.getOrgId());

        if (bankMaster != null) {
            payURequestDTO.setPgUrl(bankMaster.getPgUrl());
            payURequestDTO.setMerchantId(bankMaster.getMerchantId());
            payURequestDTO.setBankId(bankMaster.getPgId());
            payURequestDTO.setPgName(bankMaster.getPgName());
        } else {
            throw new FrameworkException("Some problem due to security reasons try again...");
        }
        LOG.info("====pgName=========="+payURequestDTO.getPgName()+"==========PgId====="+payURequestDTO.getBankId());
        final List<PGBankParameter> pgBankParamDets = paymentDAO
                .getMerchantMasterParamByBankId(payURequestDTO.getBankId(), payURequestDTO.getOrgId());

        if (((pgBankParamDets != null) && !pgBankParamDets.isEmpty())
                && !MainetConstants.PG_SHORTNAME.SBIEPAY.equals(bankMaster.getPgName()) && !MainetConstants.PG_BANKNAME.BANK_OF_MAHARASHTRA.equals(bankMaster.getPgName())) {
            for (final PGBankParameter pgBankParamDet : pgBankParamDets) {
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.KEY)) {
                    payURequestDTO.setKey(pgBankParamDet.getParValue());
                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.SALT)) {
                    payURequestDTO.setSalt(pgBankParamDet.getParValue());
                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.PG)) {
                    payURequestDTO.setPg(pgBankParamDet.getParValue());
                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.SCHEME_CODE)) {
                    if (pgBankParamDet.getParValue() != null) {
                        payURequestDTO.setSchemeCode(pgBankParamDet.getParValue());
                    }
                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.REQUESTTYPE)) {
                    if (pgBankParamDet.getParValue() != null) {
                        payURequestDTO.setRequestType(pgBankParamDet.getParValue());
                    }
                }

                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.PRODUCTION)) {
                    if (pgBankParamDet.getParValue() != null) {
                        payURequestDTO.setProduction(pgBankParamDet.getParValue());
                    }
                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.PG)) {
                    if (pgBankParamDet.getParValue() != null) {
                        payURequestDTO.setPg(pgBankParamDet.getParValue());
                        payURequestDTO.setPgName(pgBankParamDet.getParValue());
                    }
                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.SUCCESSURL)
                        && (pgBankParamDet.getParValue() != null)) {
                    payURequestDTO.setSuccessUrl(pgBankParamDet.getParValue());
                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.FAILURL)
                        && (pgBankParamDet.getParValue() != null)) {
                    payURequestDTO.setFailUrl(pgBankParamDet.getParValue());
                }
            }
        } else if ((pgBankParamDets != null && !pgBankParamDets.isEmpty())
                && MainetConstants.PG_SHORTNAME.SBIEPAY.equals(bankMaster.getPgName())) {
            processPaymentTransactionForSBIEPAY(pgBankParamDets, payURequestDTO);
        } else if ((pgBankParamDets != null && !pgBankParamDets.isEmpty())
                && MainetConstants.PG_BANKNAME.BANK_OF_MAHARASHTRA.equals(bankMaster.getPgName())) {
            processPaymentTransactionForBOM(pgBankParamDets, payURequestDTO);
        } else {
            payURequestDTO.setErrorCause("Some problem facing for fatching Bank Parameters");

            throw new FrameworkException("Some problem facing for fatching Bank Parameters");
        }
        final String url = httpServletRequest.getScheme() + "://" + httpServletRequest.getServerName()
                + MainetConstants.operator.QUOTES + httpServletRequest.getServerPort()
                + httpServletRequest.getContextPath() + MainetConstants.operator.FORWARD_SLACE;

        try {
            final String amount = EncryptionAndDecryption.decryptUsingGCMPadding(payURequestDTO.getFinalAmount());
            payURequestDTO.setDueAmt(BigDecimal.valueOf(Double.valueOf(amount)));

        } catch (final Exception e) {
            throw new FrameworkException("Some problem due to security reasons try again...");
        }
        if ((payURequestDTO.getPgName().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.PAYU))
                || (payURequestDTO.getPg()!=null && payURequestDTO.getPg().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.PAYU))) {
            if ((payURequestDTO.getPayMode() != null)
                    && payURequestDTO.getPayMode().equals(MainetConstants.PAYMODE.MOBILE)) {
                payURequestDTO.setSuccessUrl(url + ServiceEndpoints.RESPONSE_URL_PARAM.MOBILE_PAYU);
            } /*else {
                payURequestDTO.setSuccessUrl(url + MainetConstants.RESPONSE_URL_PARAM.SUCCESS_PAYU);
            }*/
            payURequestDTO.setUdf6(String.valueOf(payURequestDTO.getOrgId()));
            getRequestDTO(payURequestDTO);
        } else if ((payURequestDTO.getPgName().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.TECH_PROCESS))
                || (payURequestDTO.getPg()!=null && payURequestDTO.getPg().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.TECH_PROCESS))) {

            if ((payURequestDTO.getPayMode() != null)
                    && payURequestDTO.getPayMode().equals(MainetConstants.PAYMODE.MOBILE)) {
                payURequestDTO.setSuccessUrl(url + ServiceEndpoints.RESPONSE_URL_PARAM.MOBILE_TP);
            } /*
               * else { payURequestDTO.setSuccessUrl(url + ServiceEndpoints.RESPONSE_URL_PARAM.SUCCESS_TP); }
               */

            getRequestDTO(payURequestDTO);
            payURequestDTO.setHash(payURequestDTO.getPayRequestMsg());
        } else if ((payURequestDTO.getPgName().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.MAHA_ONLINE))
                || (payURequestDTO.getPg()!=null && payURequestDTO.getPg().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.MAHA_ONLINE))) {

            if ((payURequestDTO.getPayMode() != null)
                    && payURequestDTO.getPayMode().equals(MainetConstants.PAYMODE.MOBILE)) {
                payURequestDTO.setSuccessUrl(url + ServiceEndpoints.RESPONSE_URL_PARAM.MOBILE_MOL);
            } /*
               * else { payURequestDTO.setSuccessUrl(url + ServiceEndpoints.RESPONSE_URL_PARAM.SUCCESS_MH); }
               */
            getRequestDTO(payURequestDTO);
        } else if ((payURequestDTO.getPgName().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.HDFC))
                || (payURequestDTO.getPg()!=null && payURequestDTO.getPg().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.HDFC))) {
            payURequestDTO.setHash(MainetConstants.REQUIRED_PG_PARAM.NA);
            if ((payURequestDTO.getPayMode() != null)
                    && payURequestDTO.getPayMode().equals(MainetConstants.PAYMODE.MOBILE)) {
                payURequestDTO.setSuccessUrl(url + ServiceEndpoints.RESPONSE_URL_PARAM.MOBILE_HDFC);
            } else {
                payURequestDTO.setSuccessUrl(url + MainetConstants.RESPONSE_URL_PARAM.SUCCESS_HDFC);
            }

            getRequestDTO(payURequestDTO);
            payURequestDTO.setHash(payURequestDTO.getPayRequestMsg());
        } else if ((payURequestDTO.getPgName().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.CCA))
                || (payURequestDTO.getPg()!=null && payURequestDTO.getPg().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.CCA))) {
        	//Using for Bank of Baroda
        	payURequestDTO.setHash(MainetConstants.REQUIRED_PG_PARAM.NA);
        	payURequestDTO.setFailUrl(payURequestDTO.getFailUrl());
            /*
             * payURequestDTO.setSuccessUrl(url + MainetConstants.REQUIRED_PG_PARAM.SUCCESS_HDFC_CCA +
             * MainetConstants.operator.AMPERSAND + MainetConstants.Common_Constant.ORGID +
             * MainetConstants.REQUIRED_PG_PARAM.SEARCH_SPECIAL_CHAR_REPLACE + payURequestDTO.getOrgId());
             * payURequestDTO.setCancelUrl(url + MainetConstants.REQUIRED_PG_PARAM.CANCEL_HDFC_CCA +
             * MainetConstants.operator.AMPERSAND + MainetConstants.Common_Constant.ORGID +
             * MainetConstants.REQUIRED_PG_PARAM.SEARCH_SPECIAL_CHAR_REPLACE + payURequestDTO.getOrgId());
             * payURequestDTO.setFailUrl(url + MainetConstants.REQUIRED_PG_PARAM.FAIL_HDFC_CCA +
             * MainetConstants.operator.AMPERSAND + MainetConstants.Common_Constant.ORGID +
             * MainetConstants.REQUIRED_PG_PARAM.SEARCH_SPECIAL_CHAR_REPLACE + payURequestDTO.getOrgId());
             */
            //URLs taken from Database for Bank of Baorda - Below Code Commented
            
            /*payURequestDTO.setSuccessUrl(url + MainetConstants.REQUIRED_PG_PARAM.SUCCESS_HDFC_CCA
                    + MainetConstants.WINDOWS_SLASH + payURequestDTO.getOrgId());
            payURequestDTO.setCancelUrl(url + MainetConstants.REQUIRED_PG_PARAM.CANCEL_HDFC_CCA
                    + MainetConstants.WINDOWS_SLASH + payURequestDTO.getOrgId());
            payURequestDTO.setFailUrl(url + MainetConstants.REQUIRED_PG_PARAM.FAIL_HDFC_CCA
                    + MainetConstants.WINDOWS_SLASH + payURequestDTO.getOrgId());
            */
        	//LOG.info("Bank Of Baroda CCA payURequestDTO "+payURequestDTO.toString());
            getRequestDTO(payURequestDTO);
        }else if ((payURequestDTO.getPgName().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.CCAIB))
                || (payURequestDTO.getPg()!=null && payURequestDTO.getPg().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.CCAIB))) {
                //Using for Bank of Baroda
                payURequestDTO.setHash(MainetConstants.REQUIRED_PG_PARAM.NA);
                payURequestDTO.setFailUrl(payURequestDTO.getFailUrl());
                getRequestDTO(payURequestDTO);               
        }else if (payURequestDTO.getPgName().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.SBIEPAY)) {
            /*
             * SBI Code
             */
            payURequestDTO.setHash(MainetConstants.REQUIRED_PG_PARAM.NA);
            if (payURequestDTO.getSuccessUrl() == null || payURequestDTO.getSuccessUrl().isEmpty()) {
                payURequestDTO.setSuccessUrl(url + MainetConstants.REQUIRED_PG_PARAM.SBI_SUCCESS_URL);
            }
            if (payURequestDTO.getFailUrl() == null || payURequestDTO.getFailUrl().isEmpty()) {
                payURequestDTO.setFailUrl(url + MainetConstants.REQUIRED_PG_PARAM.SBI_FAIL_URL);
            }
            getRequestDTO(payURequestDTO);
        }else if (payURequestDTO.getPgName().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.BANK_OF_MAHARASHTRA)) {         
            payURequestDTO.setHash(MainetConstants.REQUIRED_PG_PARAM.NA);           
            getRequestDTO(payURequestDTO);
        }else if (payURequestDTO.getPgName().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.CREDIT_NOTE)) {   
            payURequestDTO.setHash(MainetConstants.REQUIRED_PG_PARAM.NA);   
            payURequestDTO.setKey(MainetConstants.REQUIRED_PG_PARAM.NA);
            payURequestDTO.setSuccessUrl(MainetConstants.REQUIRED_PG_PARAM.NA);
            payURequestDTO.setFailUrl(MainetConstants.REQUIRED_PG_PARAM.NA);
            payURequestDTO.setSalt(MainetConstants.REQUIRED_PG_PARAM.NA);
            payURequestDTO.setPgUrl(MainetConstants.REQUIRED_PG_PARAM.NA);
            
        }
        LOG.info("====Hashh=========="+payURequestDTO.getHash());
        saveOnlineTransactionMaster(payURequestDTO);

    }
    
    private void processPaymentTransactionForBOM(List<PGBankParameter> pgBankParamDets, PaymentRequestDTO payURequestDTO) {
        for (final PGBankParameter pgBankParamDet : pgBankParamDets) {
            if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.KEY)) {
                payURequestDTO.setKey(pgBankParamDet.getParValue());
            }
            if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.CURRENCY)) {
                payURequestDTO.setUdf8(pgBankParamDet.getParValue());
            }
            if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.SUCCESSURL)
                    && (pgBankParamDet.getParValue() != null)) {
                payURequestDTO.setSuccessUrl(pgBankParamDet.getParValue());
            }
            if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.FAILURL)
                    && (pgBankParamDet.getParValue() != null)) {
                payURequestDTO.setFailUrl(pgBankParamDet.getParValue());
            }

            if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.SCHEME_CODE)
                    && (pgBankParamDet.getParValue() != null)) {
                payURequestDTO.setSchemeCode(pgBankParamDet.getParValue());
                payURequestDTO.setSalt(pgBankParamDet.getParValue()); 
            }
            if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.SALT)
                    && (pgBankParamDet.getParValue() != null)) {
                payURequestDTO.setSalt(pgBankParamDet.getParValue()); 
            }
            if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.API_VERSION)
                    && (pgBankParamDet.getParValue() != null)) {
                payURequestDTO.setUdf10(pgBankParamDet.getParValue());
            }
            if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.PAYMENT_VERIFICATION_URL)
                    && (pgBankParamDet.getParValue() != null)) {
                payURequestDTO.setControlUrl(pgBankParamDet.getParValue());
            }
            if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.PG)) {
                if (pgBankParamDet.getParValue() != null) {
                    payURequestDTO.setPg(pgBankParamDet.getParValue());
                    payURequestDTO.setPgName(pgBankParamDet.getParValue());
                }
            }
            
        }
    }

    private void processPaymentTransactionForSBIEPAY(List<PGBankParameter> pgBankParamDets, PaymentRequestDTO payURequestDTO) {
        for (final PGBankParameter pgBankParamDet : pgBankParamDets) {
            if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.KEY)) {
                payURequestDTO.setKey(pgBankParamDet.getParValue());
            }
            if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.OPERATINGMODE)) {
                payURequestDTO.setRequestType(pgBankParamDet.getParValue());
            }
            if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.SUCCESSURL)
                    && (pgBankParamDet.getParValue() != null)) {
                payURequestDTO.setSuccessUrl(pgBankParamDet.getParValue());
            }
            if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.FAILURL)
                    && (pgBankParamDet.getParValue() != null)) {
                payURequestDTO.setFailUrl(pgBankParamDet.getParValue());
            }

            if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.SCHEME_CODE)
                    && (pgBankParamDet.getParValue() != null)) {
                payURequestDTO.setSchemeCode(pgBankParamDet.getParValue());
                payURequestDTO.setSalt(pgBankParamDet.getParValue()); 
            }

        }
        payURequestDTO.setPg(payURequestDTO.getPgName());
    }

    private void getRequestDTO(PaymentRequestDTO paymentRequestDTO) {
        try {
            final PaymentStrategy paymentStrategy = PaymentBeanFactory.getInstance(paymentRequestDTO.getPgName());
            paymentRequestDTO = paymentStrategy.generatePaymentRequest(paymentRequestDTO);
        } catch (final Exception e) {
            throw new FrameworkException("Exeception occur in getRequestDTO()...", e);
        }

    }

    public void saveOnlineTransactionMaster(final PaymentRequestDTO payURequestDTO) throws FrameworkException {
        final PaymentTransactionMas paymentTransactionMas = paymentDAO
                .getOnlineTransactionMasByTrackId(payURequestDTO.getTxnid());
        paymentTransactionMas.setSendFirstname(payURequestDTO.getApplicantName());
        paymentTransactionMas.setSendPhone(payURequestDTO.getMobNo());
        paymentTransactionMas.setSendEmail(payURequestDTO.getEmail());
        paymentTransactionMas.setLmodDate(new Date());
        paymentTransactionMas.setLgIpMac(Utility.getMacAddress());
        paymentTransactionMas.setSendUrl(payURequestDTO.getPgUrl());
        paymentTransactionMas.setSendKey(payURequestDTO.getKey());
        paymentTransactionMas.setSendSalt(payURequestDTO.getSalt());
        paymentTransactionMas.setSendHash(payURequestDTO.getHash());
        paymentTransactionMas.setSendSurl(payURequestDTO.getSuccessUrl());
        paymentTransactionMas.setSendFurl(payURequestDTO.getFailUrl());
        paymentTransactionMas.setPgType(String.valueOf(payURequestDTO.getBankId()));
        paymentTransactionMas.setPgSource(payURequestDTO.getPg());
        paymentTransactionMas.setRecvStatus(MainetConstants.PAYU_STATUS.PENDING);
        paymentTransactionMas.setUserId(payURequestDTO.getEmpId()); //Added to print Bank's Employee Id 
        paymentDAO.updateOnlineTransactionMas(paymentTransactionMas);
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void proceesTransactionAfterPayment(final Map<String, String> responseMap, final Organisation organisation,
            final Employee employee) throws FrameworkException {

        final Long transId = Long.parseLong(responseMap.get(MainetConstants.BankParam.TXN_ID));

        final PaymentTransactionMas paymentTransactionMas = paymentDAO.getOnlineTransactionMasByTrackId(transId);

        if (paymentTransactionMas == null) {
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.EXCEPTION,
                    "Could not find current transaction ! Please try again!");

            throw new FrameworkException("Could not find current transaction ! Please try again!");
        }

        paymentTransactionMas.setRecvStatus(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.STATUS));
        paymentTransactionMas.setRecvErrm(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ERR_STR));
        paymentTransactionMas.setRecvMode(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.MODE));
        paymentTransactionMas
                .setRecvNetAmountDebit(Double.parseDouble(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.NET_AMT)));
        paymentTransactionMas.setRecvHash(responseMap.get(MainetConstants.BankParam.HASH));
        paymentTransactionMas.setUpdatedDate(new Date());
        paymentTransactionMas.setRecvBankRefNum(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.BNK_REF_NO));
        paymentTransactionMas.setRecvMihpayid(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.TRANS_ID));
        paymentTransactionMas.setPgSource(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.PAY_SRC));
        paymentDAO.updateOnlineTransactionMas(paymentTransactionMas);

    }

    @Transactional
    public String getServiceShortName(final Long smServiceId, final long orgid) {

        return paymentDAO.getServiceShortName(smServiceId, orgid);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<Long, String> getAllPgBank(long orgId) throws FrameworkException {

        LOG.info("starts the getBankDetailListService method ");
        return ApplicationContextProvider.getApplicationContext().getBean(CommonService.class).getAllPgBank(orgId);
    }

    @Override
    @Transactional
    public void cancelTransactionBeforePayment(HttpServletRequest httpServletRequest, PaymentRequestDTO payURequestDTO)
            throws FrameworkException {
        final PaymentTransactionMas paymentTransactionMas = paymentDAO
                .getOnlineTransactionMasByTrackId(payURequestDTO.getTxnid());
        paymentTransactionMas.setRecvStatus(MainetConstants.PAYU_STATUS.CANCEL);
        paymentDAO.updateOnlineTransactionMas(paymentTransactionMas);
    }

    @Override
    @Transactional
    public Map<String, String> genrateResponse(Map<String, String> responseMap, String gatewayFlag,
            String sessionAmount, Long orgId, Integer langId) {
    	 final PGBankDetail bankDetail;
    	if(gatewayFlag.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.PAYU)) {
    		bankDetail= paymentDAO.getBankDetailByBankName(MainetConstants.PG_BANKNAME.INDUSIND_BANK, orgId);
    	}else if(gatewayFlag.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.CCA)) { //Bank of Baroda Changes
    		bankDetail= paymentDAO.getBankDetailByBankName(MainetConstants.PG_BANKNAME.BANK_OF_BARODA, orgId);
    	}else if(gatewayFlag.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.CCAIB)) { //Indian Bank Changes
            bankDetail= paymentDAO.getBankDetailByBankName(MainetConstants.PG_BANKNAME.INDIAN_BANK, orgId);
        }else if(gatewayFlag.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.BANK_OF_MAHARASHTRA)) { //Bank Of Maharashtra Changes
            bankDetail= paymentDAO.getBankDetailByBankName(MainetConstants.PG_BANKNAME.BANK_OF_MAHARASHTRA, orgId);
        }else if(gatewayFlag.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.CREDIT_NOTE)) {
            bankDetail= paymentDAO.getBankDetailByBankName(MainetConstants.PG_BANKNAME.CREDIT_NOTE, orgId);
        }
        else {
                bankDetail= paymentDAO.getBankDetailByBankName(gatewayFlag, orgId);
        }
     
        Long pgId = bankDetail.getPgId();
        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.LANG, String.valueOf(langId));
        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.PG_ID, pgId.toString());
        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.BANK_MODE, gatewayFlag);
        setPgbankDeatilInMap(pgId, responseMap, orgId);

        if (responseMap.containsKey(MainetConstants.REQUIRED_PG_PARAM.MSG)
                && gatewayFlag.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.TECH_PROCESS)) {

            getPaymentResponseDTO(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.MSG), responseMap, gatewayFlag);
        }

        if (responseMap.containsKey(MainetConstants.REQUIRED_PG_PARAM.MSG)
                && gatewayFlag.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.MAHA_ONLINE)) {

            getPaymentResponseDTO(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.MSG), responseMap, gatewayFlag);

        }

        else if (responseMap.containsKey(MainetConstants.REQUIRED_PG_PARAM.MSG)
                && gatewayFlag.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.HDFC)) {
            getPaymentResponseDTO(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.MSG), responseMap, gatewayFlag);

        }else if (responseMap.containsKey(MainetConstants.REQUIRED_PG_PARAM.SBI_RES_MSG)
                && gatewayFlag.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.SBIEPAY)) {
            getPaymentResponseDTO(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.SBI_RES_MSG), responseMap, gatewayFlag);

        }

        else if (gatewayFlag.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.PAYU)) {

            final String responseAmount = responseMap.get(MainetConstants.REQUIRED_PG_PARAM.AMT);
            final String[] amount = responseAmount.split("\\.");
            final String mnt = amount[0];
            final String[] checkamount = sessionAmount.split("\\.");
            final String sesAmount = checkamount[0];
            if ((responseAmount != null) && !responseAmount.isEmpty() && mnt.equals(sesAmount)) {
                getPaymentResponseDTO(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.MSG), responseMap, gatewayFlag);
            } else {
                throw new FrameworkException("Some Problem Due To Security Reason...Amount Are Not Match");
            }

        } else if (gatewayFlag.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.CCA)||gatewayFlag.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.CCAIB)) {
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.SESSION_AMT, sessionAmount);
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.WORKING_KEY,
                    responseMap.get(MainetConstants.REQUIRED_PG_PARAM.KEY));
            getPaymentResponseDTO(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ENCRYPTED_RESPONSE), responseMap,
                    gatewayFlag);
        } else if (gatewayFlag.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.BANK_OF_MAHARASHTRA)) {
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.SESSION_AMT, sessionAmount);
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.WORKING_KEY, responseMap.get(MainetConstants.REQUIRED_PG_PARAM.KEY));
            getPaymentResponseDTO(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.BOM_RES_MSG), responseMap,gatewayFlag);
        }else if (gatewayFlag.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.CREDIT_NOTE)) {
            String txnId=String.valueOf(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.TRACK_ID));
            final PaymentTransactionMas paymentTran = paymentDAO.getOnlineTransactionMasByTrackId(Long.valueOf(txnId));          
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.SESSION_AMT, paymentTran.getSendAmount().toString());
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.LANG, String.valueOf(langId));
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ORDER_ID,txnId);
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.REFERENCE_ID,responseMap.get(MainetConstants.REQUIRED_PG_PARAM.UDF7));
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.WORKING_KEY, responseMap.get(MainetConstants.REQUIRED_PG_PARAM.KEY));
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.LG_IP_MAC,paymentTran.getLgIpMac());
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.AMT,String.valueOf(paymentTran.getSendAmount()));
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.PAY_SRC, gatewayFlag);
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS,MainetConstants.PAYU_STATUS.SUCCESS);            
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.MODE,gatewayFlag);
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ORGID,orgId.toString());
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.NET_AMT,String.valueOf(paymentTran.getSendAmount()));
            final DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
            final Date date = new Date();
            final String currentDate = dateFormat.format(date);
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.PAYDATE, currentDate);
        }
        return responseMap;
    }

    @Transactional(readOnly = true)
    private void setPgbankDeatilInMap(final Long bankId, final Map<String, String> responseMap, final Long orgId) {

        final List<PGBankParameter> pgBankParamDets = paymentDAO.getMerchantMasterParamByBankId(bankId, orgId);
        if ((pgBankParamDets != null) && !pgBankParamDets.isEmpty()) {
            for (final PGBankParameter pgBankParamDet : pgBankParamDets) {
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.KEY)) {
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.KEY, pgBankParamDet.getParValue());

                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.SALT)) {
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.IV, pgBankParamDet.getParValue());
                    responseMap.put(MainetConstants.BankParam.SALT, pgBankParamDet.getParValue());
                }

                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.SCHEME_CODE)) {
                    if (pgBankParamDet.getParValue() != null) {
                        responseMap.put(MainetConstants.BankParam.SCHEME_CODE, pgBankParamDet.getParValue());
                    }
                }

                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.PRODUCTION)) {
                    if (pgBankParamDet.getParValue() != null) {
                        responseMap.put(MainetConstants.BankParam.PRODUCTION, pgBankParamDet.getParValue());
                    }
                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.REQUESTTYPE)) {
                    if (pgBankParamDet.getParValue() != null) {
                        responseMap.put(MainetConstants.BankParam.REQUESTTYPE, pgBankParamDet.getParValue());
                    }
                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.PG)) {
                    if (pgBankParamDet.getParValue() != null) {
                        responseMap.put(MainetConstants.BankParam.PG, pgBankParamDet.getParValue());
                    }
                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.API_VERSION)
                        && (pgBankParamDet.getParValue() != null)) {
                    responseMap.put(MainetConstants.BankParam.API_VERSION, pgBankParamDet.getParValue());
                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.VERIFICATION_URL)
                        && (pgBankParamDet.getParValue() != null)) {
                    responseMap.put(MainetConstants.BankParam.VERIFICATION_URL, pgBankParamDet.getParValue());
                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.PAYMENT_VERIFICATION_URL)
                        && (pgBankParamDet.getParValue() != null)) {
                    responseMap.put(MainetConstants.BankParam.PAYMENT_VERIFICATION_URL, pgBankParamDet.getParValue());
                }
                
            }
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.PG_ID, bankId.toString());
        } else {
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ERR_STR,
                    "Some problem facing for fatching Bank Parameters");
            throw new FrameworkException("Some problem facing for fatching Bank Parameters");
        }
    }

    private void getPaymentResponseDTO(final String responseString, Map<String, String> responseMap,
            final String pgName) {
        try {

            final PaymentStrategy paymentStrategy = PaymentBeanFactory.getInstance(pgName);
            responseMap = paymentStrategy.generatePaymentResponse(responseString, responseMap);
        } catch (final Exception e) {
            throw new FrameworkException("Exeception occur in getPaymentResponseDTO...", e);
        }

    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public PaymentTransactionMas proceesTransactionAfterPayment(final Map<String, String> responseMap)
            throws FrameworkException {

        final Long transId = Long.parseLong(String.valueOf(responseMap.get(MainetConstants.BankParam.TXN_ID)));

        PaymentTransactionMas paymentTransactionMas = paymentDAO.getOnlineTransactionMasByTrackId(transId);

        if (paymentTransactionMas == null) {
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.EXCEPTION,
                    "Could not find current transaction ! Please try again!");

            throw new FrameworkException("Could not find current transaction ! Please try again!");
        }

        paymentTransactionMas.setRecvStatus(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.STATUS));
        paymentTransactionMas.setRecvErrm(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ERR_STR));
        paymentTransactionMas.setRecvMode(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.MODE));
        paymentTransactionMas.setRecvNetAmountDebit(Double.parseDouble(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.NET_AMT)));
        paymentTransactionMas.setRecvHash(responseMap.get(MainetConstants.BankParam.HASH));
        paymentTransactionMas.setUpdatedDate(new Date());
        paymentTransactionMas.setRecvBankRefNum(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.BNK_REF_NO));
        if(responseMap.get(MainetConstants.BankParam.HASH2)!=null){
            paymentTransactionMas.setSendHash(responseMap.get(MainetConstants.BankParam.HASH2));
        }
        if(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.TRANS_ID)!=null)
        paymentTransactionMas.setRecvMihpayid(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.TRANS_ID));
        paymentTransactionMas.setPgSource(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.PAY_SRC));
        if(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.E_DOC_NO)!=null) {
            paymentTransactionMas.setAckwldgmntId(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.E_DOC_NO));
        }        
        paymentTransactionMas = paymentDAO.updateOnlineTransactionMas(paymentTransactionMas);
        return paymentTransactionMas;

    }

    @Override
    @Transactional
    public void castPosResponseAfterPayment(String url, Long txnId, String sendUrl, Long orgId) {
        // TODO Auto-generated method stub

        Object[] castResponse = url.split(MainetConstants.operator.COMMA);
        PaymentTransactionMas paymentTran = paymentDAO.getTransactionBGyTxnId(txnId);
        paymentTran.setTranCmId(txnId);
        /*
         * if (txnId != null) { paymentTran.setTranCmId(22l); }
         */
        paymentTran.setSendUrl(sendUrl);
        paymentTran.setOrgId(orgId);
        paymentTran.setRecvHash(url);
        if (castResponse != null) {
            if (castResponse[7] != null) {
                paymentTran.setSendAmount(BigDecimal.valueOf(Long.valueOf(castResponse[7].toString())));
            }
            if (castResponse[10] != null) {
                paymentTran.setSendFirstname(castResponse[10].toString());
            }
            paymentTran.setSendHash(sendUrl);
            if (castResponse[11] != null) {
                paymentTran.setPgSource(castResponse[11].toString());
            }
            if (castResponse[4] != null) {
                paymentTran.setRecvStatus(castResponse[4].toString());
            }
            if (castResponse[14] != null) {
                paymentTran.setRecvBankRefNum(castResponse[14].toString());
            }
            if (castResponse[6] != null) {
                paymentTran.setRecvMihpayid(castResponse[6].toString());
            }

            /*
             * if (castResponse[12] != null) { paymentTran.setReferenceDate((Date) castResponse[12]); }
             */
            /*
             * if (castResponse[16] != null) { paymentTran.setMenuprm1(castResponse[16].toString()); }
             */
            /*
             * if (castResponse[17] != null) { paymentTran.setMenuprm2(castResponse[17].toString()); }
             */
        }
        paymentDAO.savePaymentTransaction(paymentTran);
    }
	
    @Override
	@Transactional(readOnly=true)
	public List<PaymentTransactionMas> getPaymentMasterListById(Long tranCmId) { //Added for Bank Of Baroda CCA Integration
		return paymentDAO.getPaymentMasterListById(tranCmId);
	}
    
    @Override
	@Transactional(readOnly=true)
	public PaymentTransactionMas getPaymentMasterByTxnId(Long tranCmId) { //Added for Bank Of Baroda CCA Integration
		return paymentDAO.getTransactionBGyTxnId(tranCmId);
	}
    
    @Override
	@Transactional
	public CommonChallanDTO prepareOfflineRequest(final Map<String, String> responseMap) { //Added for Bank Of Baroda CCA Payment Failure
    	
    	PaymentTransactionMas paymentTransMas = paymentDAO.getOnlineTransactionMasByTrackId(Long.valueOf(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ORDER_ID)));
    	
    	CommonChallanDTO offlineDto = new CommonChallanDTO();    	
    	offlineDto.setOrgId(Long.valueOf(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ORGID)));
    	offlineDto.setLangId(Integer.valueOf(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.LANG)));
    	offlineDto.setReferenceNo(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.REFERENCE_ID)); //Csid Meter Connection
    	offlineDto.setUniquePrimaryId(paymentTransMas.getReferenceId());
    	offlineDto.setAmountToPay(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.AMT));
    	offlineDto.setLgIpMac(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.LG_IP_MAC));
    	offlineDto.setOnlineOfflineCheck(MainetConstants.FlagY);
    	/*offlineDto.setApplNo(Long.valueOf(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.UDF1)));*/
    	offlineDto.setApplNo(0L);
    	offlineDto.setTxnId(Long.valueOf(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ORDER_ID)));    	
  //  	offlineDto.setUserId(paymentTransMas.getUserId());
    	offlineDto.setOnlBbps(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.BANK_MODE));
    	 
    	  final Map<Long, String> bankMap= getAllPgBank(offlineDto.getOrgId());
          String bankName = "";
          for (Long bankId : bankMap.keySet()) {               	
          	if (bankId == Long.parseLong(paymentTransMas.getPgType())) {                		
          		bankName = bankMap.get(bankId);
          		bankName = bankName.replaceAll(" ", ""); // Bank LoginName is same as Bank Name without space           		
          	}
          }
          Organisation org = new Organisation();
          org.setOrgid(offlineDto.getOrgId());
          Employee emp = employeeService.getEmployeeByLoginName(bankName, org, MainetConstants.IsDeleted.ZERO);
          if (emp != null && emp.getEmpId() != null) { 
        	  offlineDto.setUserId(emp.getEmpId());
 		 	
          }
    	
    	String serviceShrtCode =null;
        if (paymentTransMas.getSmServiceId() != null) {
            ServiceMaster servicemst = serviceMasterService.getServiceMaster(paymentTransMas.getSmServiceId(), offlineDto.getOrgId());
            if (servicemst != null) {
                serviceShrtCode = servicemst.getSmShortdesc();
                offlineDto.setServiceName(serviceShrtCode);
                offlineDto.setDeptId(servicemst.getTbDepartment().getDpDeptid());
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.SERVICE_SHRT_CODE, serviceShrtCode);
                if(!MainetConstants.PAYMENT_POSTING_API.WATER_BILL_SERVICE_NAME.equals(serviceShrtCode)) {
                    offlineDto.setServiceId(servicemst.getSmServiceId());
                }
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.SERVICE_INFO, servicemst.getSmServiceName());
            }
        }
        Map<Long, Double> details = new HashMap<>(0);
        Map<Long, Long> billDetails = new HashMap<>(0);
        Map<Long, Long> supplimentryBillIdMap = new HashMap<>();

        if ((details != null) && !details.isEmpty()) {
            offlineDto.setFeeIds(details);
        }
        offlineDto.setBillDetIds(billDetails);
        offlineDto.setSupplimentryBillIdMap(supplimentryBillIdMap);
       
        List<ReceivableDemandEntryDTO> receivblDtoList = new ArrayList<>();
        boolean isNewWaterApplication = (MainetConstants.NewWaterServiceConstants.WSC.equals(serviceShrtCode) || MainetConstants.NewWaterServiceConstants.WNC.equals(serviceShrtCode));        
               
        if (offlineDto.getServiceId()!=null) {
            receivblDtoList = prepareOfflineDataSupplementaryBill(responseMap, offlineDto, receivblDtoList, offlineDto.getOrgId(),paymentTransMas);
        }
        if (receivblDtoList.isEmpty() && isNewWaterApplication) {
            setofflineDataForNewWaterApplicationOlPayment(offlineDto,paymentTransMas);
        } 
        if( receivblDtoList.isEmpty() && !isNewWaterApplication){
            offlineDto = iChallanService.getBillDetails(offlineDto, MainetConstants.DeptCode.WATER);
            //offlineDto.setApplicationType(MainetConstants.DeptCode.WATER);
        }    	
    	if (MainetConstants.PAYU_STATUS.SUCCESS.equalsIgnoreCase(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.STATUS))) {
    	        if(offlineDto.getMultiModeList()!=null && offlineDto.getMultiModeList().isEmpty()) {
    		Organisation orgn = orgDAO.getOrganisationByShortName("MCGM");
    		final Long payModeIn = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.DEPARTMENT.ONLINE_SERVICES_CODE, 
            		MainetConstants.PAY_PREFIX.PREFIX_VALUE, orgn).getLookUpId();
    		offlineDto.setPayModeIn(payModeIn);
    		offlineDto.setPaymentStatus(MainetConstants.PAYU_STATUS.SUCCESS);
                CommonChallanPayModeDTO modeDto = new CommonChallanPayModeDTO();
                modeDto.setPayModeIn(payModeIn);
                modeDto.setAmount(Double.valueOf(offlineDto.getAmountToPay()));
                offlineDto.getMultiModeList().clear();
                offlineDto.getMultiModeList().add(modeDto);
    	        }
    	}    	       
        return offlineDto;
	}    
    
    private List<ReceivableDemandEntryDTO> prepareOfflineDataSupplementaryBill(final Map<String, String> responseMap,
            final CommonChallanDTO offline, List<ReceivableDemandEntryDTO> receivblDtoList, Long orgId ,PaymentTransactionMas paymentTransMas) {
    if (MainetConstants.NewWaterServiceConstants.WSC.equals(offline.getServiceName())
                    || MainetConstants.NewWaterServiceConstants.WNC.equals(offline.getServiceName())
                    || MainetConstants.WaterServiceShortCode.SUPPLEMENTARY_BILL.equals(offline.getServiceName())
                    || MainetConstants.WaterServiceShortCode.OBJECTION_ON_BILL.equals(offline.getServiceName())
                    || MainetConstants.NewWaterServiceConstants.AUTODCR.equals(offline.getServiceName())
                    || MainetConstants.NoDuesCertificate.NO_DUE_CERTIFICATE_SERVICE.equals(offline.getServiceName())) {
            receivblDtoList = receivableDemandEntryService.getSuppBillsByRefId(offline.getUniquePrimaryId(),orgId);
            if (!receivblDtoList.isEmpty() && !StringUtils.isEmpty(paymentTransMas.getBillIds())) {
                
                    ReceivableDemandEntryDTO recvblDto = receivblDtoList.get(0);
                    String[] billIds = paymentTransMas.getBillIds().split(MainetConstants.operator.COMMA);
                    List<String> suppBillIds = Arrays.asList(billIds);

                    receivblDtoList = receivblDtoList.stream().filter(e -> suppBillIds.contains(e.getBillId().toString()))
                                    .collect(Collectors.toList());

                    setofflineDataForSupplementaryBill(offline,recvblDto);

                    List<ReceivableDemandEntryDTO> rcvblDemandList = new ArrayList<>();
                    List<ReceivableDemandEntryDetailsDTO> rcvblDemandDetList = null;

                    for (ReceivableDemandEntryDTO receivableDemandEntryDto : receivblDtoList) {
                            rcvblDemandDetList = new ArrayList<>();
                            for (final ReceivableDemandEntryDetailsDTO det : receivableDemandEntryDto.getRcvblDemandList()) {
                                    double taxAmount = det.getBillDetailsAmount().doubleValue();
                                    rcvblDemandDetList.add(det);
                                    if (det.getIsDeleted().equals(MainetConstants.FlagN)) {
                                            if (offline.getFeeIds().containsKey(det.getTaxId().longValue())) { // Summed same taxId Amount
                                                    taxAmount = taxAmount + offline.getFeeIds().get(det.getTaxId().longValue());
                                            }
                                            offline.getFeeIds().put(det.getTaxId().longValue(), taxAmount);
                                            offline.getBillDetIds().put(det.getTaxId().longValue(), det.getBillDetId().longValue());
                                            offline.getSupplimentryBillIdMap().put(det.getTaxId().longValue(),
                                                            receivableDemandEntryDto.getBillId());
                                    }
                            }
                            receivableDemandEntryDto.setRcvblDemandList(rcvblDemandDetList);
                            rcvblDemandList.add(receivableDemandEntryDto);
                    }
                    offline.setSupplementryBillList(rcvblDemandList);
                    if (offline.getApplNo() != 0) {
                    	offline.setApplicationType(MainetConstants.ReceivableDemandEntry.IDN);
                    	
                    } else {
                    	offline.setApplicationType(MainetConstants.ReceivableDemandEntry.CCN);
                    }
            }
    }
    return receivblDtoList;
}
    
    private void setofflineDataForSupplementaryBill(final CommonChallanDTO offline, final ReceivableDemandEntryDTO receivableDemandEntryDto) {
    
    offline.setAmountToShow(Double.valueOf(offline.getAmountToPay()));
    offline.setEmailId(receivableDemandEntryDto.getCustomerDetails().getEmail());
    offline.setApplicantName(receivableDemandEntryDto.getCustomerDetails().getfName());
    offline.setTotalDemandAmnt(offline.getAmountToShow());
    offline.setBillType(MainetConstants.Water.BillType.SUPPLEMENTARY_BILL);
    offline.setApplicantAddress(receivableDemandEntryDto.getCustomerDetails().getHouseComplexName());
    if (StringUtils.isNoneEmpty(receivableDemandEntryDto.getCustomerDetails().getMobileNo())) {
            offline.setMobileNumber(receivableDemandEntryDto.getCustomerDetails().getMobileNo());
    }
    offline.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED);
    if (receivableDemandEntryDto.getApplicationId() != null) {
            offline.setApplNo(receivableDemandEntryDto.getApplicationId());
            offline.setUniquePrimaryId(receivableDemandEntryDto.getApplicationId().toString());
    } else {
            offline.setApplNo(0L);
    }
    // Start #12143 -- Supplementary Receipt Number Format
    final Object[] finData = iFinancialYearService.getFinacialYearByDate(new Date());
    if ((finData != null) && (finData.length > 0)) {   
    final SimpleDateFormat sdf1 = new SimpleDateFormat(MainetConstants.YEAR_FORMAT1);
    final String startYear = sdf1.format((Date)finData[1]);
    final String endYaer = sdf1.format((Date)finData[2]);
    offline.setRecptPrefix(startYear + endYaer + MainetConstants.HE + MainetConstants.FlagR);
    }
    // End #12143 -- Supplementary Receipt Number Format

}
    
    private void setofflineDataForNewWaterApplicationOlPayment(final CommonChallanDTO offline,PaymentTransactionMas paymentTransMas) {
    offline.setApplNo(Long.valueOf(paymentTransMas.getReferenceId()));
    offline.setOnlineOfflineCheck(MainetConstants.PAYMENT.ONLINE);
    offline.setUniquePrimaryId(paymentTransMas.getReferenceId());    
    offline.setLoiNo(null);
    Long taskId = receivableDemandEntryService.getTaskIdByApplicationId(offline.getApplNo(), "ChallanVerification.html");
    if(taskId!=null) {
        offline.setApplicationType(MainetConstants.ReceivableDemandEntry.CHALLAN);
        offline.setChallanNo(iChallanService.getchallanByAppId(Long.valueOf(offline.getApplNo()), offline.getOrgId(), Double.valueOf(offline.getAmountToPay())).getChallanNo());        
    }else {
        offline.setApplicationType("ONLINE_SCRUTINY_PAYMENT");
    }    
    offline.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED);
    offline.setAmountToShow(Double.valueOf(offline.getAmountToPay()));
    String taxCode = "";
    if (MainetConstants.NewWaterServiceConstants.WSC.equals(offline.getServiceName())) {
            taxCode = MainetConstants.NewWaterServiceConstants.SCRUTINY_FEES_FOR_SLUM;
    } else {
            taxCode = MainetConstants.NewWaterServiceConstants.SCRUTINY_FEES_FOR_NONSLUM;
    }
    TbTaxMas taxMas = taxMasterService.findTaxDetails(offline.getOrgId(), taxCode);
    offline.getFeeIds().put(taxMas.getTaxId(),offline.getAmountToShow());
    //offline.setApplicationType(MainetConstants.ReceivableDemandEntry.CHALLAN);
    
    List<CFCAttachment> documentList= iChecklistVerificationService.findAttachmentsForAppId(offline.getApplNo(), null,offline.getOrgId());//defect: checklist verification task skipped
    if(documentList!=null && !documentList.isEmpty()) {
        offline.setDocumentUploaded(true);
    }else {
        offline.setDocumentUploaded(false);
    }
}
    
    @Override
    @Transactional
	public CommonChallanDTO insertIntoReceiptMaster(final CommonChallanDTO requestDTO) { //Added for Bank Of Baroda CCA Payment Failure
        updateData(requestDTO);    	
        //sendSMSAndEmail(requestDTO, requestDTO.getServiceName());        
        return requestDTO;
	}
    
    
    @Transactional
    public CommonChallanDTO updateData(final CommonChallanDTO requestDTO) {
        final Object[] finData = iFinancialYearService.getFinacialYearByDate(new Date());
        if ((finData != null) && (finData.length > 0)) {
            requestDTO.setFaYearId(finData[0].toString());
        }
        //for online payment location id is head office 
        Long locId = iLocationMasService.getLocIdByLocName(MainetConstants.Location.HEAD_OFFICE);
        requestDTO.setLoggedLocId(locId);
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
        // Update Supplementary Bill
        updateSupplementaryBill(requestDTO, requestDTO.getServiceName());
        return requestDTO;
    }
    
    private void updateSupplementaryBill(CommonChallanDTO offline, String serviceName) {
        if (serviceName != null) {
            if (!offline.getSupplementryBillList().isEmpty() && !offline.getRecptId().isEmpty()) {
                receivableDemandEntryService.updateReceivableDemandEntryAfterOlPayment(offline);
            }
        }
    }
    
    @Override
    public CommonChallanDTO sendSMSAndEmail(CommonChallanDTO offline, String serviceName) {
        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
        File file=null;
        dto.setAppName(offline.getApplicantName());
        dto.setMobnumber(offline.getMobileNumber());
        dto.setEmail(offline.getEmailId());
        dto.setConnectionNo(offline.getConnectionNo());
        if (offline.getApplNo() != null) {
            dto.setAppNo(offline.getApplNo().toString());
        }
        if(offline.getManualReeiptDate()!=null)
            dto.setCurrentDate(Utility.dateToString(offline.getManualReeiptDate()));
        else
            dto.setCurrentDate(Utility.dateToString(new Date()));

        dto.setChallanAmt(offline.getAmountToPay());
       /* if(offline.getRebateAmt()!=null) { 
            dto.setAmount((Double.valueOf(offline.getAmountToPay())-offline.getRebateAmt()));   // actual payAmount
        }else {    */        
            dto.setAmount(Double.valueOf(offline.getAmountToPay()));
       /* }*/
        dto.setServName(serviceName);
        dto.setUserId(offline.getUserId());
        String paymentUrl = MainetConstants.SMS_EMAIL_URL.CHALLAN_AT_ULB_COUNTER;
        if (offline.getLoiNo() != null && !offline.getLoiNo().isEmpty()) {
            dto.setLoiNo(offline.getLoiNo());
            paymentUrl = MainetConstants.SMS_EMAIL_URL.LOI_PAYMENT;
        }
        String completeFilePath =MainetConstants.BLANK;
        if (serviceName != null) {
            if (!offline.getSupplementryBillList().isEmpty() && !offline.getRecptId().isEmpty()) {
                if (offline.getApplNo() != 0) {
                    completeFilePath = receivableDemandEntryService
                            .printSupplementryBill(offline.getRecptId().get(0), MainetConstants.ReceivableDemandEntry.IDN,null,null,null);
                    file = new File(Filepaths.getfilepath() +completeFilePath);
                } else {
                    completeFilePath =receivableDemandEntryService
                            .printSupplementryBill(offline.getRecptId().get(0), MainetConstants.ReceivableDemandEntry.CCN,null,null,null);
                    file = new File(Filepaths.getfilepath() +completeFilePath);
                }
            } else if ((serviceName.equals(MainetConstants.NewWaterServiceConstants.WSC)
                    || serviceName.equals(MainetConstants.NewWaterServiceConstants.WNC)) && !offline.getRecptId().isEmpty()) {
            	LOG.info("==========Calling printSupplementryBill() Method==========");
            	completeFilePath = receivableDemandEntryService
                        .printSupplementryBill(offline.getRecptId().get(0), MainetConstants.ReceivableDemandEntry.CHALLAN,null,null,null);
                file = new File(Filepaths.getfilepath() +completeFilePath);
            } else {
            	LOG.info("==========Calling generateReceiptAfterPayment() Method==========");
            	completeFilePath= tbLoiMasService.generateReceiptAfterPayment(offline.getManualReceiptNo(), offline.getServiceId(),null,null);
                file = new File(Filepaths.getfilepath() +completeFilePath);
            }
        }//Enhancement #142514 as discussed with siddhesh and virendra sir
        else { //Enhancement #126529
            LOG.info("==========Calling generateAquaCnnReceipt() Method==========");
            completeFilePath= getGeneratedReceiptPath(offline);
            file = new File(Filepaths.getfilepath() +completeFilePath);
        }
        dto.setContextPath(completeFilePath);
        if(file!=null) {
        dto.getFilesForAttach().add(file);
        }
        Organisation org = new Organisation();
        org.setOrgid(offline.getOrgId());
        int langId = Utility.getDefaultLanguageId(org);
        ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.CFC_CENTER, paymentUrl,
                PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL, dto, org, langId);
        if (StringUtils.isNotEmpty(dto.getMobnumber()) && Pattern.matches(MainetConstants.VALID_MOBILE_REGEX, dto.getMobnumber())) {
            ismsAndEmailService.sendWhatsAppSMS(dto);
            }
        return offline;
    }
    
    private String getGeneratedReceiptPath(CommonChallanDTO offline) {
        Class<?> clazz = null;
        String serviceClassName = null;
        String deptCode = null;
        Object dynamicServiceInstance = null;

        try {
            deptCode = departmentService.getDeptCode(offline.getDeptId());
            serviceClassName = messageSource.getMessage(ApplicationSession.getInstance()
                    .getMessage(MainetConstants.ReceivableDemandEntry.DUPLICATE_RECEIPT_GENERATED_PATH)
                    + deptCode, new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH);

            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                clazz = ClassUtils.forName(serviceClassName, ApplicationContextProvider.getApplicationContext().getClassLoader());
                dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getAutowireCapableBeanFactory()
                        .autowire(clazz, 1, false);
                final Method method = ReflectionUtils.findMethod(clazz,
                        MainetConstants.ReceivableDemandEntry.DUPLICATE_RECEIPT_GENERATION,
                        new Class[] { String.class ,String.class});
                String receiptIds=MainetConstants.BLANK;
                if(!offline.getRecptIdAndNum().isEmpty()) {
                    receiptIds = StringUtils.join(offline.getRecptIdAndNum().keySet(), MainetConstants.operator.COMMA);
                }
                if(MainetConstants.BLANK.equals(receiptIds)) {
                    receiptIds = StringUtils.join(offline.getRecptId(), MainetConstants.operator.COMMA);
                }
                return (String)ReflectionUtils.invokeMethod(method, dynamicServiceInstance, new Object[] { receiptIds ,null });
            }

        } catch (Exception e) {
            LOG.error("Exception generating Aqua Receipt :", e);
        }
        return null;
    }

    //ENH 102063 BBPS implementation for Aqua
    @Override
	@Transactional
    public Map<String, Object> checkAuthorization(HttpServletRequest request) {
        Map<String, Object> map = new HashMap<>();
        PGBankDetail pg = new PGBankDetail();
        Organisation orgn = new Organisation();
        boolean authKey = false;
        String pgUser = null;
        String pgPass = null;
        String userId = null;
        String password = null;
        String orgCode = request.getHeader(MainetConstants.PAYMENT_POSTING_API.ORG_CODE);
        String encodedUserIdAndPass = request.getHeader(MainetConstants.PAYMENT_POSTING_API.AUTHORIZATION);
        if (StringUtils.isEmpty(encodedUserIdAndPass) || StringUtils.isEmpty(orgCode)) {
            map.put(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE, PAYMENT_POSTING_API.ERROR_CODE_104);
            map.put(MainetConstants.PAYMENT_POSTING_API.ERROR_DESC, PAYMENT_POSTING_API.ERROR_CODE_104_MSG);
            map.put(MainetConstants.PAYMENT_POSTING_API.AUTH_STATUS, authKey);
            return map;
        }
        try {
            orgn = orgDAO.getOrganisationByShortName(orgCode);
        } catch (Exception e) {
            LOG.info("Error occurs in checkAuthorization while fetching organisation details");
            map.put(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE, PAYMENT_POSTING_API.ERROR_CODE_111);
            map.put(MainetConstants.PAYMENT_POSTING_API.ERROR_DESC, PAYMENT_POSTING_API.ERROR_CODE_111_MSG);
            map.put(MainetConstants.PAYMENT_POSTING_API.AUTH_STATUS, authKey);
            return map;
        }

        if (orgn != null) {
            byte[] valueDecoded = Base64.decodeBase64(encodedUserIdAndPass);
            String decodedUserIdAndPass = new String(valueDecoded);
            LOG.info("Decoded value is " + decodedUserIdAndPass);
            try {
                int subStringIndex = decodedUserIdAndPass.indexOf(":");
                userId = decodedUserIdAndPass.substring(0, subStringIndex);
                LOG.info("UserId  is " + userId);
                password = decodedUserIdAndPass.substring(subStringIndex + 1);
                LOG.info("password  is " + password);
            } catch (Exception e) {
                LOG.info("In checkAuthorization while fetching authentication details");
                map.put(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE, PAYMENT_POSTING_API.ERROR_CODE_110);
                map.put(MainetConstants.PAYMENT_POSTING_API.ERROR_DESC, PAYMENT_POSTING_API.ERROR_CODE_110_MSG);
                map.put(MainetConstants.PAYMENT_POSTING_API.AUTH_STATUS, authKey);
                return map;
            }

            if (orgn != null) {
                pg = paymentDAO.getBankDetailByMerchantId(userId, orgn.getOrgid());
                List<PGBankParameter> pgParamList = paymentDAO.getMerchantMasterParamByBankId(pg.getPgId(),
                        orgn.getOrgid());
                if (pg != null) {
                    if (CollectionUtils.isNotEmpty(pgParamList)) {
                        for (PGBankParameter pgDet : pgParamList) {
                            if (pgDet.getParName().equals(MainetConstants.BankParam.MID)) {
                                pgUser = pgDet.getParValue();
                            }
                            if (pgDet.getParName().equals(MainetConstants.BankParam.SALT)) {
                                pgPass = pgDet.getParValue();
                            }
                        }
                    }
                }
            }
            if (userId.equals(pgUser) && password.equals(pgPass)) {
                authKey = true;
                map.put(MainetConstants.PAYMENT_POSTING_API.PG_NAME, pg.getPgName());
                map.put(MainetConstants.PAYMENT_POSTING_API.ORG_CODE, orgCode);
                map.put(MainetConstants.PAYMENT_POSTING_API.AUTH_STATUS, authKey);
            }
        }
        if (authKey == false) {
            map.put(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE, PAYMENT_POSTING_API.ERROR_CODE_110);
            map.put(MainetConstants.PAYMENT_POSTING_API.ERROR_DESC, PAYMENT_POSTING_API.ERROR_CODE_110_MSG);
            map.put(MainetConstants.PAYMENT_POSTING_API.AUTH_STATUS, authKey);
        }
        return map;
    }

    //ENH 102063 BBPS implementation for Aqua
	@Override
	@Transactional
	public String getEncryptDecryptKey(String bankShortCode, String orgCode) {
		Organisation orgn = orgDAO.getOrganisationByShortName(orgCode);
        String key = null;
        PGBankDetail pg = paymentDAO.getBankDetailByBankName(bankShortCode, orgn.getOrgid());
        if (pg != null) {
            List<PGBankParameter> pgParamList = paymentDAO.getMerchantMasterParamByBankId(pg.getPgId(), orgn.getOrgid());
            if (CollectionUtils.isNotEmpty(pgParamList)) {
                for (PGBankParameter pgDet : pgParamList) {
                    if (pgDet.getParName().equalsIgnoreCase(MainetConstants.REQUIRED_PG_PARAM.KEY)) {
                        key = pgDet.getParValue();
                        break;
                    }
                }
            }
        }
        return key;
	}

    //ENH 102063 BBPS implementation for Aqua
	@Override
	@Transactional
	public ResponseMessageDto checkValidationForPaymentPostingV2(PaymentPostingDto payDto,
			ResponseMessageDto messageDto) {

		boolean isError = false;
		if (StringUtils.isEmpty(payDto.getApplNo()) || StringUtils.isEmpty(payDto.getPayeeName())
				|| StringUtils.isEmpty(payDto.getPayeeMobileNo()) || StringUtils.isEmpty(payDto.getDept())
				|| StringUtils.isEmpty(payDto.getPaymentAmount()) || StringUtils.isEmpty(payDto.getBankRefNum())
				|| StringUtils.isEmpty(payDto.getRequestTransactionNo()) || StringUtils.isEmpty(payDto.getModeOfPay())
				|| StringUtils.isEmpty(payDto.getOrgCode()) || StringUtils.isEmpty(payDto.getIpMac())
				|| StringUtils.isEmpty(payDto.getPaymentDateAndTime())) {
			messageDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_104);
			messageDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_104_MSG);
			isError =true;
		}
		if (!(payDto.getDept().equals(MainetConstants.DEPT_SHORT_NAME.WATER))) {
			messageDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_109);
			messageDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_109_MSG);
			//isError =true;
		}
		if (isError) {
			Long count = getCountByTransactionId(payDto.getRequestTransactionNo(), payDto.getOrgCode());
			if (count > 0) {
				messageDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_102);
				messageDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_102_MSG);
				isError =true;
			}
		}
		if (!isError) {
			messageDto.setErrorCode("");
			messageDto.setErrorDesc("");
		}
		return messageDto;
	}

    //ENH 102063 BBPS implementation for Aqua
	@Override
	@Transactional
    public ResponseMessageDto paymentPostingDataUpdate(HttpServletRequest request, PaymentPostingDto paymentPostingDto,
            String pgName) throws Exception {
        PaymentTransactionMas paymentTransactionMas = new PaymentTransactionMas();
        CommonChallanDTO offline = new CommonChallanDTO();
        ResponseMessageDto messageDto = new ResponseMessageDto();
        
        //Creating Transaction in Pending
        messageDto.setResponseCode(MainetConstants.PAYU_STATUS.PENDING);
        paymentTransactionMas = saveTransactionDetails(paymentPostingDto, offline, messageDto, PAYMENT_POSTING_API.BBPS_SBI);
        offline.setTxnId(paymentTransactionMas.getTranCmId());
        
        try {
        	
            offline = updateDataAfterPayment(paymentPostingDto, offline.getTxnId(),paymentTransactionMas.getUserId());
            messageDto = prepareResponse(paymentPostingDto, MainetConstants.FlagS);
            paymentTransactionMas = saveTransactionDetails(paymentPostingDto, offline, messageDto, PAYMENT_POSTING_API.BBPS_SBI);
            messageDto.setResponseTransactionNo(paymentTransactionMas.getTranCmId());

        } catch (Exception exception) {
            messageDto = prepareResponse(paymentPostingDto, MainetConstants.FlagF);
            paymentTransactionMas = saveTransactionDetails(paymentPostingDto, offline, messageDto, PAYMENT_POSTING_API.BBPS_SBI);
        }
        return messageDto;
    }

    //ENH 102063 BBPS implementation for Aqua
	@Override
	public long getCountByTransactionId(String tranCmId, String orgCode) {
		Organisation orgn = orgDAO.getOrganisationByShortName(orgCode);
        Long count = paymentDAO.getCountByTransactionId(tranCmId, orgn.getOrgid());
        return count;
	}
	
	private CommonChallanDTO updateDataAfterPayment(PaymentPostingDto paymentPostingDto, Long txnId,Long userId) throws Exception {
        CommonChallanDTO offline = new CommonChallanDTO();              

        Organisation orgn = orgDAO.getOrganisationByShortName(paymentPostingDto.getOrgCode());
        offline.setTxnId(txnId);
        offline.setOrgId(orgn.getOrgid());
        offline.setPropNoConnNoEstateNoV(paymentPostingDto.getApplNo());
        offline.setAmountToPay(paymentPostingDto.getPaymentAmount());
        offline.setOnlineOfflineCheck(MainetConstants.FlagY);
        offline.setApplNo(0L);     
        //Enhancement #143500 bellow line added to check BBPS related payment and add paymentMode based on that
        //offline.setOnlBbps(PAYMENT_POSTING_API.BBPS_SBI +""+"_ONL");
        offline.setUserId(userId);
        
        offline = iChallanService.getBillDetails(offline, paymentPostingDto.getDept());
        
        offline.setManualReeiptDate(Utility.stringToDate(paymentPostingDto.getPaymentDateAndTime(), MainetConstants.DATE_AND_TIME_FORMAT));
        offline.setLgIpMac(paymentPostingDto.getIpMac());
        offline.setOfflinePaymentText(CommonMasterUtility.getNonHierarchicalLookUpObject(offline.getOflPaymentMode(), orgn).getLookUpCode());
        Object[] finData = iFinancialYearService.getFinacialYearByDate(new Date());
        if ((finData != null) && (finData.length > 0))
            offline.setFaYearId(finData[0].toString());
        
        Long locId = iLocationMasService.getLocIdByLocName(MainetConstants.Location.HEAD_OFFICE);
        offline.setLoggedLocId(locId);
        
        iChallanService.updateDataAfterPayment(offline);
        
        return offline;
    }
	
	private ResponseMessageDto prepareResponse(PaymentPostingDto paymentPostingDto, String statusFlag) {
        ResponseMessageDto messageDto = new ResponseMessageDto();
        if (statusFlag.equalsIgnoreCase(MainetConstants.FlagS)) {
            messageDto.setResponseCode(MainetConstants.FlagS);
            messageDto.setResponseMessage(MainetConstants.PAYMENT_STATUS.SUCCESS);
            messageDto.setErrorCode(MainetConstants.BLANK);
            messageDto.setErrorDesc(MainetConstants.BLANK);
        } else {
            messageDto.setResponseCode(MainetConstants.FlagF);
            messageDto.setResponseMessage(MainetConstants.PAYMENT_STATUS.FAILURE);
            messageDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_108);
            messageDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_108_MSG);
        }
        messageDto.setRequestTransactionNo(paymentPostingDto.getRequestTransactionNo());
        return messageDto;

    }

	// ENH 102063 BBPS implementation for Aqua
	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public PaymentTransactionMas saveTransactionDetails(PaymentPostingDto paymentPostingDto, CommonChallanDTO result,
			ResponseMessageDto messageDto, String pgName) throws JsonProcessingException {
		final PaymentTransactionMas paymentTransactionMas = new PaymentTransactionMas();
		PGBankDetail pg = null;
		Employee emp = null;
		Organisation orgn = orgDAO.getOrganisationByShortName(paymentPostingDto.getOrgCode());

		if (StringUtils.isEmpty(pgName)) {
			pgName = MainetConstants.PAYMENT_POSTING_API.BBPS_SBI; 
			pg = paymentDAO.getBankDetailByBankName(pgName, orgn.getOrgid());
			
			//Bank LoginName is same as Bank Name without space
			String empPgName = pgName.replaceAll(" ", "");
			emp = employeeService.getEmployeeByLoginName(empPgName, orgn, MainetConstants.IsDeleted.ZERO);
		} else {			
			pg = paymentDAO.getBankDetailByBankName(pgName, orgn.getOrgid());
			
			//Bank LoginName is same as Bank Name without space
			String empPgName = pgName.replaceAll(" ", "");
			emp = employeeService.getEmployeeByLoginName(empPgName, orgn, MainetConstants.IsDeleted.ZERO);			
		}
		
		if (pg != null) {
			paymentTransactionMas.setPgType(String.valueOf(pg.getPgId()));
			paymentTransactionMas.setPgSource(pg.getPgName());
		}
		if (emp != null && emp.getEmpId() != null)
			paymentTransactionMas.setUserId(emp.getEmpId());
		else
			paymentTransactionMas.setUserId(Long.valueOf(MainetConstants.NUMBERS.ONE));
		
		paymentTransactionMas.setLmodDate(new Date());
		paymentTransactionMas.setLgIpMac(paymentPostingDto.getIpMac());
		paymentTransactionMas.setOrgId(orgn.getOrgid());
		paymentTransactionMas.setReferenceDate(
				Utility.stringToDate(paymentPostingDto.getPaymentDateAndTime(), MainetConstants.DATE_AND_TIME_FORMAT));
		paymentTransactionMas.setSendKey(MainetConstants.BankParam.KEY);
		paymentTransactionMas.setSendAmount(new BigDecimal(paymentPostingDto.getPaymentAmount()));
		paymentTransactionMas.setSendProductinfo(MainetConstants.FlagL);
		paymentTransactionMas.setSendFirstname(paymentPostingDto.getPayeeName());
		paymentTransactionMas.setSendEmail(paymentPostingDto.getPayeeEmail());
		paymentTransactionMas.setSendPhone(paymentPostingDto.getPayeeMobileNo());
		if (paymentPostingDto.gettId() != null) {
			paymentTransactionMas.setSendSurl(paymentPostingDto.gettId());
		}else {
			paymentTransactionMas.setSendSurl(MainetConstants.BLANK);
		}
		if (paymentPostingDto.getDirectBillChannel() != null) {
			paymentTransactionMas.setSendFurl(paymentPostingDto.getDirectBillChannel());
		}else {
			paymentTransactionMas.setSendFurl(MainetConstants.BLANK);
		}
		paymentTransactionMas.setSendSalt(MainetConstants.BankParam.SALT);
		paymentTransactionMas.setReferenceId(paymentPostingDto.getApplNo());
		paymentTransactionMas.setSendUrl(MainetConstants.BankParam.SURL);
		paymentTransactionMas.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.REVENUE_BASED);
		paymentTransactionMas.setLangId((new Short(MainetConstants.ENGLISH)).intValue());
		paymentTransactionMas.setRecvBankRefNum(paymentPostingDto.getBankRefNum());
		paymentTransactionMas.setRecvMihpayid(paymentPostingDto.getRequestTransactionNo());
		paymentTransactionMas.setCfcMode(paymentPostingDto.getModeOfPay());
		paymentTransactionMas.setRecvMode(paymentPostingDto.getModeOfPay());
		paymentTransactionMas.setRecvNetAmountDebit(Double.valueOf(paymentPostingDto.getPaymentAmount()));
		paymentTransactionMas.setSendHash(mapper.writeValueAsString(paymentPostingDto));
		paymentTransactionMas.setRecvStatus(MainetConstants.PAYU_STATUS.PENDING);

		if (null != messageDto && null != messageDto.getResponseCode()
				&& MainetConstants.PAYU_STATUS.PENDING.equals(messageDto.getResponseCode())) {

			paymentDAO.saveTranscationBeforeResponse(paymentTransactionMas);
			messageDto.setResponseCode("");
		} else {
			paymentTransactionMas.setTranCmId(result.getTxnId());
			if(!Pattern.matches("\\d+",paymentTransactionMas.getReferenceId()) && result.getUniquePrimaryId()!=null && Pattern.matches("\\d+",result.getUniquePrimaryId()))
			paymentTransactionMas.setReferenceId(result.getUniquePrimaryId());
			paymentTransactionMas.setUpdatedBy(paymentTransactionMas.getUserId());
			paymentTransactionMas.setUpdatedDate(new Date());
			paymentTransactionMas.setRecvStatus(messageDto.getResponseMessage());
			paymentTransactionMas.setRecvErrm(messageDto.getErrorDesc());
			paymentTransactionMas.setRecvHash(mapper.writeValueAsString(messageDto));

			paymentDAO.saveTranscationBeforeResponse(paymentTransactionMas);
		}
		return paymentTransactionMas;
	}

    //ENH 102063 BBPS implementation for Aqua
    @Override
    public Map<String, String> getPaymentPostingStatus(String requestTransactionNo) {
        Map<String, String> responseMap = new HashMap<>();
        PaymentTransactionMas paymentTransactionMas = paymentDAO.getTransMasByMihpayId(requestTransactionNo);
        if (paymentTransactionMas != null) {
            if (paymentTransactionMas.getRecvStatus().equals(MainetConstants.COMMON_STATUS.SUCCESS)) {
                responseMap.put(MainetConstants.ResponseCode, MainetConstants.FlagS);
                responseMap.put(MainetConstants.ResponseMessage, MainetConstants.COMMON_STATUS.SUCCESS);
                responseMap.put(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE, MainetConstants.BLANK);
                responseMap.put(MainetConstants.PAYMENT_POSTING_API.ERROR_DESC, MainetConstants.BLANK);
            } else {
                responseMap.put(MainetConstants.ResponseCode, MainetConstants.FlagF);
                responseMap.put(MainetConstants.ResponseMessage, MainetConstants.COMMON_STATUS.FAILURE);
                responseMap.put(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE, MainetConstants.BLANK);
                responseMap.put(MainetConstants.PAYMENT_POSTING_API.ERROR_DESC, MainetConstants.BLANK);
            }
        } else {
            responseMap.put(MainetConstants.ResponseCode, MainetConstants.FlagF);
            responseMap.put(MainetConstants.ResponseMessage, MainetConstants.COMMON_STATUS.FAILURE);
            responseMap.put(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE, MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_106);
            responseMap.put(MainetConstants.PAYMENT_POSTING_API.ERROR_DESC, MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_106_MSG);
        }

        return responseMap;
    }

    //ENH 102063 BBPS implementation for Aqua
    @Override
    @Transactional
    public Organisation getOgrnByOrgCode(String orgCode) {
        Organisation orgn = null;
        try {
            orgn = orgDAO.getOrganisationByShortName(orgCode);
        } catch (Exception e) {
            LOG.info("Error occurs in getOgrnByOrgCode while fetching organisation details");
        }
        return orgn;
    }

    //ENH 102063 BBPS implementation for Aqua
    @Override
    @Transactional
    public ResponseEntity<?> getDetails(PaymentDetailSearchDTO paySearchDeatilDto) {
        PaymentDetailsResponseDTO payResponseDto = new PaymentDetailsResponseDTO();
        ResponseEntity<?> responseEntity = null;
        Organisation orgn = getOgrnByOrgCode(paySearchDeatilDto.getOrgCode());
        Long count = 0L;
        if (StringUtils.isNotBlank(paySearchDeatilDto.getApplNo())) {
            count = getCountByApplNoOrLegacyNo(paySearchDeatilDto.getApplNo(),
                    null, orgn.getOrgid(), paySearchDeatilDto.getDeptCode());
            if (count > 0) {
                paySearchDeatilDto.setLegacyApplNo(MainetConstants.BLANK);
            }
        }
        /*if (count == 0 && StringUtils.isNotBlank(paySearchDeatilDto.getLegacyApplNo())) {
            count = getCountByApplNoOrLegacyNo(null,
                    paySearchDeatilDto.getLegacyApplNo(), orgn.getOrgid(),
                    paySearchDeatilDto.getDeptCode());
            if (count > 0) {
                paySearchDeatilDto.setApplNo(MainetConstants.BLANK);
            }
        }*/
        if (count != null && count > 0) {
            payResponseDto = fetchPaymentDetails(paySearchDeatilDto, orgn.getOrgid());
            responseEntity = ResponseEntity.status(HttpStatus.OK).body(payResponseDto);
        } else {

            payResponseDto.setResponseCode(MainetConstants.FlagF);
            payResponseDto.setResponseMessage(MainetConstants.COMMON_STATUS.FAILURE);
            payResponseDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_105);
            payResponseDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_105_MSG);
            responseEntity = ResponseEntity.status(HttpStatus.OK).body(payResponseDto);
        }
        return responseEntity;
    }

    // ENH 102063 BBPS implementation for Aqua
    @Override
    @Transactional
    public PaymentDetailsResponseDTO fetchPaymentDetails(PaymentDetailSearchDTO paySearchDeatilDto, Long orgId) {
    	PaymentDetailsResponseDTO payResponseDto = new PaymentDetailsResponseDTO();
    	CommonChallanDTO offline = new CommonChallanDTO();
    	try {
    		offline.setOrgId(orgId);
    		offline.setPropNoConnNoEstateNoV(paySearchDeatilDto.getApplNo());
    		offline.setPropNoConnNoEstateNoL(paySearchDeatilDto.getLegacyApplNo());
    		offline.setUserId(2L);
    		offline.setAmountToShow(0d);
    		offline = iChallanService.getBillDetails(offline, paySearchDeatilDto.getDeptCode());
    		if (null !=offline) {
    			payResponseDto.setApplNo(offline.getPropNoConnNoEstateNoV());
    			payResponseDto.setLegacyApplNo(offline.getReferenceNo());
    			payResponseDto.setPayeeName(offline.getApplicantName());
    			payResponseDto.setPayeeEmail(offline.getEmailId());
    			payResponseDto.setPayeeAddress(offline.getApplicantAddress());
    			payResponseDto.setAddPar1(offline.getLocName());
    			payResponseDto.setPayeeMobileNo(offline.getMobileNumber());
    			payResponseDto.setPaymentAmount(offline.getAmountToShow().toString());
    			payResponseDto.setOrgCode(paySearchDeatilDto.getOrgCode());
    			payResponseDto.setDeptCode(paySearchDeatilDto.getDeptCode());
    			payResponseDto.setResponseCode(MainetConstants.FlagS);
    			payResponseDto.setResponseMessage(MainetConstants.PAYMENT_STATUS.SUCCESS);
    			if (!offline.getBillDetails().isEmpty()) {
    				payResponseDto.setBillNumber(offline.getBillDetails().get("bmNo"));
    				payResponseDto.setBillDate(offline.getBillDetails().get("bmBilldt"));
    				payResponseDto.setDueDate(offline.getBillDetails().get("bmDuedate"));
    				payResponseDto.setBillPeriod(offline.getBillDetails().get("billPeriod"));
                } else { // pure advanced payment case
                    Map<String, String> map = new HashMap<>();
                    LocalDate date = LocalDate.now();
                    LocalDate dueDate = LocalDate.now().plusDays(30);
                    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                    String billDueDate = dueDate.format(dtf);
                    String todayDate = date.format(dtf);
                    /*below paramenter shared by NPCI in case of pure advanced payment at bbps*/
                    payResponseDto.setBillNumber("NA");
                    payResponseDto.setBillDate(todayDate);
                    payResponseDto.setDueDate(billDueDate);
                    payResponseDto.setBillPeriod("Monthly");
                }
    		}
    	} catch (Exception ex) {
    		payResponseDto.setResponseCode(MainetConstants.FlagF);
    		payResponseDto.setResponseMessage(MainetConstants.PAYMENT_STATUS.FAILURE);
    		payResponseDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_112);
    		payResponseDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_112_MSG);    		
    	}
    	return payResponseDto;
    }

    //ENH 102063 BBPS implementation for Aqua
    @Override
    @Transactional
    public Long getCountByApplNoOrLegacyNo(String applNo, String legacyApplNo, Long orgId, String deptCode) {
        Long count = null;
        try {
            BillDetailsService billDetailsService = null;
            switch (deptCode) {
            /*case MainetConstants.DEPT_SHORT_NAME.PROPERTY:
                billDetailsService = ApplicationContextProvider.getApplicationContext().getBean(
                        MainetConstants.PAYMENT_POSTING_API.PROPERTY_BILL_PAYMENT,
                        BillDetailsService.class);
                break;*/
            case MainetConstants.DEPT_SHORT_NAME.WATER:
                billDetailsService = ApplicationContextProvider.getApplicationContext().getBean(
                        MainetConstants.PAYMENT_POSTING_API.WATER_BILL_SERVICE,
                        BillDetailsService.class);
                break;
            }
            count = billDetailsService.getCountByApplNoOrLegacyNo(applNo, legacyApplNo, orgId);
        } catch (Exception e) {
            throw new FrameworkException(
                    "Exception in getCountByApplNoOrLegacyNo of paymentserviceImpl :",
                    e);
        }
        return count;
    }
    
    //Enhancement #139544 State bank of India powered Pine Labs Android POS Proposition implementation for Aqua
    @Override
    @Transactional
    public Map<String,Object> getBillDetails(PaymentDetailSearchDTO paySearchDeatilDto,Organisation orgn,String empName) {
        PaymentDetailsResponseDTO payResponseDto = new PaymentDetailsResponseDTO();
        Map<String,Object> map=new HashMap<>();
        List<Integer> PaymentModes=new ArrayList<>();
        Map<String,Object> responsemap = new HashMap<>();
        //Organisation orgn = getOgrnByOrgCode(paySearchDeatilDto.getOrgCode());
        Long count = 0L;
        if (StringUtils.isNotBlank(paySearchDeatilDto.getApplNo())) {
            count = getCountByApplNoOrLegacyNo(paySearchDeatilDto.getApplNo(),
                    null, orgn.getOrgid(), paySearchDeatilDto.getDeptCode());
            if (count > 0) {
                paySearchDeatilDto.setLegacyApplNo(MainetConstants.BLANK);
            }
        }
        /*if (count == 0 && StringUtils.isNotBlank(paySearchDeatilDto.getLegacyApplNo())) {
            count = getCountByApplNoOrLegacyNo(null,
                    paySearchDeatilDto.getLegacyApplNo(), orgn.getOrgid(),
                    paySearchDeatilDto.getDeptCode());
            if (count > 0) {
                paySearchDeatilDto.setApplNo(MainetConstants.BLANK);
            }
        }*/
        if (count != null && count > 0) {
            payResponseDto = fetchPaymentDetails(paySearchDeatilDto, orgn.getOrgid());
            if(!(payResponseDto.getErrorCode().equals(""))) {
            	responsemap.put(MainetConstants.INDIA_BANK_PINELAB.STATUS,MainetConstants.CommonConstants.ONE);
                responsemap.put(MainetConstants.INDIA_BANK_PINELAB.REASON,payResponseDto.getErrorDesc());
            }else {
            	/*try {
					getConsumerDetailsByccnNO( paySearchDeatilDto.getApplNo(), orgn.getOrgid());
				} catch (ClassNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (LinkageError e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}*/
            	//LocationMasEntity locMas = iLocationMasService.findbyLocationId(locId);
            	long billAmount = Long.valueOf(Double.valueOf(payResponseDto.getPaymentAmount()).longValue()) * 100L;
            PaymentModes.add(MainetConstants.INDIA_BANK_PINELAB.CARD);
            PaymentModes.add(MainetConstants.INDIA_BANK_PINELAB.CASH);
            PaymentModes.add(MainetConstants.INDIA_BANK_PINELAB.UPI);
            map.put(MainetConstants.INDIA_BANK_PINELAB.CCNHOLDERNAME,payResponseDto.getPayeeName());
            if(payResponseDto.getAddPar1()!=null) {
                map.put(MainetConstants.INDIA_BANK_PINELAB.WARDNAME,payResponseDto.getAddPar1());
            }else {
                map.put(MainetConstants.INDIA_BANK_PINELAB.WARDNAME,MainetConstants.BLANK);
            }
            if(payResponseDto.getBillPeriod()!=null){
                String billPeriodSplitterRegex=" to ";
                String billPeriod=MainetConstants.BLANK;
                String[] dateObj = payResponseDto.getBillPeriod().split(billPeriodSplitterRegex);
                if(dateObj.length==2) {
                    billPeriod= changeDateFormat(dateObj[0]) + billPeriodSplitterRegex + changeDateFormat(dateObj[1]);
                }else {
                    billPeriod= payResponseDto.getBillPeriod();
                }
                map.put(MainetConstants.INDIA_BANK_PINELAB.BILLPERIOD,billPeriod); 
            }
                       
            map.put(MainetConstants.INDIA_BANK_PINELAB.BILLNO,payResponseDto.getBillNumber());
            map.put(MainetConstants.INDIA_BANK_PINELAB.PAYEENAME, payResponseDto.getPayeeName());
            map.put(MainetConstants.INDIA_BANK_PINELAB.PAYEEEMAIL, payResponseDto.getPayeeEmail());
            map.put(MainetConstants.INDIA_BANK_PINELAB.BILLDATE, changeDateFormat(payResponseDto.getBillDate()));
            map.put(MainetConstants.INDIA_BANK_PINELAB.REPRESENTATIVE_NAME, empName);
            responsemap.put(MainetConstants.INDIA_BANK_PINELAB.STATUS,MainetConstants.CommonConstants.ZERO);
            responsemap.put(MainetConstants.INDIA_BANK_PINELAB.REASON,"NA");
            responsemap.put(MainetConstants.INDIA_BANK_PINELAB.BILLAMOUNT,billAmount);
            responsemap.put(MainetConstants.INDIA_BANK_PINELAB.CHARGESLIPINFO,map);
            responsemap.put(MainetConstants.INDIA_BANK_PINELAB.ALLOWEDPAYMENTMODES,PaymentModes);
            responsemap.put(MainetConstants.INDIA_BANK_PINELAB.BILLIDENTIFIER,payResponseDto.getApplNo());
            
            }
        } else {

            payResponseDto.setResponseCode(MainetConstants.FlagF);
            payResponseDto.setResponseMessage(MainetConstants.COMMON_STATUS.FAILURE);
            payResponseDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_105);
            payResponseDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_105_MSG);
            responsemap.put(MainetConstants.INDIA_BANK_PINELAB.STATUS,MainetConstants.CommonConstants.ONE);
            responsemap.put(MainetConstants.INDIA_BANK_PINELAB.REASON,MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_105_MSG);
            
        }
        return responsemap;
    }
    
    private String changeDateFormat(String yyyyMMDD) {
        try {
            Date dateObj = Utility.stringToDate(yyyyMMDD, MainetConstants.DATE_FORMATS);
            String dateString = Utility.dateToString(dateObj, MainetConstants.DATE_FORMAT_UPLOAD);
            return dateString;
        } catch (Exception e) {
            LOG.error("Not valid Date", e);
            return MainetConstants.BLANK;
        }
    }
    
  //Enhancement #139544 State bank of India powered Pine Labs Android POS Proposition implementation for Aqua
    @Override
    @Transactional
    public ResponseMessageDto paymentPostingDataUpdateIndiaBank(HttpServletRequest request, PaymentPostingDto paymentPostingDto, String pgName,String ApiName) throws Exception
    {
    	 PaymentTransactionMas paymentTransactionMas = new PaymentTransactionMas();
         CommonChallanDTO offline = new CommonChallanDTO();
         ResponseMessageDto messageDto = new ResponseMessageDto();
         
         //Creating Transaction in Pending
         messageDto.setResponseCode(MainetConstants.PAYU_STATUS.PENDING);
         paymentTransactionMas = saveTransactionDetailsIndiaBank(paymentPostingDto, offline, messageDto,ApiName);
         offline.setTxnId(paymentTransactionMas.getTranCmId());
         
         try {
         	
             offline = updateDataAfterPaymentIndiaBank(paymentPostingDto, offline.getTxnId(),paymentTransactionMas.getUserId(),ApiName);
             messageDto = prepareResponse(paymentPostingDto, MainetConstants.FlagS);
             paymentTransactionMas = saveTransactionDetailsIndiaBank(paymentPostingDto, offline, messageDto,ApiName);
             messageDto.setResponseTransactionNo(paymentTransactionMas.getTranCmId());

         } catch (Exception exception) {
             messageDto = prepareResponse(paymentPostingDto, MainetConstants.FlagF);
             paymentTransactionMas = saveTransactionDetailsIndiaBank(paymentPostingDto, offline, messageDto,ApiName);
         }
         return messageDto;

    }
    
    @Transactional(propagation = Propagation.REQUIRES_NEW)
	public PaymentTransactionMas saveTransactionDetailsIndiaBank(PaymentPostingDto paymentPostingDto, CommonChallanDTO result,
			ResponseMessageDto messageDto, String pgName) throws JsonProcessingException {
		final PaymentTransactionMas paymentTransactionMas = new PaymentTransactionMas();
		PGBankDetail pg = null;
		Employee emp = null;
		Organisation orgn = orgDAO.getOrganisationByShortName(paymentPostingDto.getOrgCode());

		if (StringUtils.isEmpty(pgName)) {
			pgName = MainetConstants.PAYMENT_POSTING_API.POS_PINE_LAB; 
			pg = paymentDAO.getBankDetailByBankName(pgName, orgn.getOrgid());
			
			//Bank LoginName is same as Bank Name without space
			String empPgName = pgName.replaceAll(" ", "");
			emp = employeeService.getEmployeeByLoginName(empPgName, orgn, MainetConstants.IsDeleted.ZERO);
		} else {			
			pg = paymentDAO.getBankDetailByBankName(pgName, orgn.getOrgid());
			
			//Bank LoginName is same as Bank Name without space
			String empPgName = pgName.replaceAll(" ", "");
			emp = employeeService.getEmployeeByLoginName(empPgName, orgn, MainetConstants.IsDeleted.ZERO);			
		}
		
		if (pg != null) {
			paymentTransactionMas.setPgType(String.valueOf(pg.getPgId()));
			paymentTransactionMas.setPgSource(pg.getPgName());
		}
		if (emp != null && emp.getEmpId() != null)
			paymentTransactionMas.setUserId(emp.getEmpId());
		else
			paymentTransactionMas.setUserId(Long.valueOf(MainetConstants.NUMBERS.ONE));
		
		paymentTransactionMas.setLmodDate(new Date());
		paymentTransactionMas.setLgIpMac(paymentPostingDto.getIpMac());
		paymentTransactionMas.setOrgId(orgn.getOrgid());
		paymentTransactionMas.setReferenceDate((new DateTime(paymentPostingDto.getPaymentDateAndTime()).toDate()));
		paymentTransactionMas.setSendKey(MainetConstants.BankParam.KEY);
		paymentTransactionMas.setSendAmount(new BigDecimal(paymentPostingDto.getPaymentAmount()));
		paymentTransactionMas.setSendProductinfo(MainetConstants.FlagL);
		paymentTransactionMas.setSendFirstname(paymentPostingDto.getPayeeName());
		paymentTransactionMas.setSendEmail(paymentPostingDto.getPayeeEmail());
		paymentTransactionMas.setSendPhone(paymentPostingDto.getPayeeMobileNo());
		paymentTransactionMas.setSendSurl(MainetConstants.BLANK);
		paymentTransactionMas.setSendFurl(MainetConstants.BLANK);
		paymentTransactionMas.setSendSalt(MainetConstants.BankParam.SALT);
		paymentTransactionMas.setReferenceId(paymentPostingDto.getApplNo());
		paymentTransactionMas.setSendUrl(MainetConstants.BankParam.SURL);
		paymentTransactionMas.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.REVENUE_BASED);
		paymentTransactionMas.setLangId((new Short(MainetConstants.ENGLISH)).intValue());
		paymentTransactionMas.setRecvBankRefNum(paymentPostingDto.getBankRefNum());
		paymentTransactionMas.setRecvMihpayid(paymentPostingDto.getRequestTransactionNo());
		paymentTransactionMas.setCfcMode(paymentPostingDto.getModeOfPay());
		paymentTransactionMas.setRecvMode(paymentPostingDto.getModeOfPay());
		paymentTransactionMas.setRecvNetAmountDebit(Double.valueOf(paymentPostingDto.getPaymentAmount()));
		paymentTransactionMas.setSendHash(mapper.writeValueAsString(paymentPostingDto));
		paymentTransactionMas.setRecvStatus(MainetConstants.PAYU_STATUS.PENDING);

		if (null != messageDto && null != messageDto.getResponseCode()
				&& MainetConstants.PAYU_STATUS.PENDING.equals(messageDto.getResponseCode())) {

			paymentDAO.saveTranscationBeforeResponse(paymentTransactionMas);
			messageDto.setResponseCode("");
		} else {
			paymentTransactionMas.setTranCmId(result.getTxnId());
			if(!Pattern.matches("\\d+",paymentTransactionMas.getReferenceId()) && result.getUniquePrimaryId()!=null && Pattern.matches("\\d+",result.getUniquePrimaryId()))
			paymentTransactionMas.setReferenceId(result.getUniquePrimaryId());
			paymentTransactionMas.setUpdatedBy(paymentTransactionMas.getUserId());
			paymentTransactionMas.setUpdatedDate(new Date());
			paymentTransactionMas.setRecvStatus(messageDto.getResponseMessage());
			paymentTransactionMas.setRecvErrm(messageDto.getErrorDesc());
			paymentTransactionMas.setRecvHash(mapper.writeValueAsString(messageDto));

			paymentDAO.saveTranscationBeforeResponse(paymentTransactionMas);
		}
		return paymentTransactionMas;
	}
    
    private CommonChallanDTO updateDataAfterPaymentIndiaBank(PaymentPostingDto paymentPostingDto, Long txnId,Long userId,String pgName) throws Exception {
        CommonChallanDTO offline = new CommonChallanDTO();              

        Organisation orgn = orgDAO.getOrganisationByShortName(paymentPostingDto.getOrgCode());
        offline.setTxnId(txnId);
        offline.setOrgId(orgn.getOrgid());
        offline.setPropNoConnNoEstateNoV(paymentPostingDto.getApplNo());
        offline.setAmountToPay(paymentPostingDto.getPaymentAmount());
        offline.setOnlineOfflineCheck(MainetConstants.FlagY);
        offline.setApplNo(0L);     
        offline.setUserId(userId);
        if(MainetConstants.PAYMENT_POSTING_API.POS_PINE_LAB.equals(pgName))
        offline.setOnlBbps(MainetConstants.PAYMENT_POSTING_API.POS_SBI);//payMode
        
        offline = iChallanService.getBillDetails(offline, paymentPostingDto.getDept());
        
        offline.setManualReeiptDate(Utility.stringToDate(paymentPostingDto.getPaymentDateAndTime(), MainetConstants.DATE_AND_TIME_FORMAT));
        offline.setLgIpMac(paymentPostingDto.getIpMac());
        offline.setOfflinePaymentText(CommonMasterUtility.getNonHierarchicalLookUpObject(offline.getOflPaymentMode(), orgn).getLookUpCode());
        Object[] finData = iFinancialYearService.getFinacialYearByDate(new Date());
        if ((finData != null) && (finData.length > 0))
            offline.setFaYearId(finData[0].toString());
        
        Long locId = iLocationMasService.getLocIdByLocName(MainetConstants.Location.HEAD_OFFICE);
        offline.setLoggedLocId(locId);
        
        iChallanService.updateDataAfterPayment(offline);
        
        return offline;
    }
    
  //Enhancement #139544 State bank of India powered Pine Labs Android POS Proposition implementation for Aqua
    @Override
    public Map<String, String> CheckRequestTransactionNo(String requestTransactionNo) {
        Map<String, String> responseMap = new HashMap<>();
        PaymentTransactionMas paymentTransactionMas = paymentDAO.getTransMasByMihpayId(requestTransactionNo);
        if (paymentTransactionMas != null) {
           /* if (paymentTransactionMas.getRecvStatus().equals(MainetConstants.COMMON_STATUS.SUCCESS)) {
                responseMap.put(MainetConstants.ResponseCode, MainetConstants.FlagS);
                responseMap.put(MainetConstants.ResponseMessage, MainetConstants.COMMON_STATUS.SUCCESS);
                responseMap.put(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE, MainetConstants.BLANK);
                responseMap.put(MainetConstants.PAYMENT_POSTING_API.ERROR_DESC, MainetConstants.BLANK);
            } else {*/
                responseMap.put(MainetConstants.ResponseCode, MainetConstants.FlagF);
                responseMap.put(MainetConstants.ResponseMessage, MainetConstants.COMMON_STATUS.FAILURE);
                responseMap.put(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE, MainetConstants.BLANK);
                responseMap.put(MainetConstants.PAYMENT_POSTING_API.ERROR_DESC, MainetConstants.BLANK);
            /*} */
        }
        return responseMap;
    }
   
    public PaymentDetailsResponseDTO getConsumerDetailsByccnNO(final String ccn,Long orgid)
            throws ClassNotFoundException, LinkageError {
        Class<?> clazz = null;
        Object runtimeService = null;
        Object dto=null;
        PaymentDetailsResponseDTO name=null;
       
       final String serviceName = "com.abm.mainet.water.service.HelpDeskService";
        if (!StringUtils.isEmpty(serviceName)) {
            clazz = ClassUtils.forName(serviceName, ApplicationContextProvider.getApplicationContext()
                    .getClassLoader());
            runtimeService = ApplicationContextProvider.getApplicationContext().getAutowireCapableBeanFactory()
                    .autowire(clazz, 1, false);
            final Method method = ReflectionUtils.findMethod(clazz,
                    "fetchConsumerDetailsByConnNo",
                    new Class[] { String.class,Long.class });
            dto =  ReflectionUtils.invokeMethod(method, runtimeService,
                    new Object[] { ccn,orgid });
        }
        return name;
    }
  //Enhancement #139544 State bank of India powered Pine Labs Android POS Proposition implementation for Aqua
    @Override
	@Transactional
    public Map<String, Object> getHeaderData(HttpServletRequest request) {
        Map<String, Object> map = new HashMap<>();
        String hash = request.getHeader(MainetConstants.INDIA_BANK_PINELAB.X_REQ_HASH);
        map.put("hash", hash);
        map.put(MainetConstants.INDIA_BANK_PINELAB.X_API_KEY, request.getHeader(MainetConstants.INDIA_BANK_PINELAB.X_API_KEY));
        map.put(MainetConstants.INDIA_BANK_PINELAB.X_REQ_POS_ID,
                request.getHeader(MainetConstants.INDIA_BANK_PINELAB.X_REQ_POS_ID));
        return map;
    }
    
    @Override
    public PaymentTransactionMas getCheckPaymentPostingStatus(String requestTransactionNo) {
        
        PaymentTransactionMas paymentTransactionMas = paymentDAO.getTransMasByMihpayId(requestTransactionNo);
        
        return paymentTransactionMas;
    }
    
    @Override
    public String getCCNumber(Long csid) {
        
        String ccNumber = paymentDAO.getCsmrInfoByCsId(csid);
       
        return ccNumber;
    }
    
    @Override
	@Transactional
	public void updateOnlinePosTransactionMas(PaymentRequestDTO paymentRequestDTO) {
		PaymentTransactionMas paymentTransactionMas = paymentDAO.getOnlineTransactionMasByTrackId(paymentRequestDTO.getTxnid());
		paymentTransactionMas.setSendUrl(paymentRequestDTO.getPgUrl());
		paymentTransactionMas.setSendSurl(paymentRequestDTO.getSuccessUrl());
		paymentTransactionMas.setSendFurl(paymentRequestDTO.getCancelUrl());
		if (paymentRequestDTO.getKey() != null) {
			paymentTransactionMas.setSendKey(paymentRequestDTO.getKey());
		} else {
			paymentTransactionMas.setSendKey(MainetConstants.BLANK);
		}
		paymentTransactionMas.setPgType(MainetConstants.PAYMENT_TYPE.PAY_BY_POS);
		paymentTransactionMas.setRecvMode(paymentRequestDTO.getPayMode());
		paymentTransactionMas.setCfcMode(paymentRequestDTO.getPayMode());
		paymentTransactionMas.setRecvHash(paymentRequestDTO.getHash());
		if (paymentRequestDTO.getMerchantId() != null) {
			paymentTransactionMas.setRecvBankRefNum(paymentRequestDTO.getMerchantId());
			paymentTransactionMas.setRecvMihpayid(paymentRequestDTO.getMerchantId());
		}
		paymentTransactionMas.setRecvStatus(paymentRequestDTO.getRcvStatus());
		paymentTransactionMas.setPgSource(paymentRequestDTO.getPgName());
		paymentDAO.updateOnlineTransactionMas(paymentTransactionMas);
	}
}
