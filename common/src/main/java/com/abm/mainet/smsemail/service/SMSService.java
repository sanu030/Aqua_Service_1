//package com.abm.mainet.smsemail.service;
//
//import javax.net.ssl.HttpsURLConnection;
//
//import org.apache.log4j.Logger;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.abm.mainet.common.constant.MainetConstants;
//import com.abm.mainet.common.constant.PrefixConstants;
//import com.abm.mainet.common.domain.Organisation;
//import com.abm.mainet.common.exception.FrameworkException;
//import com.abm.mainet.common.utility.ApplicationContextProvider;
//import com.abm.mainet.common.utility.ApplicationSession;
//import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
//
///**
// * Sends SMS via pluggable strategy (configured by: sms.strategy.beanname)
// * and logs each sent message through ISMSAndEmailService so that
// * tb_sms_transaction gets a row (for OTP auditing/traceability).
// */
//@Service
//public class SMSService implements ISMSService {
//
//    private static final Logger LOGGER = Logger.getLogger(SMSService.class);
//
//    @Autowired
//    private ISMSAndEmailService smsAndEmailService; // for DB logging
//
//    // Keep hostname verification
//    static {
//        HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) ->
//                hostname.equals(ApplicationSession.getInstance().getMessage("hostname")));
//    }
//
//    @Override
//    public String sendSMSInBackground(final String message, final String mobileNumbers, final int languageId) {
//        return sendSMS(message, mobileNumbers, languageId);
//    }
//
//    private String sendSMS(final String msgText, final String mobileNumbers, final int languageId) {
//        String output = ApplicationSession.getInstance().getMessage("bihar.sms.msg.content");
//
//        // 1) Resolve strategy bean
//        final String smsBeanName = ApplicationSession.getInstance().getMessage("sms.strategy.beanname");
//        if (smsBeanName == null || smsBeanName.isEmpty()) {
//            throw new FrameworkException("sms.strategy.beanname property is not configured in serviceConfiguration.properties");
//        }
//        final SmsGatewayStrategy smsGatewayStrategy =
//                ApplicationContextProvider.getApplicationContext().getBean(smsBeanName, SmsGatewayStrategy.class);
//        if (smsGatewayStrategy == null) {
//            throw new FrameworkException("No such bean found for sms.strategy.beanname=" + smsBeanName);
//        }
//
//        // 2) Send via gateway
//        output = smsGatewayStrategy.sendSMS(msgText, mobileNumbers, languageId);
//        LOGGER.info("SMS gateway response: " + output + " for mobile: " + mobileNumbers);
//
//        // 3) Persist/log via ISMSAndEmailService (rows in tb_sms_transaction)
//        try {
//            final SMSAndEmailDTO dto = new SMSAndEmailDTO();
//            dto.setLangId(languageId);
//            dto.setMobnumber(mobileNumbers);
//            dto.setMsg(msgText); // <-- FIX: use setMsg(...), not setMsgText(...)
//
//            // Try to resolve UserSession via reflection (no hard dependency)
//            Long userId = 1L; // fallback system user
//            Organisation org = null;
//            try {
//                Class<?> usClass = Class.forName("com.abm.mainet.common.util.UserSession");
//                Object current = usClass.getMethod("getCurrent").invoke(null);
//                if (current != null) {
//                    try {
//                        Object emp = current.getClass().getMethod("getEmployee").invoke(current);
//                        if (emp != null) {
//                            Object empIdObj = emp.getClass().getMethod("getEmpId").invoke(emp);
//                            if (empIdObj instanceof Long) userId = (Long) empIdObj;
//                            else if (empIdObj != null) userId = Long.valueOf(empIdObj.toString());
//                        }
//                    } catch (Throwable ignore) {}
//                    try {
//                        Object organisation = current.getClass().getMethod("getOrganisation").invoke(current);
//                        if (organisation instanceof Organisation) {
//                            org = (Organisation) organisation;
//                        }
//                    } catch (Throwable ignore) {}
//                }
//            } catch (Throwable ignore) {
//                // No UserSession available in this runtime – keep defaults
//            }
//            dto.setUserId(userId);
//
//            final String deptCode = MainetConstants.DEPT_SHORT_NAME.WATER; // e.g. "WATER"
//            final String menuURL  = "WaterPlumberOtp.html";                // logical key/template url
//            final String type     = PrefixConstants.SMS_EMAIL_ALERT_TYPE.TASK_NOTIFICATION;
//
//            smsAndEmailService.sendEmailSMS(deptCode, menuURL, type, dto, org, languageId);
//            LOGGER.info("SMS persisted via ISMSAndEmailService for mobile: " + mobileNumbers);
//
//        } catch (Exception e) {
//            // Don't fail the send due to logging
//            LOGGER.warn("Failed to persist SMS log via ISMSAndEmailService: " + e.getMessage(), e);
//        }
//
//        return output;
//    }
//
//	@Override
//	public String sendSMSInBackground(String message, String mobileNumbers, int languageId, String templateId) {
//		// TODO Auto-generated method stub
//		return null;
//	}
//
//}
//
//



package com.abm.mainet.smsemail.service;
import javax.net.ssl.HttpsURLConnection;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;

@Service
public class SMSService implements ISMSService {

	private static final Logger LOGGER = Logger.getLogger(SMSService.class);
	@Autowired
	private ISMSAndEmailService smsAndEmailService; // for DB logging
    /**
     * Hostname verification, in case of secure HTTP connection, from hostname property.
     */
    static {
        HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> {
            if (hostname.equals(ApplicationSession.getInstance().getMessage("hostname"))) {
                return true;
            }
            return false;
        });
    }

    @Override
    public String sendSMSInBackground(final String message, final String mobileNumbers, final int languageId, String templateId) {

        return sendSMS(message, mobileNumbers, languageId, templateId); //ENH 108962 Template Id Added
    }

    /**
     * @param msgText
     * @param mobileNumbers
     * @param languageId
     * @return
     * 
     */
    private String sendSMS(final String msgText, final String mobileNumbers, final int languageId, String templateId) {
        String output = ApplicationSession.getInstance().getMessage("bihar.sms.msg.content");
        /**
         * we can provide dynamic bean name to connect sms gateway strategy qualifies name in serviceConfiguration.properties
         * file.
         */
        final String smsBeanName = ApplicationSession.getInstance().getMessage("sms.strategy.beanname");
        if (smsBeanName == null || smsBeanName.isEmpty()) {
            throw new FrameworkException("sms.strategy.beanname property is not configured in serviceConfiguration.properties");
        }
        final SmsGatewayStrategy smsGatewayStrategy = ApplicationContextProvider.getApplicationContext().getBean(smsBeanName,
                SmsGatewayStrategy.class);

        if (smsGatewayStrategy == null) {
            throw new FrameworkException(
                    "No such bean found ... check sms.strategy.beanname property configured in serviceConfiguration.properties");
        }

        /**
         * In this given method will be work on multiple Integrations wise, Ex:- Maha Online SMS, MSG91, SMSConnection
         * Integrations.
         */
        output = smsGatewayStrategy.sendSMS(msgText, mobileNumbers, languageId, templateId); //ENH 108962 Template Id Added
        return output;
    }
    
    //added sanu

	@Override
	public String sendSMSInBackground(String message, String mobileNumbers, int languageId) {
		// TODO Auto-generated method stub
		return sendSMS(message, mobileNumbers, languageId);
	}
	
	private String sendSMS(final String msgText, final String mobileNumbers, final int languageId) {
      String output = ApplicationSession.getInstance().getMessage("bihar.sms.msg.content");

      // 1) Resolve strategy bean
      final String smsBeanName = ApplicationSession.getInstance().getMessage("sms.strategy.beanname");
      if (smsBeanName == null || smsBeanName.isEmpty()) {
          throw new FrameworkException("sms.strategy.beanname property is not configured in serviceConfiguration.properties");
      }
      final SmsGatewayStrategy smsGatewayStrategy =
              ApplicationContextProvider.getApplicationContext().getBean(smsBeanName, SmsGatewayStrategy.class);
      if (smsGatewayStrategy == null) {
          throw new FrameworkException("No such bean found for sms.strategy.beanname=" + smsBeanName);
      }

      // 2) Send via gateway
      output = smsGatewayStrategy.sendSMS(msgText, mobileNumbers, languageId);
      LOGGER.info("SMS gateway response: " + output + " for mobile: " + mobileNumbers);

      // 3) Persist/log via ISMSAndEmailService (rows in tb_sms_transaction)
      try {
          final SMSAndEmailDTO dto = new SMSAndEmailDTO();
          dto.setLangId(languageId);
          dto.setMobnumber(mobileNumbers);
          dto.setMsg(msgText); // <-- FIX: use setMsg(...), not setMsgText(...)

          // Try to resolve UserSession via reflection (no hard dependency)
          Long userId = 1L; // fallback system user
          Organisation org = null;
          try {
              Class<?> usClass = Class.forName("com.abm.mainet.common.util.UserSession");
              Object current = usClass.getMethod("getCurrent").invoke(null);
              if (current != null) {
                  try {
                      Object emp = current.getClass().getMethod("getEmployee").invoke(current);
                      if (emp != null) {
                          Object empIdObj = emp.getClass().getMethod("getEmpId").invoke(emp);
                          if (empIdObj instanceof Long) userId = (Long) empIdObj;
                          else if (empIdObj != null) userId = Long.valueOf(empIdObj.toString());
                      }
                  } catch (Throwable ignore) {}
                  try {
                      Object organisation = current.getClass().getMethod("getOrganisation").invoke(current);
                      if (organisation instanceof Organisation) {
                          org = (Organisation) organisation;
                      }
                  } catch (Throwable ignore) {}
              }
          } catch (Throwable ignore) {
              // No UserSession available in this runtime – keep defaults
          }
          dto.setUserId(userId);

          final String deptCode = MainetConstants.DEPT_SHORT_NAME.WATER; // e.g. "WATER"
          final String menuURL  = "WaterPlumberOtp.html";                // logical key/template url
          final String type     = PrefixConstants.SMS_EMAIL_ALERT_TYPE.TASK_NOTIFICATION;

          smsAndEmailService.sendEmailSMS(deptCode, menuURL, type, dto, org, languageId);
          LOGGER.info("SMS persisted via ISMSAndEmailService for mobile: " + mobileNumbers);

      } catch (Exception e) {
          // Don't fail the send due to logging
          LOGGER.warn("Failed to persist SMS log via ISMSAndEmailService: " + e.getMessage(), e);
      }

      return output;
  }


}
