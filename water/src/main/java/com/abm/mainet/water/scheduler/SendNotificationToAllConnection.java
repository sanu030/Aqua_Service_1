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
public class SendNotificationToAllConnection {

	@Autowired
	private NewWaterConnectionService waterService;

	@Autowired
	private ISMSAndEmailService ismsAndEmailService;

	private static final Logger LOGGER = Logger.getLogger(SendNotificationToAllConnection.class);

	public void sendSmsAndEmailToAllConnection(QuartzSchedulerMaster runtimeBean, List<Object> parameterList) {
		List<Object[]> allConnectionList = waterService.fetchAllConnections();

		if (allConnectionList != null && !allConnectionList.isEmpty()) {
			LOGGER.info("Sending SMS and Email To These Many Connection : " + allConnectionList.size());

			allConnectionList.forEach(ConnectionsList -> {
				SMSAndEmailDTO smsAndEmailDTO = new SMSAndEmailDTO();
				try {
					if (ConnectionsList[0] != null) {
						smsAndEmailDTO.setConNo(ConnectionsList[0].toString());
					}
					if (ConnectionsList[1] != null) {
						smsAndEmailDTO.setMobnumber(ConnectionsList[1].toString());
					}
					if (ConnectionsList[2] != null) {
						smsAndEmailDTO.setEmail(ConnectionsList[2].toString());
					}
					// System User Is 1
					smsAndEmailDTO.setUserId(1l);

					ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER,
							"NewWaterConnectionForm.html", PrefixConstants.SMS_EMAIL_ALERT_TYPE.COMPLETE_MSG,
							smsAndEmailDTO, runtimeBean.getOrgId(),MainetConstants.ENGLISH);

				} catch (Exception e) {
					LOGGER.error("Exception Occured For Sending SMS And Email To: " + smsAndEmailDTO.getConNo(), e);
				} finally {
					LOGGER.info("Sending SMS and Email To : " + smsAndEmailDTO.getConNo() + " Mobile Number "
							+ smsAndEmailDTO.getMobnumber());
				}
			});

		}
	}

}
