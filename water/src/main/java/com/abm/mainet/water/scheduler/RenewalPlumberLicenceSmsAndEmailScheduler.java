package com.abm.mainet.water.scheduler;

import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.quartz.domain.QuartzSchedulerMaster;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;
import com.abm.mainet.water.service.PlumberLicenseService;

@Primary
@Service
public class RenewalPlumberLicenceSmsAndEmailScheduler {

	private static final Logger LOGGER = Logger.getLogger(RenewalPlumberLicenceSmsAndEmailScheduler.class);

	@Autowired
	private PlumberLicenseService plumberLicenseService;

	@Autowired
	private ISMSAndEmailService ismsAndEmailService;

	@Transactional
	public void invokeQtzForPosting(QuartzSchedulerMaster runtimeBean, List<Object> parameterList) {
		LOGGER.info("Start OF Method");
		List<Object[]> plumberLicenceList = plumberLicenseService.getPlumberLicenceDetailsForScheduler();
		if (plumberLicenceList != null && !plumberLicenceList.isEmpty()) {
			LOGGER.info("Sending SMS and Email To These Many Licence Number : " + plumberLicenceList.size());
			plumberLicenceList.forEach(licGen -> {
				SMSAndEmailDTO smsAndEmailDTO = new SMSAndEmailDTO();
				try {
					if (licGen[0] != null) {
						smsAndEmailDTO.setConNo(licGen[0].toString());
					}
					if (licGen[1] != null) {
						smsAndEmailDTO.setMobnumber(licGen[1].toString());
					}
					if (licGen[2] != null) {
						smsAndEmailDTO.setEmail(licGen[2].toString());
					}
					//System User Is 1
					smsAndEmailDTO.setUserId(1l);
					ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER, "PlumberLicenseRenewal.html",
							PrefixConstants.SMS_EMAIL_ALERT_TYPE.COMPLETE_MSG, smsAndEmailDTO, runtimeBean.getOrgId(),
							MainetConstants.ENGLISH);
				} catch (Exception e) {
					LOGGER.error("Exception Occured For Sending SMS And Email To: " + smsAndEmailDTO.getConNo(), e);
				} finally {
					LOGGER.info("Sending SMS and Email To : " + smsAndEmailDTO.getConNo() + " Mobile Number "
							+ smsAndEmailDTO.getMobnumber());
				}
			});
		}
		LOGGER.info("End OF Method");
	}
}
