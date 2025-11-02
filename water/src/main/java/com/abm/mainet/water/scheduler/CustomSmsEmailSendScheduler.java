package com.abm.mainet.water.scheduler;

import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.quartz.domain.QuartzSchedulerMaster;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;
import com.abm.mainet.water.service.NewWaterConnectionService;

@Primary
@Service
public class CustomSmsEmailSendScheduler {

	@Autowired
	private NewWaterConnectionService waterService;

	@Autowired
	private ISMSAndEmailService ismsAndEmailService;

	private static final Logger LOGGER = Logger.getLogger(CustomSmsEmailSendScheduler.class);

	public void sendCustomSmsAndEmail(QuartzSchedulerMaster runtimeBean, List<Object> parameterList) {

		LOGGER.info("Inside CustomSmsEmailSendScheduler Scheduler Method:-- sendCustomSmsAndEmail :");
		List<SMSAndEmailDTO> allCustomConList = waterService.fetchCustomDetailsForSendingSmsAndEmail();

		LOGGER.info("Sending SMS and Email For Custom Scheduler To These Many Connection : " + allCustomConList.size());
		if (allCustomConList != null && !allCustomConList.isEmpty()) {
			for (SMSAndEmailDTO smsAndEmailDTO : allCustomConList) {
				try {
					ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER,
							"NewWaterConnectionForm.html", PrefixConstants.SMS_EMAIL_ALERT_TYPE.COMPLETE_MSG,
							smsAndEmailDTO, runtimeBean.getOrgId(), runtimeBean.getLangId());
				} catch (Exception e) {
					LOGGER.error("Exception Occured For Sending SMS And Email For Custom Scheduler To: "
							+ smsAndEmailDTO.getConNo() + "" + smsAndEmailDTO.getAppNo(), e);
				} finally {
					LOGGER.info("Sending SMS and Email For Custom Scheduler To : " + smsAndEmailDTO.getConNo()
							+ " Mobile Number " + smsAndEmailDTO.getMobnumber());
				}
			}
		}

	}

}
