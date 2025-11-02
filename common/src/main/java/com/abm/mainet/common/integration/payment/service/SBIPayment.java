package com.abm.mainet.common.integration.payment.service;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.stereotype.Service;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.payment.dto.PaymentRequestDTO;
import com.abm.mainet.common.integration.payment.entity.PaymentTransactionMas;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.ApplicationSession;
import com.toml.dp.util.AES128Bit;

@Service
public class SBIPayment  implements PaymentStrategy {
	
	protected Logger LOG = Logger.getLogger(SBIPayment.class);
    
	@Override
	public PaymentRequestDTO generatePaymentRequest(PaymentRequestDTO payURequestDTO) throws FrameworkException {

		LOG.info("Start of generatePaymentRequest in SBI Payment Class");

		try {
			if (payURequestDTO.getMerchantId() != null && payURequestDTO.getKey() != null) {
				UUID customerId = UUID.randomUUID();
				String seperator = "|";
				String otherDetails = payURequestDTO.getApplicantName() + "~" + payURequestDTO.getMobNo() + "~"
						+ payURequestDTO.getEmail() + "~" + payURequestDTO.getUdf1() + "~" + payURequestDTO.getUdf2()
						+ "~" + payURequestDTO.getUdf3() + "~" + payURequestDTO.getUdf5() + "~"
						+ payURequestDTO.getUdf6() + "~" + payURequestDTO.getUdf7() + "~" + payURequestDTO.getTxnid()
						+ "~" + payURequestDTO.getMerchantId() + "~" + payURequestDTO.getUdf4();

				StringBuilder reqParam = new StringBuilder();
				reqParam.append(payURequestDTO.getMerchantId()).append(seperator);
				reqParam.append(payURequestDTO.getRequestType()).append(seperator);
				reqParam.append(MainetConstants.PG_REQUEST_PROPERTY.MERCHANT_COUNTRY).append(seperator);
				reqParam.append(MainetConstants.PG_REQUEST_PROPERTY.CRN).append(seperator);
				reqParam.append(payURequestDTO.getDueAmt()).append(seperator);
				reqParam.append(otherDetails).append(seperator);
				reqParam.append(payURequestDTO.getSuccessUrl()).append(seperator);
				reqParam.append(payURequestDTO.getFailUrl()).append(seperator);
				reqParam.append(payURequestDTO.getSchemeCode()).append(seperator);
				reqParam.append(MainetConstants.PG_REQUEST_PROPERTY.MCGM + payURequestDTO.getTxnid()).append(seperator);
				reqParam.append(customerId).append(seperator);
				reqParam.append(MainetConstants.PG_REQUEST_PROPERTY.PAYMODE).append(seperator);
				reqParam.append(MainetConstants.PG_REQUEST_PROPERTY.ACCES_MEDIUM_TXN_SOURCE).append(seperator);
				reqParam.append(MainetConstants.PG_REQUEST_PROPERTY.ACCES_MEDIUM_TXN_SOURCE);

				String encryTrans = AES128Bit.encrypt(reqParam.toString(), payURequestDTO.getKey());
				LOG.info("Request parameters of SBI:: " + reqParam.toString());
				if (encryTrans != null && !encryTrans.isEmpty()) {
					encryTrans = encryTrans.replaceAll("\n", "");
					payURequestDTO.setHash(encryTrans);
					payURequestDTO.setPayRequestMsg(encryTrans);
					LOG.info("Encripted SBI======= :: " + encryTrans);

					LOG.info("Single Encrypted request String" + encryTrans);
				} else {
					LOG.error("SBI Encrption jar are not working properly");
					throw new FrameworkException("SBI Encrption jar are not working properly");
				}

				LOG.info("End the genreatePaymentRequest() in SBIPayment class");

			} else {
				LOG.error("Key and merchantID  are not found -----");
				throw new FrameworkException("Payment Required parameter are not fetch from tables");
			}
		} catch (Exception exception) {
			LOG.error(" Exception occur in genreatePaymentRequest in SBIPayment", exception);
			throw new FrameworkException("Exception occur in genreatePaymentRequest ...", exception);
		}
		return payURequestDTO;
	}

	@Override
	public Map<String, String> generatePaymentResponse(String responseString, Map<String, String> responseMap)
			throws FrameworkException {

		String invalidRequestFlag = "N";
		String decryptResponse = "";

		LOG.info("Start generatePaymentResponse of SBI ");
		if (responseString != null && responseMap.size() != 0) {

			try {
				if (null != responseMap.get(MainetConstants.REQUIRED_PG_PARAM.KEY))
					decryptResponse = AES128Bit.decrypt(responseString, responseMap.get(MainetConstants.REQUIRED_PG_PARAM.KEY));
			} catch (Exception exp) {
				responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, MainetConstants.PAYU_STATUS.FAIL);
				responseMap.put(MainetConstants.REQUIRED_PG_PARAM.INVALID_REQ_FLAG, "Y");
				responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ERR_STR, "Technical Error while decryption of the bank response");
				LOG.error("Technical Error while decryption of the bank response" + exp);
				return responseMap;
			}
			try {
				if (decryptResponse != null) {

					LOG.info("Decrypted Response of SBI :: " + decryptResponse);
					List<String> resString = Arrays.asList(decryptResponse.split("\\|"));

					if (resString.size() != 0) {
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.TRANS_ID, resString.get(1));
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.AMT, resString.get(3));
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.NET_AMT, resString.get(3));
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.CURRENCYNAME, resString.get(4));
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.MODE, resString.get(5));
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.MSG, resString.get(7));
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.BANKID, resString.get(8));
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.BNK_REF_NO, resString.get(9));
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.PAYDATE, resString.get(10));
						responseMap.put(MainetConstants.BankParam.HASH, responseString);
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.PAY_SRC, MainetConstants.PG_SHORTNAME.SBIEPAY);

						String otherDetails[] = resString.get(6).split("\\~");

						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.OWNER_NAME, otherDetails[0]);
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.PHONE_NO, otherDetails[1]);
						responseMap.put(MainetConstants.BankParam.EMAIL, otherDetails[2]);
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.UDF1, otherDetails[3]);
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.UDF2, otherDetails[4]);
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.UDF3, otherDetails[5]);
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.UDF5, otherDetails[6]);
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.UDF6, otherDetails[7]);
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.UDF7, otherDetails[8]);
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.TRACK_ID, otherDetails[9]);

						if (MainetConstants.PAYU_STATUS.SUCCESS.equalsIgnoreCase(resString.get(2))) {
							responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, MainetConstants.PAYU_STATUS.SUCCESS);
							responseMap.put(MainetConstants.REQUIRED_PG_PARAM.FIELD9, MainetConstants.PAYU_STATUS.SUCCESS.toUpperCase());
						} else {
							responseMap.put(MainetConstants.REQUIRED_PG_PARAM.FIELD9, MainetConstants.PAYU_STATUS.FAIL);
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

							if (!MainetConstants.PAYMENT_STATUS.PENDING.equals(paymentTran.getRecvStatus())) {
								// To fail the usecase for invalid Transaction
								responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, MainetConstants.PAYU_STATUS.FAIL);
								responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ERR_STR, "Duplicate Order Request "
												+ responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ORDER_ID)
												+ ", response is already present in the Aqua System");
								invalidRequestFlag = "Y";
								LOG.error(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ERR_STR));
							}

						} else {
							responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, MainetConstants.PAYU_STATUS.FAIL);
							responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ERR_STR, "Order Number Not Initiated by Aqua System.");
							invalidRequestFlag = "Y";
							LOG.error("Session Parameters mismatched with Payment Gatway Parameters");
						}
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.INVALID_REQ_FLAG, invalidRequestFlag);

						if (invalidRequestFlag.equals("N") && MainetConstants.COMMON_STATUS.FAIL
								.equalsIgnoreCase(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.STATUS))) {
							responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ERR_STR, "Sbi Bank Response is :" + resString.get(2));
						}
					} else {
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, MainetConstants.PAYU_STATUS.FAIL);
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.INVALID_REQ_FLAG, "Y");
						responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ERR_STR, "SBI's Response string is empty.");
						LOG.error("Post Decryption: SBI's Response string is empty.");
						return responseMap;
					}
				} else {
					responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, MainetConstants.PAYU_STATUS.FAIL);
					responseMap.put(MainetConstants.REQUIRED_PG_PARAM.INVALID_REQ_FLAG, "Y");
					responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ERR_STR, "SBI's Response string is empty.");
					LOG.error("After Decryption: SBI's Response Encryption string is empty.");
					return responseMap;
				}
			} catch (Exception exp) {
				responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, MainetConstants.PAYU_STATUS.FAIL);
				responseMap.put(MainetConstants.REQUIRED_PG_PARAM.INVALID_REQ_FLAG, "Y");
				responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ERR_STR, "Technical Error while SBI Payment Process");
				LOG.error("Technical Error while SBI Payment Process." + exp);
				return responseMap;
			}
		} else {
			responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, MainetConstants.PAYU_STATUS.FAIL);
			responseMap.put(MainetConstants.REQUIRED_PG_PARAM.INVALID_REQ_FLAG, "Y");
			responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ERR_STR, "SBI's Response string is empty.");
			LOG.error("Before Decryption: SBI's Response Encryption string is empty..");
			throw new FrameworkException("SBI's Response Encryption string is empty.");
		}
		return responseMap;
	}

	private boolean doubleVerification(String responseString, Map<String, String> responseMap) {
		boolean doubleVerFlag = false;
		String doubleVerficationUrl = "";
		StringBuilder requestParams = new StringBuilder();
		String merchantId = new String();
		StringBuilder queryRequest = null;
		if (responseString != null && responseMap.size() != 0) {
			if (responseString != null) {
				List<String> firstResString = Arrays.asList(responseString.split("\\|"));
				if (firstResString.size() != 0) {
					doubleVerficationUrl = ApplicationSession.getInstance().getMessage("double.verfication.url");
					String otherDetails[] = firstResString.get(6).split("\\~");
					String seperator = "|";

					queryRequest = new StringBuilder();

					if (StringUtils.isNotBlank(firstResString.get(9)) && firstResString.get(9) == "NA") {
						queryRequest.append(firstResString.get(9).toString());
					}
					queryRequest.append(seperator).append(otherDetails[10].toString()).append(seperator); // Merchant Id
					queryRequest.append(firstResString.get(0)); // Merchant Order No
					merchantId = otherDetails[10].toString();

					try {
						URL url = new URL(doubleVerficationUrl);
						HttpURLConnection conn = (HttpURLConnection) url.openConnection();
						Map<String, String> params = new LinkedHashMap<String, String>();

						params.put("queryRequest", queryRequest.toString());
						params.put("merchantId", merchantId);
						params.put("aggregatorId", "SBIEPAY");

						if (params != null && params.size() > 0) {
							conn.setDoOutput(true); // true indicates POST request// creates the params string, encode
													// them using URLEncoder
							Iterator<String> paramIterator = params.keySet().iterator();
							while (paramIterator.hasNext()) {
								String key = paramIterator.next();
								String value = params.get(key);
								requestParams.append(key);
								requestParams.append("=");
								requestParams.append(value);
								if (paramIterator.hasNext()) {

									requestParams.append("&");
								}
							}
						}
						conn.setReadTimeout(10000);
						conn.setConnectTimeout(15000);
						conn.setRequestMethod("POST");
						conn.setDoInput(true);
						conn.setDoOutput(true);
						conn.setRequestProperty("Accept-Language", "en-US,en;q=0.5");
						conn.setDoOutput(true);
						DataOutputStream wr = new DataOutputStream(conn.getOutputStream());

						wr.writeBytes(requestParams.toString());
						wr.flush();
						wr.close();// Response Code
						int intresponseCode = conn.getResponseCode();// Reading Response
						InputStream stream = conn.getInputStream();

						BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
						StringBuilder sb = new StringBuilder();
						String line = null;

						while ((line = reader.readLine()) != null) {

							sb.append(line).append("\n");
						}

						stream.close();
						String responseCode = sb.toString();
						responseCode = responseCode.trim();
						List<String> secondResString = Arrays.asList(responseCode.split("\\|"));

						if (secondResString != null && !secondResString.isEmpty()) {
							if (StringUtils.equalsIgnoreCase(firstResString.get(2), secondResString.get(2))) {
								doubleVerFlag = true;
							}
						}

					} catch (MalformedURLException e) {
						e.printStackTrace();
						LOG.error("Error Occurred While Calling Double Verification URL", e);
						throw new FrameworkException("Error Occurred While Calling Double Verification URL", e);
					}

					catch (IOException e) {
						e.printStackTrace();
						LOG.error("Error Occurred While Calling Double Verification URL", e);
						throw new FrameworkException("Error Occurred While Calling Double Verification URL", e);
					}
				}
			}
		}
		return doubleVerFlag;
	}
}
