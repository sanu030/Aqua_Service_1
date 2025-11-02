package com.abm.mainet.common.integration.payment.service;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.codehaus.jackson.map.ObjectMapper;
import org.json.JSONObject;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import com.abm.mainet.bill.service.BillPaymentService;
import com.abm.mainet.cfc.challan.service.IChallanService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.acccount.domain.TbSrcptFeesDetEntity;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptFeesDetBean;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptModesDetBean;
import com.abm.mainet.common.integration.payment.dao.PaymentDAO;
import com.abm.mainet.common.integration.payment.entity.PaymentTransactionMas;
import com.abm.mainet.common.master.service.ICommonReversalEntry;
import com.abm.mainet.common.repository.ReceiptRepository;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UtilityService;

@Primary
@Service
@Scope(proxyMode = ScopedProxyMode.INTERFACES)
@EnableTransactionManagement
public class CreditNotePaymentServiceImpl implements CreditNotePaymentService {

    protected Logger LOG = Logger.getLogger(PaymentServiceImpl.class);

    @Resource
    private PaymentDAO paymentDAO;

    @Resource
    private IChallanService iChallanService;
    
    @Autowired
    private BillPaymentService billPaymentService;
    
    @Autowired
    ReceiptRepository receiptRepository;

    @Autowired
    ICommonReversalEntry iCommonReversalEntry;
    
    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public Map<String, String> generateOtpForCreditNote(Map<String, String> responseMap)
            throws FrameworkException {

        final Long transId = Long.parseLong(responseMap.get(MainetConstants.BankParam.TXN_ID));

        PaymentTransactionMas paymentTransactionMas = paymentDAO.getOnlineTransactionMasByTrackId(transId);

        if (paymentTransactionMas == null) {
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.EXCEPTION,
                    "Could not find current transaction ! Please try again!");

            throw new FrameworkException("Could not find current transaction ! Please try again!");
        }

        final String mobOtpNo = UtilityService.generateRandomNumericCode(MainetConstants.OTP_PRASSWORD_LENGTH);
        final String emailOtpNo = UtilityService.generateRandomNumericCode(MainetConstants.OTP_PRASSWORD_LENGTH);
        paymentTransactionMas.setUpdatedDate(new Date());
        paymentTransactionMas.setRecvMihpayid(String.valueOf(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.VENDOR_ID)));
        paymentTransactionMas.setMobNoOTP(Base64.getEncoder().encodeToString(mobOtpNo.getBytes(StandardCharsets.UTF_8)));
        paymentTransactionMas.setEmailIdOTP(Base64.getEncoder().encodeToString(emailOtpNo.getBytes(StandardCharsets.UTF_8)));
        paymentTransactionMas = paymentDAO.updateOnlineTransactionMas(paymentTransactionMas);
        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.MOBNO_OTP, mobOtpNo);
        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.EMAIL_ID_OTP, emailOtpNo);
        responseMap = iChallanService.sendSmsEmail(responseMap);

        return responseMap;

    }

    @Override
    @Transactional
    public Map<String, String> creditNotePostingToSAP(Map<String, String> responseMap) {
        JSONObject jo = new JSONObject();
        final Long txnId = Long.parseLong(String.valueOf(responseMap.get(MainetConstants.BankParam.TXN_ID)));
        List<Object[]> dtoList = paymentDAO.getcreditNoteCsvDataBytxnId(txnId);
        List<Map<String, String>> csvRowList = new ArrayList<>();
        Map<String, String> map1 = null;
        if (dtoList != null && !dtoList.isEmpty()) {
            for (Object[] dto : dtoList) {
                map1 = new HashMap<String, String>();
                if (dto[0] == null)
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM1, MainetConstants.BLANK);
                else
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM1, dto[0].toString());

                if (dto[1] == null)
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM2, MainetConstants.BLANK);
                else
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM2, dto[1].toString());

                if (dto[2] == null)
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM3, MainetConstants.BLANK);
                else
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM3, dto[2].toString());

                if (dto[3] == null)
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM4, MainetConstants.BLANK);
                else
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM4, dto[3].toString());

                if (dto[4] == null)
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM5, MainetConstants.BLANK);
                else
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM5, dto[4].toString());

                if (dto[5] == null)
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM6, MainetConstants.BLANK);
                else
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM6, dto[5].toString());

                if (dto[6] == null)
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM7, MainetConstants.BLANK);
                else
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM7, dto[6].toString());

                if (dto[7] == null)
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM8, MainetConstants.BLANK);
                else
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM8, dto[7].toString());

                if (dto[8] == null)
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM9, MainetConstants.BLANK);
                else
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM9, dto[8].toString());
                if (dto[9] == null)
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM10, MainetConstants.BLANK);
                else
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM10, dto[9].toString());
                if (dto[10] == null)
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM11, MainetConstants.BLANK);
                else
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM11, dto[10].toString());
                if (dto[11] == null)
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM12, MainetConstants.BLANK);
                else
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM12, dto[11].toString());
                if (dto[12] == null)
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM13, MainetConstants.BLANK);
                else
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM13, dto[12].toString());
                if (dto[13] == null)
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM14, MainetConstants.BLANK);
                else
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM14, dto[13].toString());
                if (dto[14] == null)
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM15, MainetConstants.BLANK);
                else
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM15, dto[14].toString());
                if (dto[15] == null)
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM16, MainetConstants.BLANK);
                else
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM16, dto[15].toString());
                if (dto[16] == null)
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM17, MainetConstants.BLANK);
                else
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM17, dto[16].toString());
                if (dto[17] == null)
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM18, MainetConstants.BLANK);
                else
                    map1.put(MainetConstants.CREDIT_NOTE_CSV.PARAM18, dto[17].toString());
                csvRowList.add(map1);
            }
        }
        Map<String, Object> item = new HashMap<>();
        item.put(MainetConstants.REQUIRED_PG_PARAM.ITEM, csvRowList);
        jo.put(MainetConstants.REQUIRED_PG_PARAM.I_TRAN_ID, String.valueOf(responseMap.get(MainetConstants.BankParam.TXN_ID)));
        jo.put(MainetConstants.REQUIRED_PG_PARAM.I_VENDOR, String.valueOf(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.VENDOR_ID)));
        jo.put(MainetConstants.REQUIRED_PG_PARAM.I_AMOUNT, responseMap.get(MainetConstants.REQUIRED_PG_PARAM.NET_AMT));
        jo.put(MainetConstants.REQUIRED_PG_PARAM.I_RECEIPT_NO, responseMap.get(MainetConstants.REQUIRED_PG_PARAM.RECEIPT_NO));
        jo.put(MainetConstants.REQUIRED_PG_PARAM.I_INDICATOR, MainetConstants.REQUIRED_PG_PARAM.PEOJECT_INDICATOR);
        jo.put(MainetConstants.REQUIRED_PG_PARAM.T_CSV, item);
        responseMap.put(MainetConstants.BankParam.HASH2, jo.toString());
        ApplicationSession session = ApplicationSession.getInstance();
        HttpEntity<String> requestEntity = null;
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));

        String encoded = Base64.getEncoder()
                .encodeToString((session.getMessage("aqua.credit.note.username") + MainetConstants.operator.COLON
                        + (session.getMessage("aqua.credit.note.passward"))).getBytes(StandardCharsets.UTF_8));
        headers.set(MainetConstants.PAYMENT_POSTING_API.AUTHORIZATION, "Basic " + encoded);

        RestTemplate restTemplate = new RestTemplate();
        URI serverURI = null;
        try {
            serverURI = new URI(session.getMessage("AQUA_CREDIT_NOTE_CSV_POSTING"));
        } catch (URISyntaxException e) {
            LOG.error("No URL Found For : AQUA_CREDIT_NOTE_CSV_POSTING :" + session.getMessage("AQUA_CREDIT_NOTE_CSV_POSTING"));
        }
        requestEntity = new HttpEntity<>(jo.toString(), headers);
        try {
        ResponseEntity<?> responseEntity1 = restTemplate.exchange(serverURI, HttpMethod.POST, requestEntity, Object.class);
        if ((responseEntity1 == null) || (responseEntity1.getStatusCode() != HttpStatus.OK)) {
            doReceiptReversal(responseMap);
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, MainetConstants.PAYU_STATUS.FAIL);
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ERR_STR, "Error occured While Posting data to SAP");
            responseMap.put(MainetConstants.BankParam.HASH, MainetConstants.REQUIRED_PG_PARAM.NA);
        } else {
            final LinkedHashMap<String, String> responseMap1 = (LinkedHashMap<String, String>) responseEntity1.getBody();
            ObjectMapper map = new ObjectMapper();
            try {
                responseMap.put(MainetConstants.BankParam.HASH, map.writeValueAsString(responseMap1));
            } catch (IOException e) {
                e.printStackTrace();
            }
            if (responseMap1.get(MainetConstants.REQUIRED_PG_PARAM.E_TRAN_ID) != null
                    && String.valueOf(responseMap.get(MainetConstants.BankParam.TXN_ID))
                            .equals(String.valueOf(responseMap1.get(MainetConstants.REQUIRED_PG_PARAM.E_TRAN_ID)))
                    && String.valueOf(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.VENDOR_ID))
                            .equals(String.valueOf(responseMap1.get(MainetConstants.REQUIRED_PG_PARAM.E_VENDOR)))
                    && String.valueOf(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.NET_AMT))
                            .equals(String.valueOf(responseMap1.get(MainetConstants.REQUIRED_PG_PARAM.E_AMOUNT)))) {
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.E_DOC_NO,responseMap1.get(MainetConstants.REQUIRED_PG_PARAM.E_DOC_NO));
            }
        }
        }catch(Exception e) {
            doReceiptReversal(responseMap);
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, MainetConstants.PAYU_STATUS.FAIL);
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ERR_STR, "Error occured While Posting data to SAP");
            responseMap.put(MainetConstants.BankParam.HASH, MainetConstants.REQUIRED_PG_PARAM.NA);
        }
        return responseMap;
    }

    @Override
    @Transactional
    public Map<String, String> authenticateOtpOfCreditNote(Map<String, String> responseMap) {
        final Long transId = Long.parseLong(responseMap.get(MainetConstants.BankParam.TXN_ID));
        PaymentTransactionMas paymentTransactionMas = paymentDAO.getOnlineTransactionMasByTrackId(transId);
        if (paymentTransactionMas != null) {
            if (paymentTransactionMas.getMobNoOTP().equals(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.MOBNO_OTP))
                    && paymentTransactionMas.getEmailIdOTP()
                            .equals(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.EMAIL_ID_OTP))) {

                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.AUTH_FLAG, MainetConstants.COMMON_STATUS.SUCCESS);
                ApplicationSession session = ApplicationSession.getInstance();
                JSONObject jo = new JSONObject();
                HttpEntity<String> requestEntity = null;
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));

                String encoded = Base64.getEncoder()
                        .encodeToString((session.getMessage("aqua.credit.note.username") + MainetConstants.operator.COLON
                                + (session.getMessage("aqua.credit.note.passward"))).getBytes(StandardCharsets.UTF_8));
                headers.set(MainetConstants.PAYMENT_POSTING_API.AUTHORIZATION, "Basic " + encoded);

                jo.put(MainetConstants.REQUIRED_PG_PARAM.I_TRAN_ID, responseMap.get(MainetConstants.BankParam.TXN_ID));
                jo.put(MainetConstants.REQUIRED_PG_PARAM.I_VENDOR, responseMap.get(MainetConstants.REQUIRED_PG_PARAM.VENDOR_ID));
                jo.put(MainetConstants.REQUIRED_PG_PARAM.I_INDICATOR, MainetConstants.REQUIRED_PG_PARAM.PEOJECT_INDICATOR);

                RestTemplate restTemplate = new RestTemplate();
                URI serverURI = null;
                try {
                    serverURI = new URI(session.getMessage("AQUA_CREDIT_NOTE_GET_BALANCE"));
                } catch (URISyntaxException e) {
                    LOG.error("No URL Found For AQUA_CREDIT_NOTE_GET_BALANCE :"
                            + session.getMessage("AQUA_CREDIT_NOTE_GET_BALANCE"));
                }
                requestEntity = new HttpEntity<>(jo.toString(), headers);
                ResponseEntity<?> responseEntity1 = restTemplate.exchange(serverURI, HttpMethod.POST, requestEntity,
                        Object.class);
                if ((responseEntity1 == null) || (responseEntity1.getStatusCode() != HttpStatus.OK)) {

                } else {
                    final LinkedHashMap<String, String> responseMap1 = (LinkedHashMap<String, String>) responseEntity1.getBody();
                    if (responseMap1.get(MainetConstants.REQUIRED_PG_PARAM.E_TRAN_ID) != null
                            && String.valueOf(responseMap.get(MainetConstants.BankParam.TXN_ID))
                                    .equals(String.valueOf(responseMap1.get(MainetConstants.REQUIRED_PG_PARAM.E_TRAN_ID)))) {
                        String creditBalAmnt = String.valueOf(responseMap1.get(MainetConstants.REQUIRED_PG_PARAM.E_AMOUNT));
                        if (MainetConstants.BLANK.equals(creditBalAmnt)) {
                            creditBalAmnt = MainetConstants.CommonConstants.ZERO;
                        }
                        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.BALANCE_AMNT, creditBalAmnt);
                        paymentTransactionMas.setUpdatedDate(new Date());
                        paymentTransactionMas.setCreditBalance(new BigDecimal(creditBalAmnt));
                        paymentTransactionMas = paymentDAO.updateOnlineTransactionMas(paymentTransactionMas);
                    } else {
                        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.BALANCE_AMNT, MainetConstants.CommonConstants.ZERO);
                    }
                }
            } else {
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.AUTH_FLAG, MainetConstants.COMMON_STATUS.FAILURE);
            }
        }
        return responseMap;
    }
    
    private void doReceiptReversal(Map<String, String> responseMap) {
        try {
            final Long transId = Long.valueOf(String.valueOf(responseMap.get(MainetConstants.BankParam.TXN_ID)));
            PaymentTransactionMas paymentTransactionMas = paymentDAO.getOnlineTransactionMasByTrackId(transId);
            Organisation org = new Organisation();
            org.setOrgid(paymentTransactionMas.getOrgId());

            List<TbServiceReceiptMasBean> receiptBeanList = new ArrayList<>();
            List<TbServiceReceiptMasEntity> receiptByDeptAndDateList = receiptRepository.getReceiptByTxnId(transId);

            for (TbServiceReceiptMasEntity ReceiptMasEntity : receiptByDeptAndDateList) {
                // To Avoid Compilation errors Index is used
                TbServiceReceiptMasBean receiptMasBean = new TbServiceReceiptMasBean();
                BeanUtils.copyProperties(ReceiptMasEntity, receiptMasBean);

                // Clubbing payment details Mode wise
                List<TbSrcptModesDetBean> receiptModeDetailList = new ArrayList<>();
                ReceiptMasEntity.getReceiptModeDetail().forEach(modeDet -> {
                    LookUp feeModeLookup = CommonMasterUtility.getNonHierarchicalLookUpObject(modeDet.getCpdFeemode(),
                            org);
                    // with one cheque no multiple entry in mode with billNo and amount as they knock off
                    Optional<TbSrcptModesDetBean> receiptMode = receiptModeDetailList.stream()
                            .filter(mode -> (mode.getCpdFeemode().equals(modeDet.getCpdFeemode())
                                    && (mode.getRdChequeddno() == null
                                            || mode.getRdChequeddno().equals(modeDet.getRdChequeddno()))))
                            .findFirst();
                    if (receiptMode.isPresent()) { // for already exist cheque
                        Double totalAmt = modeDet.getRdAmount().doubleValue() + receiptMode.get().getRdAmount().doubleValue();
                        receiptMode.get().setRdAmount(new BigDecimal(totalAmt));

                    } else {// for new cheque no
                        TbSrcptModesDetBean fee = new TbSrcptModesDetBean();
                        BeanUtils.copyProperties(modeDet, fee);
                        fee.setRdDrawnon(feeModeLookup.getLookUpDesc());
                        receiptModeDetailList.add(fee);
                    }

                });
                receiptMasBean.setMultiReceiptModeDetail(receiptModeDetailList);

                List<TbSrcptFeesDetBean> tbSrcptFeesDetBeanList = new ArrayList<>();
                List<TbSrcptFeesDetEntity> receiptFeeDetail = ReceiptMasEntity.getReceiptFeeDetail();
                for (TbSrcptFeesDetEntity tbSrcptFeesDetEntity : receiptFeeDetail) {
                    TbSrcptFeesDetBean tbSrcptFeesDetBean = new TbSrcptFeesDetBean();
                    BeanUtils.copyProperties(tbSrcptFeesDetEntity, tbSrcptFeesDetBean);
                    tbSrcptFeesDetBeanList.add(tbSrcptFeesDetBean);
                }
                receiptMasBean.setReceiptFeeDetail(tbSrcptFeesDetBeanList);

                receiptMasBean.setAdditionalRefNo(ReceiptMasEntity.getAdditionalRefNo());
                receiptMasBean.setRmRcptid(ReceiptMasEntity.getRmRcptid());
                receiptMasBean.setRmRcptno(ReceiptMasEntity.getRmRcptno());
                receiptMasBean.setRmAmount(ReceiptMasEntity.getRmAmount().toString());
                receiptMasBean.setRmDatetemp(UtilityService.convertDateToDDMMYYYY(ReceiptMasEntity.getRmDate()));
                receiptMasBean.getTbAcFieldMaster().setFieldId(ReceiptMasEntity.getFieldId());
                receiptMasBean.setRmReceivedfrom(ReceiptMasEntity.getRmReceivedfrom());
                String serviceShrtCode = responseMap.get(MainetConstants.REQUIRED_PG_PARAM.SERVICE_SHRT_CODE);
                if (MainetConstants.NewWaterServiceConstants.WSC.equals(serviceShrtCode)
                        || MainetConstants.NewWaterServiceConstants.WNC.equals(serviceShrtCode)
                        || MainetConstants.WaterServiceShortCode.SUPPLEMENTARY_BILL.equals(serviceShrtCode)
                        || MainetConstants.WaterServiceShortCode.OBJECTION_ON_BILL.equals(serviceShrtCode)
                        || MainetConstants.NewWaterServiceConstants.AUTODCR.equals(serviceShrtCode)
                        || MainetConstants.NoDuesCertificate.NO_DUE_CERTIFICATE_SERVICE.equals(serviceShrtCode)) {
                    receiptMasBean.setRecCategoryType(MainetConstants.SUPPLIMENTARY_BILL);
                } else {
                    receiptMasBean.setRecCategoryType(MainetConstants.AFTER_2001_RECEIPT);
                }
                receiptMasBean.setReceiptDelRemark("Credit Note SAP API is unresponsive");
                receiptBeanList.add(receiptMasBean);
            }
            for (TbServiceReceiptMasBean receiptMasBean : receiptBeanList) {
                billPaymentService.reverseBill(receiptMasBean, paymentTransactionMas.getOrgId(),
                        paymentTransactionMas.getUserId(), paymentTransactionMas.getLgIpMac(),
                        MainetConstants.Common_Constant.NO);
                iCommonReversalEntry.updateReceipt(receiptMasBean, paymentTransactionMas.getOrgId(), paymentTransactionMas.getUserId());
            }        

        } catch (Exception e) {
            LOG.error("Exception occured while reversing the receipt :" ,e);
        }
    }
}
