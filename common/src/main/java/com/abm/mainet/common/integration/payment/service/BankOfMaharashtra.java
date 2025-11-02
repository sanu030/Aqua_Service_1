package com.abm.mainet.common.integration.payment.service;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.json.JSONObject;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.DefaultUriTemplateHandler;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.payment.dto.PaymentRequestDTO;
import com.abm.mainet.common.integration.payment.entity.PaymentTransactionMas;
import com.abm.mainet.common.utility.ApplicationContextProvider;

public class BankOfMaharashtra implements PaymentStrategy {
    

    protected Logger LOG = Logger.getLogger(BankOfMaharashtra.class);

    // deprecated method as integration is changed
    @SuppressWarnings({ "unchecked", "unlikely-arg-type", "unused" })
    public PaymentRequestDTO generatePaymentRequest2(PaymentRequestDTO paymentRequestVO) throws FrameworkException {

        LOG.info("Start the genreatePaymentRequest() in MahaOnlinePayment class ");
        try {
            
            
            //AppID:1123118868a690552445e9f7f9113211;
            //Secret Key : 7ad8d1e1b276b5a4ea78730ff6266553010ca9e3

          /*  String appId = paymentRequestVO.getSchemeCode();
            String orderId = paymentRequestVO.getTxnid().toString();
            String orderAmount= paymentRequestVO.getDueAmt().toString();
            String orderCurrency = paymentRequestVO.getHash();
            String orderNote = paymentRequestVO.getBankRefNo();
            String customerName = paymentRequestVO.getApplicantName();
            String customerEmail = paymentRequestVO.getEmail();
            String customerPhone = paymentRequestVO.getMobNo();
            String returnUrl = paymentRequestVO.getSuccessUrl();
            String notifyUrl =paymentRequestVO.getPgUrl();
            String secretKey = paymentRequestVO.getKey();
            
            Map<String, String> postData = new HashMap<String, String>();
            postData.put("appId", appId);
            postData.put("orderId", orderId);
            postData.put("orderAmount", orderAmount);
            postData.put("orderCurrency", orderCurrency);
            postData.put("orderNote", orderNote);
            postData.put("customerName", customerName);
            postData.put("customerEmail", customerEmail);
            postData.put("customerPhone", customerPhone);
            postData.put("returnUrl",returnUrl);
            postData.put("notifyUrl", notifyUrl);
            String data = MainetConstants.BLANK;
            SortedSet<String> keys = new TreeSet<String>(postData.keySet());
            for (String key : keys) {
                data = data + key + postData.get(key);
            }
            Mac sha256_HMAC = Mac.getInstance("HmacSHA256");
            SecretKeySpec secret_key_spec = new SecretKeySpec(secretKey.getBytes(),"HmacSHA256");
            sha256_HMAC.init(secret_key_spec);
            String signature = Base64.getEncoder().encodeToString(sha256_HMAC.doFinal(data.getBytes()));*/
            
            
            

            if ((paymentRequestVO.getMerchantId() != null) && (paymentRequestVO.getKey() != null) && (paymentRequestVO.getPgUrl() != null)) {
                String validMobileNoRegex = "[0-9]{10}";
                if (StringUtils.isEmpty(paymentRequestVO.getMobNo()) && !Pattern.matches(validMobileNoRegex, paymentRequestVO.getMobNo())) {
                    paymentRequestVO.setMobNo("9999999999");
                }
                String validEmailIdRegex = "\\S+@\\S+\\.\\S+";
                if (StringUtils.isEmpty(paymentRequestVO.getEmail()) && !Pattern.matches(validEmailIdRegex, paymentRequestVO.getEmail().toString())) {
                    paymentRequestVO.setEmail("Dummy@gmail.com");
                }
                paymentRequestVO.setApplicantName(paymentRequestVO.getApplicantName().replaceAll("[\\-\\+\\.\\^:,]", MainetConstants.BLANK));
                
                
                JSONObject jo = new JSONObject();
                jo.put(MainetConstants.REQUIRED_PG_PARAM.ORDER_ID, paymentRequestVO.getTxnid().toString());
                jo.put(MainetConstants.REQUIRED_PG_PARAM.ORDER_AMOUNT, paymentRequestVO.getDueAmt());//To skip KYC validation at mcgm side
                jo.put(MainetConstants.REQUIRED_PG_PARAM.ORDER_CURRENCY, paymentRequestVO.getUdf8());
                jo.put(MainetConstants.REQUIRED_PG_PARAM.ORDER_NOTE, paymentRequestVO.getUdf5());
                
                
                Map<String, String> orderMeta = new HashMap<>();
                orderMeta.put(MainetConstants.REQUIRED_PG_PARAM.RETURN_URL, paymentRequestVO.getSuccessUrl());
                //orderMeta.put(MainetConstants.REQUIRED_PG_PARAM.NOTIFY_URL, paymentRequestVO.getFailUrl());
                jo.put(MainetConstants.REQUIRED_PG_PARAM.ORDER_META, orderMeta);
                
                Map<String, String> customerInfo = new HashMap<>();
                customerInfo.put(MainetConstants.REQUIRED_PG_PARAM.CUSTOMER_ID, paymentRequestVO.getApplicationId());
                customerInfo.put(MainetConstants.REQUIRED_PG_PARAM.CUSTOMER_EMAIL, paymentRequestVO.getEmail());
                customerInfo.put(MainetConstants.REQUIRED_PG_PARAM.CUSTOMER_PHONE, paymentRequestVO.getMobNo());
                customerInfo.put(MainetConstants.REQUIRED_PG_PARAM.CUSTOMER_NAME, paymentRequestVO.getApplicantName());
                jo.put(MainetConstants.REQUIRED_PG_PARAM.CUSTOMER_DETAILS, customerInfo);

                HttpEntity<String> requestEntity = null;
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
                headers.set(MainetConstants.REQUIRED_PG_PARAM.X_API_VERSION, paymentRequestVO.getUdf10());
                headers.set(MainetConstants.REQUIRED_PG_PARAM.X_CLIENT_ID, paymentRequestVO.getSchemeCode());
                headers.set(MainetConstants.REQUIRED_PG_PARAM.X_CLIENT_SECRET, paymentRequestVO.getKey());
                
                URI serverURI = null;
                try {
                    serverURI = new URI(paymentRequestVO.getPgUrl());
                } catch (URISyntaxException e) {
                    LOG.error("No URL Found For :" + paymentRequestVO.getPgUrl());
                }
                
                LOG.error("Json request is : " +jo.toString());
                LOG.error("Json request Header is : " +headers.toString());
                RestTemplate restTemplate = new RestTemplate();
                requestEntity = new HttpEntity<>(jo.toString(), headers);
                ResponseEntity<?> responseEntity = restTemplate.exchange(serverURI, HttpMethod.POST, requestEntity, Object.class);
                final LinkedHashMap<Long, Object> responseMap = (LinkedHashMap<Long, Object>) responseEntity.getBody();
                String responseStatus = responseMap.get(MainetConstants.REQUIRED_PG_PARAM.PAYMENT_LINK).toString();
                String orderToken = responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ORDER_TOKEN).toString();
                
                if (responseStatus != null) {
                    paymentRequestVO.setPayRequestMsg(responseStatus);
                    
                }  
                if (orderToken != null) {
                    paymentRequestVO.setHash(orderToken);
                }  

                paymentRequestVO.setPgName(MainetConstants.PG_SHORTNAME.BANK_OF_MAHARASHTRA);
                LOG.info("End  the genreatePaymentRequest() in Bank Of Maharashtra class");
            } else {
                LOG.error("Payment Required parameter are not fetch from tables");
                throw new FrameworkException("Payment Required parameter are not fetch from tables");
            }
        } catch (final Exception exception) {
            LOG.error("Exception occur  in  generatePaymentRequest Bank Of Maharashtra ...", exception);
            throw new FrameworkException("Exception occur in generatePaymentRequest in Bank Of Maharashtra ...",
                    exception);
        }
        return paymentRequestVO;
    }

    // deprecated method as integration is changed
    @SuppressWarnings({ "unchecked", "unlikely-arg-type" })
    public Map<String, String> generatePaymentResponse2(String responseString, Map<String, String> responseMap)
            throws FrameworkException {

        String invalidRequestFlag = MainetConstants.FlagN;
        String failureStatus = "";
        boolean paymentFlag = false;

        LOG.info("Start generatePaymentResponse of BOM ");
        if (responseString != null && responseMap.size() != 0) {

            try {
                if (null != responseMap.get(MainetConstants.REQUIRED_PG_PARAM.KEY)) {
                    JSONObject jo = new JSONObject();
                    String txnId = responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ORDER_ID);
                    HttpEntity<String> requestEntity = null;
                    HttpHeaders headers = new HttpHeaders();
                    headers.setContentType(MediaType.APPLICATION_JSON);
                    headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
                    headers.set(MainetConstants.REQUIRED_PG_PARAM.X_API_VERSION, responseMap.get(MainetConstants.BankParam.API_VERSION));
                    headers.set(MainetConstants.REQUIRED_PG_PARAM.X_CLIENT_ID, responseMap.get(MainetConstants.BankParam.SCHEME_CODE));
                    headers.set(MainetConstants.REQUIRED_PG_PARAM.X_CLIENT_SECRET, responseMap.get(MainetConstants.REQUIRED_PG_PARAM.KEY));
                    
                    
                    URI serverURI = null;
                    DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
                    Map<String, String> requestParam = new HashMap<>();
                    requestParam.put(MainetConstants.REQUIRED_PG_PARAM.ORDER_ID, txnId);
                    LOG.error("Json request is : " +jo.toString());
                    LOG.error("Json request Header is : " +headers.toString());
                    RestTemplate restTemplate = new RestTemplate();
                    serverURI= dd.expand(responseMap.get(MainetConstants.BankParam.VERIFICATION_URL), requestParam);
                    requestEntity = new HttpEntity<>(jo.toString(), headers);
                    ResponseEntity<?> responseEntity1 = restTemplate.exchange(serverURI, HttpMethod.GET, requestEntity, Object.class);
                    final LinkedHashMap<Long, Object> detailsMap = (LinkedHashMap<Long, Object>) responseEntity1.getBody();
                    if (!detailsMap.isEmpty()) {
                   
                    dd = new DefaultUriTemplateHandler();
                    serverURI= dd.expand(responseMap.get(MainetConstants.BankParam.PAYMENT_VERIFICATION_URL), requestParam);

                    LOG.error("Json request is : " + jo.toString());
                    LOG.error("Json request Header is : " + headers.toString());
                    restTemplate = new RestTemplate();
                    requestEntity = new HttpEntity<>(jo.toString(), headers);
                    ResponseEntity<?> responseEntity = restTemplate.exchange(serverURI, HttpMethod.GET, requestEntity, Object.class);
                    final List<LinkedHashMap<Long, Object>> mapList = ((List<LinkedHashMap<Long, Object>>) responseEntity.getBody());
                    
                    String orderStatus = detailsMap.get(MainetConstants.REQUIRED_PG_PARAM.ORDER_STATUS).toString();
                    
                    if(MainetConstants.PAYU_STATUS.PAID.equals(orderStatus)) {
                    for(LinkedHashMap<Long, Object> map : mapList) {
                       if(MainetConstants.AccountBillEntry.SUCCESS.equals(map.get(MainetConstants.REQUIRED_PG_PARAM.PAYMENT_STATUS).toString()) && txnId.equals(map.get(MainetConstants.REQUIRED_PG_PARAM.ORDER_ID).toString())){
                           responseMap.put(MainetConstants.REQUIRED_PG_PARAM.NET_AMT,map.get(MainetConstants.REQUIRED_PG_PARAM.PAY_AMOUNT).toString());
                           responseMap.put(MainetConstants.REQUIRED_PG_PARAM.AMT,map.get(MainetConstants.REQUIRED_PG_PARAM.PAY_AMOUNT).toString());
                           responseMap.put(MainetConstants.REQUIRED_PG_PARAM.BNK_REF_NO,map.get(MainetConstants.REQUIRED_PG_PARAM.BANK_REFERENCE).toString());
                           responseMap.put(MainetConstants.REQUIRED_PG_PARAM.TRANS_ID, map.get(MainetConstants.REQUIRED_PG_PARAM.BANK_REFERENCE).toString());
                           responseMap.put(MainetConstants.REQUIRED_PG_PARAM.TRACK_ID,map.get(MainetConstants.REQUIRED_PG_PARAM.ORDER_ID).toString());
                           responseMap.put(MainetConstants.REQUIRED_PG_PARAM.BANK_PAYMENT_ID, map.get(MainetConstants.REQUIRED_PG_PARAM.BANK_PAYMENT_ID).toString());
                           responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, MainetConstants.PAYU_STATUS.SUCCESS);
                           responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ERR_STR,map.get(MainetConstants.REQUIRED_PG_PARAM.PAYMENT_MESSAGE).toString());
                           responseMap.put(MainetConstants.REQUIRED_PG_PARAM.PAYDATE,map.get(MainetConstants.REQUIRED_PG_PARAM.PAYMENT_TIME).toString());
                           responseMap.put(MainetConstants.REQUIRED_PG_PARAM.MODE,map.get(MainetConstants.REQUIRED_PG_PARAM.PAYMENT_GROUP).toString());
                           paymentFlag = true;
                           break;                           
                       }else {
                           failureStatus= map.get(MainetConstants.REQUIRED_PG_PARAM.PAYMENT_STATUS).toString();
                           responseMap.put(MainetConstants.REQUIRED_PG_PARAM.TRANS_ID, map.get(MainetConstants.REQUIRED_PG_PARAM.BANK_REFERENCE).toString());
                           responseMap.put(MainetConstants.REQUIRED_PG_PARAM.TRACK_ID, txnId);
                       }
                    }                
                    }else {
                        if(!mapList.isEmpty()) {
                            LinkedHashMap<Long, Object> map = mapList.get(0);
                            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.NET_AMT,map.get(MainetConstants.REQUIRED_PG_PARAM.PAY_AMOUNT).toString());
                            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.AMT,map.get(MainetConstants.REQUIRED_PG_PARAM.PAY_AMOUNT).toString());
                            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.BNK_REF_NO,map.get(MainetConstants.REQUIRED_PG_PARAM.BANK_REFERENCE).toString());
                            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.TRANS_ID, map.get(MainetConstants.REQUIRED_PG_PARAM.BANK_REFERENCE).toString());
                            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.TRACK_ID,map.get(MainetConstants.REQUIRED_PG_PARAM.ORDER_ID).toString());
                            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.BANK_PAYMENT_ID, map.get(MainetConstants.REQUIRED_PG_PARAM.BANK_PAYMENT_ID).toString());
                            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, MainetConstants.PAYU_STATUS.FAIL);
                            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ERR_STR,map.get(MainetConstants.REQUIRED_PG_PARAM.PAYMENT_MESSAGE).toString());
                            failureStatus= map.get(MainetConstants.REQUIRED_PG_PARAM.PAYMENT_STATUS).toString();
                        }
                    }
                    
                    responseMap.put(MainetConstants.BankParam.UDF5, detailsMap.get(MainetConstants.REQUIRED_PG_PARAM.ORDER_NOTE).toString());
                    responseMap.put(MainetConstants.BankParam.HASH,responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ORDER_TOKEN).toString());
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.PAY_SRC, MainetConstants.PG_SHORTNAME.BANK_OF_MAHARASHTRA);

                    if (!paymentFlag) {
                        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, MainetConstants.PAYU_STATUS.FAIL);

                    }


                    Long postOrderTransId = Long.valueOf(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.TRACK_ID));
                    PaymentTransactionMas paymentTran = ApplicationContextProvider.getApplicationContext()
                            .getBean(PaymentService.class).getPaymentMasterByTxnId(postOrderTransId);

                    if (postOrderTransId != null) {
                        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ORDER_ID, responseMap.get(MainetConstants.REQUIRED_PG_PARAM.TRACK_ID));
                        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ORGID, paymentTran.getOrgId().toString());
                        // Reference Number is CS ID
                        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.REFERENCE_ID, paymentTran.getReferenceId().toString());
                        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.LG_IP_MAC, paymentTran.getLgIpMac());
                        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.SESSION_AMT, paymentTran.getSendAmount().toString());
                        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.OWNER_NAME, paymentTran.getSendFirstname());
                        if("9999999999".equals(paymentTran.getSendPhone())) {//removing mandatory email-Id and phone no inserted while making payment in request
                            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.PHONE_NO, MainetConstants.BLANK);
                        }else {
                            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.PHONE_NO, paymentTran.getSendPhone());
                        }
                        if("Dummy@gmail.com".equals(paymentTran.getSendEmail())) {
                            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.EMAIL, MainetConstants.BLANK);
                        }else {
                            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.EMAIL, paymentTran.getSendEmail());
                        }
                        if (!MainetConstants.PAYMENT_STATUS.PENDING.equals(paymentTran.getRecvStatus())) {
                            // To fail the usecase for invalid Transaction
                            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, MainetConstants.PAYU_STATUS.FAIL);
                            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ERR_STR, "Duplicate Order Request " + responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ORDER_ID)
                                    + ", response is already present in the Aqua System");
                            invalidRequestFlag = MainetConstants.FlagY;
                            LOG.error(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ERR_STR));
                        }

                    } else {
                        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, MainetConstants.PAYU_STATUS.FAIL);
                        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ERR_STR, "Order Number Not Initiated by Aqua System.");
                        invalidRequestFlag = MainetConstants.FlagY;
                        LOG.error("Session Parameters mismatched with Payment Gatway Parameters");
                    }
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.INVALID_REQ_FLAG, invalidRequestFlag);

                    if (invalidRequestFlag.equals(MainetConstants.FlagN) && MainetConstants.COMMON_STATUS.FAIL
                            .equalsIgnoreCase(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.STATUS))) {
                        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ERR_STR,   "Bank of maharashtra Response is :" + failureStatus);
                    }

                    LOG.info("End  the generatePaymentResponse() in Bank Of Maharashtra class");
                } else {
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, MainetConstants.PAYU_STATUS.FAIL);
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ERR_STR, "Invalid Order Number");
                    invalidRequestFlag = MainetConstants.FlagY;
                    LOG.error("Session Parameters mismatched with Payment Gatway Parameters");
                }
                }
            } catch (Exception exp) {
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, MainetConstants.PAYU_STATUS.FAIL);
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.INVALID_REQ_FLAG, MainetConstants.FlagY);
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ERR_STR,  "Technical Error while decryption of the bank response");
                LOG.error("Technical Error while decryption of the bank response" + exp);
                return responseMap;
            }
        

           
        }

        return responseMap;
    }

    @Override
    public PaymentRequestDTO generatePaymentRequest(final PaymentRequestDTO requestDTO) throws FrameworkException {
        LOG.info("Start the genreatePaymentRequest() in TechProcessPayment class ");
        try {
            if (requestDTO.getServiceName() == null) {
                requestDTO.setServiceName("Water Bill Payment");

            }
            if ((requestDTO.getMerchantId() != null) && (requestDTO.getKey() != null) && (requestDTO.getPgUrl() != null)) {
                String validMobileNoRegex = "[0-9]{10}";
                if (StringUtils.isEmpty(requestDTO.getMobNo()) && !Pattern.matches(validMobileNoRegex, requestDTO.getMobNo())) {
                    requestDTO.setMobNo("9999999999");
                }
                String validEmailIdRegex = "\\S+@\\S+\\.\\S+";
                if (StringUtils.isEmpty(requestDTO.getEmail()) && !Pattern.matches(validEmailIdRegex, requestDTO.getEmail().toString())) {
                    requestDTO.setEmail("Dummy@gmail.com");
                }
                requestDTO.setApplicantName(requestDTO.getApplicantName().replaceAll("[\\-\\+\\.\\^:,]", MainetConstants.BLANK));
            }
            requestDTO.setHash(generateHash(requestDTO));

            LOG.info("In Hashoutput() -------------> " + requestDTO.getHash());
            String reqString = MainetConstants.REQUIRED_PG_PARAM.KEY + MainetConstants.operator.ASSIGN
                    + requestDTO.getKey() + MainetConstants.operator.AMPERSENT
                    + MainetConstants.REQUIRED_PG_PARAM.TRACK_ID + MainetConstants.operator.ASSIGN
                    + requestDTO.getTxnid() + MainetConstants.operator.AMPERSENT
                    + MainetConstants.REQUIRED_PG_PARAM.AMT + MainetConstants.operator.ASSIGN
                    + requestDTO.getDueAmt() + MainetConstants.operator.AMPERSENT
                    + MainetConstants.REQUIRED_PG_PARAM.SERVICE_INFO + MainetConstants.operator.ASSIGN
                    + requestDTO.getProduction() + MainetConstants.operator.AMPERSENT
                    + MainetConstants.BankParam.FNAME + MainetConstants.operator.ASSIGN
                    + URLEncoder.encode(requestDTO.getApplicantName(), "UTF-8")  + MainetConstants.operator.AMPERSENT
                    + MainetConstants.BankParam.PHONE + MainetConstants.operator.ASSIGN
                    + requestDTO.getMobNo() + MainetConstants.operator.AMPERSENT + MainetConstants.BankParam.EMAIL
                    + MainetConstants.operator.ASSIGN + URLEncoder.encode(requestDTO.getEmail(), "UTF-8")
                    + MainetConstants.operator.AMPERSENT + MainetConstants.BankParam.SURL
                    + MainetConstants.operator.ASSIGN + URLEncoder.encode(requestDTO.getSuccessUrl(), "UTF-8") 
                    + MainetConstants.operator.AMPERSENT + MainetConstants.BankParam.FURL
                    + MainetConstants.operator.ASSIGN + URLEncoder.encode(requestDTO.getFailUrl(), "UTF-8")
                    + MainetConstants.operator.AMPERSENT + MainetConstants.BankParam.HASH
                    + MainetConstants.operator.ASSIGN + requestDTO.getHash()
                    + MainetConstants.operator.AMPERSENT + MainetConstants.BankParam.UDF1
                    + MainetConstants.operator.ASSIGN + requestDTO.getUdf1()
                    + MainetConstants.operator.AMPERSENT + MainetConstants.BankParam.UDF2
                    + MainetConstants.operator.ASSIGN + requestDTO.getUdf2()
                    + MainetConstants.operator.AMPERSENT + MainetConstants.BankParam.UDF3
                    + MainetConstants.operator.ASSIGN + requestDTO.getUdf3()
                    + MainetConstants.operator.AMPERSENT + MainetConstants.BankParam.UDF4
                    + MainetConstants.operator.ASSIGN + requestDTO.getUdf4()
                    + MainetConstants.operator.AMPERSENT + MainetConstants.BankParam.UDF5
                    + MainetConstants.operator.ASSIGN + requestDTO.getUdf5()
                    + MainetConstants.operator.AMPERSENT + MainetConstants.BankParam.UDF6
                    + MainetConstants.operator.ASSIGN + requestDTO.getUdf6()
                    + MainetConstants.operator.AMPERSENT + MainetConstants.BankParam.UDF7
                    + MainetConstants.operator.ASSIGN + requestDTO.getUdf7();
            reqString= reqString.replaceAll(MainetConstants.PgSource.NULL, MainetConstants.BLANK);
            LOG.info("RequestBody Easybuzz :- " + reqString);
            try {
                String encResponse = executePost(requestDTO.getPgUrl() + "payment/initiateLink", reqString, 5000);
                LOG.info("ResponseBody Easybuzz :- " + encResponse);
                encResponse = encResponse.substring(1, encResponse.length() - 1).replace("\"", "");
                Map<String, String> myMap = new HashMap<String, String>();
                String[] pairs = encResponse.split(",");
                for (int i = 0; i < pairs.length; i++) {
                    String pair = pairs[i];
                    String[] keyValue = pair.split(":");
                    myMap.put(keyValue[0].trim(), (keyValue[1]).trim());
                }
                if (myMap.get("status").equals("1")) {
                    String finalUrl = requestDTO.getPgUrl() + "pay/" + myMap.get("data");
                    LOG.info("Final URL Easybuzz :- " + finalUrl);
                    requestDTO.setPgUrl(finalUrl);
                }
            } catch (NumberFormatException e) {
                LOG.error("Exception Easybuzz :- " + e);
            } catch (Exception e) {
                LOG.error("Exception Easybuzz :- " + e);
            }

            return requestDTO;

        } catch (final Exception exception) {
            LOG.error(" Exception occur in genreatePaymentRequest in PayuPayment", exception);
            throw new FrameworkException("Exception occur in genreatePaymentRequest ...", exception);
        }
    }

    private String generateHash(final PaymentRequestDTO requestDTO) throws FrameworkException, UnsupportedEncodingException {
        requestDTO.setDueAmt(new BigDecimal(String.format("%.1f", requestDTO.getDueAmt())));
        String hashSequence = "$key$|$txnid$|$amount$|$productinfo$|$firstname$|$email$|$udf1$|$udf2$|$udf3$|$udf4$|$udf5$|$udf6$|$udf7$|$udf8$|$udf9$|$udf10$|";
        String hashInput = requestDTO.getKey() + MainetConstants.operator.ORR + requestDTO.getTxnid()
                + MainetConstants.operator.ORR + requestDTO.getDueAmt() + MainetConstants.operator.ORR
                + requestDTO.getProduction() + MainetConstants.operator.ORR + requestDTO.getApplicantName()
                + MainetConstants.operator.ORR + requestDTO.getEmail() + MainetConstants.operator.ORR
                + requestDTO.getUdf1() + MainetConstants.operator.ORR + requestDTO.getUdf2()
                + MainetConstants.operator.ORR + requestDTO.getUdf3() + MainetConstants.operator.ORR
                + requestDTO.getUdf4() + MainetConstants.operator.ORR + requestDTO.getUdf5()
                + MainetConstants.operator.ORR + requestDTO.getUdf6() + MainetConstants.operator.ORR + requestDTO.getUdf7()
                + MainetConstants.operator.ORR
                + MainetConstants.operator.ORR + MainetConstants.operator.ORR + MainetConstants.operator.ORR
                + requestDTO.getSalt();
        hashInput= hashInput.replaceAll(MainetConstants.PgSource.NULL, MainetConstants.BLANK);
        LOG.info("In HashInput() -------------> " + hashInput);
        String hash = getHashValue("SHA-512", hashInput);
        return hash;
    }
    

    private String getHashValue(final String type, final String str) {
        final byte[] hashseq = str.getBytes();
        final StringBuffer hexString = new StringBuffer();
        try {
            final MessageDigest algorithm = MessageDigest.getInstance(type);
            algorithm.reset();
            algorithm.update(hashseq);
            final byte messageDigest[] = algorithm.digest();
            for (final byte element : messageDigest) {
                final String hex = Integer.toHexString(0xFF & element);
                if (hex.length() == 1) {
                    hexString.append("0");
                }
                hexString.append(hex);
            }
        } catch (final NoSuchAlgorithmException e) {
            throw new FrameworkException("Problem with generation of hash string!", e);
        }
        return hexString.toString();
    }

    public String executePost(final String targetURL, final String urlParameters, final int timeout) throws Exception {
        HttpURLConnection connection = null;
        String resStr = null;
        try {
            final URL url = new URL(targetURL);
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            connection.setRequestProperty("Content-Length",
                    new StringBuilder().append(Integer.toString(urlParameters.getBytes().length)).toString());
            connection.setRequestProperty("Content-Language", "en-US");
            connection.setUseCaches(false);
            connection.setDoInput(true);
            connection.setDoOutput(true);
            connection.setConnectTimeout(timeout);
            connection.setReadTimeout(timeout);
            final DataOutputStream wr = new DataOutputStream(connection.getOutputStream());
            wr.writeBytes(urlParameters);
            wr.flush();
            wr.close();
            final InputStream is = connection.getInputStream();
            final BufferedReader rd = new BufferedReader(new InputStreamReader(is));
            final StringBuffer response = new StringBuffer();
            String line;
            while ((line = rd.readLine()) != null) {
                response.append(line);
                response.append('\r');
            }
            rd.close();
            resStr = response.toString();
            if (resStr != null) {
                return resStr.trim();
            }
            return null;
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.payment.service.PaymentStrategy#generatePaymentResponse(java. lang.String, java.util.Map)
     */

    @Override
    public Map<String, String> generatePaymentResponse(final String responseString,
            final Map<String, String> responseMap) throws FrameworkException {
        if (responseMap.get(MainetConstants.REQUIRED_PG_PARAM.STATUS)
                .equalsIgnoreCase(MainetConstants.PAYU_STATUS.SUCCESS)
                || responseMap.get(MainetConstants.REQUIRED_PG_PARAM.FIELD9)
                        .equalsIgnoreCase(MainetConstants.PAYU_STATUS.SUCCESS)) {
            LOG.info("Start the genreatePaymentRequest() in TechProcessPayment class ");
            try {
                String amount = responseMap.get(MainetConstants.BankParam.AMT);
                String hashInput = responseMap.get(MainetConstants.REQUIRED_PG_PARAM.KEY) + MainetConstants.operator.ORR +
                        responseMap.get(MainetConstants.REQUIRED_PG_PARAM.TRACK_ID) + MainetConstants.operator.ORR +
                        amount + MainetConstants.operator.ORR +
                        responseMap.get(MainetConstants.REQUIRED_PG_PARAM.EMAIL) + MainetConstants.operator.ORR +
                        responseMap.get(MainetConstants.REQUIRED_PG_PARAM.PHONE_NO) + MainetConstants.operator.ORR +
                        responseMap.get(MainetConstants.BankParam.SALT);

                LOG.info("In Verification HashInput() -------------> " + hashInput);
                String hash = getHashValue("SHA-512", hashInput);

                LOG.info("In Hashoutput() -------------> " + hash);
                String reqString = MainetConstants.REQUIRED_PG_PARAM.TRACK_ID + MainetConstants.operator.ASSIGN
                        + responseMap.get(MainetConstants.REQUIRED_PG_PARAM.TRACK_ID) + MainetConstants.operator.AMPERSENT
                        + MainetConstants.REQUIRED_PG_PARAM.KEY + MainetConstants.operator.ASSIGN
                        + responseMap.get(MainetConstants.REQUIRED_PG_PARAM.KEY) + MainetConstants.operator.AMPERSENT
                        + MainetConstants.REQUIRED_PG_PARAM.AMT + MainetConstants.operator.ASSIGN
                        + amount + MainetConstants.operator.AMPERSENT
                        + MainetConstants.REQUIRED_PG_PARAM.EMAIL + MainetConstants.operator.ASSIGN
                        + URLEncoder.encode(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.EMAIL), "UTF-8")
                        + MainetConstants.operator.AMPERSENT
                        + MainetConstants.BankParam.PHONE + MainetConstants.operator.ASSIGN
                        + URLEncoder.encode(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.PHONE_NO), "UTF-8")
                        + MainetConstants.operator.AMPERSENT + MainetConstants.BankParam.HASH
                        + MainetConstants.operator.ASSIGN + hash;
                reqString = reqString.replaceAll(MainetConstants.PgSource.NULL, MainetConstants.BLANK);
                
                Long postOrderTransId = Long.valueOf(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.TRACK_ID));
                PaymentTransactionMas paymentTran = ApplicationContextProvider.getApplicationContext()
                                .getBean(PaymentService.class).getPaymentMasterByTxnId(postOrderTransId);

                if (postOrderTransId != null) {
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ORGID, paymentTran.getOrgId().toString());
                // Reference Number is CS ID
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.REFERENCE_ID, paymentTran.getReferenceId().toString());
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.LG_IP_MAC, paymentTran.getLgIpMac());
                }
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ORDER_ID, responseMap.get(MainetConstants.REQUIRED_PG_PARAM.TRACK_ID));
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.PAY_SRC,MainetConstants.PG_SHORTNAME.BANK_OF_MAHARASHTRA);
                
                LOG.info("Verification RequestBody Easybuzz :- " + reqString);
                try {
                    String encResponse = executePost(responseMap.get(MainetConstants.BankParam.PAYMENT_VERIFICATION_URL),
                            reqString, 5000);
                    LOG.info("Verification ResponseBody Easybuzz :- " + encResponse);
                    JSONObject jsonObject = new JSONObject(encResponse);
                    if (jsonObject.get("status").equals("true")) {
                        JSONObject jsonObject1 = (JSONObject) jsonObject.get("msg");
                        if (jsonObject1.get("status").equals("success")) {
                            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, jsonObject1.get("status").toString());
                        }
                    }

                } catch (NumberFormatException e) {
                    LOG.error("Exception Easybuzz :- " + e);
                } catch (Exception e) {
                    LOG.error("Exception Easybuzz :- " + e);
                }
                return responseMap;
            } catch (final Exception exception) {
                LOG.error(" Exception occur in genreatePaymentRequest in PayuPayment", exception);
                throw new FrameworkException("Exception occur in genreatePaymentRequest ...", exception);
            }
        }
        return responseMap;
    }
}
