package com.abm.mainet.water.scheduler;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.crypto.IllegalBlockSizeException;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.utility.EncryptionAndDecryption;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.quartz.domain.QuartzSchedulerMaster;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;
import com.abm.mainet.water.service.TbWtBillMasService;

@Primary @Service
public class BillGenerationSmsAndEmail {
	@Autowired
	private ISMSAndEmailService ismsAndEmailService;

	@Autowired
	private TbWtBillMasService tbWtBillMasService;
	
	private static final Logger LOGGER = Logger.getLogger(BillGenerationSmsAndEmail.class);

	@Transactional
	public void billGenerationScheduler(QuartzSchedulerMaster runtimeBean, List<Object> parameterList) {
		{
			List<Object[]> billInfoList = tbWtBillMasService.getBillDetailsForSmsAndEmail();
			if (billInfoList != null && !billInfoList.isEmpty()) {
				LOGGER.info("Sending SMS and Email To These Many Connection : " + billInfoList.size());
				billInfoList.forEach(billGen -> {
					SMSAndEmailDTO smsAndEmailDTO = new SMSAndEmailDTO();
					try {
						if (billGen[0] != null) {
							smsAndEmailDTO.setConNo(billGen[0].toString());
						}
						if (billGen[1] != null) {
							smsAndEmailDTO.setMobnumber(billGen[1].toString());
						}
						if (billGen[3] != null) {
							smsAndEmailDTO.setDueDt(billGen[3].toString());
						}
						if (billGen[2] != null) {
							smsAndEmailDTO.setFrmDt(Utility.dateToString((Date)billGen[2], MainetConstants.DATE_FORMAT));//as bill date (as per template)//Enhancement #126529
						}
						//bill Number
						if(billGen[6] != null) {
							smsAndEmailDTO.setBillNo(billGen[6].toString());
						}
						
						if (billGen[7] != null) {
							smsAndEmailDTO.setAmount(Double.valueOf(billGen[7].toString()));
						}
						if (billGen[8] != null) {
							smsAndEmailDTO.setAppAmount(billGen[8].toString());
						} else {
							smsAndEmailDTO.setAppAmount("0");
						}
						// Financial Year
						if (billGen[11] != null) {
							smsAndEmailDTO.setToDt(billGen[11].toString());
						}
						if(billGen[12] != null) {
							smsAndEmailDTO.setEmail(billGen[12].toString());
						}
						//setting bill_id for japser report purpose
						if(billGen[13] != null) {
							smsAndEmailDTO.setReferenceNo(EncryptionAndDecryption.encrypt(billGen[13].toString()));//Enhancement #126529
						}
						if(billGen[14] != null) {
						    smsAndEmailDTO.setDecision(billGen[14].toString());
						}
						GenerateJasperAndSendSmsAndEmail(runtimeBean, smsAndEmailDTO);
						
					}catch (Exception e) {
						LOGGER.error("Exception Occured For Sending SMS And Email To: " +smsAndEmailDTO.getConNo(),e);
					}finally {
						LOGGER.info("Sending SMS and Email To : " + smsAndEmailDTO.getConNo()+" Mobile Number "+smsAndEmailDTO.getMobnumber());
					}
				});
			} else{
				LOGGER.info("No Bills Found For Sending SMS and Email");
			}
		}

	}

	private void GenerateJasperAndSendSmsAndEmail(QuartzSchedulerMaster runtimeBean, SMSAndEmailDTO smsAndEmailDTO) throws IllegalBlockSizeException {
		Organisation organisation=runtimeBean.getOrgId();
		smsAndEmailDTO.setLangId(MainetConstants.ENGLISH);
		//System User Is 1
		smsAndEmailDTO.setUserId(1l);
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		//String fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL.getColDescription();
		String fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL_REPORT_NEW_FORMAT.getColDescription();
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		final String imgPath = jrxmlFileLocation + MainetConstants.IMAGES + MainetConstants.FILE_PATH_SEPARATOR;

		Map oParms = new HashMap();
		oParms.put("bill_number", EncryptionAndDecryption.decrypt(smsAndEmailDTO.getReferenceNo()));
		oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
		oParms.put("sReportSourcePath", jrxmlFileLocation);
		oParms.put("imgPath", imgPath);
		tbWtBillMasService.generateJasperReportPDF(outputStream, oParms, fileName, smsAndEmailDTO,organisation);
	}
	
	
	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public void billGenerationReminderAfterDue(QuartzSchedulerMaster runtimeBean, List<Object> parameterList) {
		Organisation organisation=runtimeBean.getOrgId();
		List<Object[]> billDataList = tbWtBillMasService.getbillSmsEmailReminderAfterDue();
		if (billDataList != null && !billDataList.isEmpty()) {
			billDataList.forEach(billData -> {
				SMSAndEmailDTO smsAndEmailDTO = new SMSAndEmailDTO();
				try {
					smsAndEmailDTO.setLangId(MainetConstants.ENGLISH);
					smsAndEmailDTO.setUserId(1l);
					
					if (billData[0] != null) {
						smsAndEmailDTO.setConNo(billData[0].toString());
					}
					if (billData[1] != null) {
						smsAndEmailDTO.setBillNo(billData[1].toString());
					}
					if (billData[2] != null) {
						SimpleDateFormat inputDate = new SimpleDateFormat(MainetConstants.DATE_AND_TIME_FORMAT);
						Date date = inputDate.parse(billData[2].toString());
						SimpleDateFormat outputDate = new SimpleDateFormat(MainetConstants.DATE_FORMAT);
						smsAndEmailDTO.setFrmDt(outputDate.format(date));
					}
					if (billData[3] != null) {
						SimpleDateFormat inputDate = new SimpleDateFormat(MainetConstants.DATE_AND_TIME_FORMAT);
						Date date = inputDate.parse(billData[3].toString());
						SimpleDateFormat outputDate = new SimpleDateFormat(MainetConstants.DATE_FORMAT);
						smsAndEmailDTO.setDueDt(outputDate.format(date));
					}
					if (billData[4] != null) {
						double value = Double.parseDouble(billData[4].toString());
						smsAndEmailDTO.setAppAmount(String.valueOf(Math.round(value)));
					} else {
						smsAndEmailDTO.setAppAmount("0");
					}
					if (billData[5] != null) {
						smsAndEmailDTO.setEmail(billData[5].toString());
					}
					if (billData[6] != null) {
						smsAndEmailDTO.setMobnumber(billData[6].toString());
					}
					if (billData[7] != null) {
						SimpleDateFormat inputDate = new SimpleDateFormat(MainetConstants.DATE_AND_TIME_FORMAT);
						Date date = inputDate.parse(billData[7].toString());
						SimpleDateFormat outputDate = new SimpleDateFormat(MainetConstants.DATE_FORMAT);
						smsAndEmailDTO.setLoaDate(outputDate.format(date));
					}
					if (billData[8] != null || billData[9] != null || billData[10] != null) {
					    StringBuilder appNameBuilder = new StringBuilder();					    
					    if (billData[8] != null) {
					        appNameBuilder.append(billData[8].toString());
					    }
					    if (billData[9] != null) {
					        if (appNameBuilder.length() > 0) appNameBuilder.append(" ");
					        appNameBuilder.append(billData[9].toString());
					    }
					    if (billData[10] != null) {
					        if (appNameBuilder.length() > 0) appNameBuilder.append(" ");
					        appNameBuilder.append(billData[10].toString());
					    }
					    smsAndEmailDTO.setAppName(appNameBuilder.toString());
					}
					
					ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER, "WaterBillPayment.html",
							PrefixConstants.SMS_EMAIL_ALERT_TYPE.TASK_NOTIFICATION, smsAndEmailDTO, organisation,smsAndEmailDTO.getLangId());
					ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER, "WaterBillPayment.html",
							PrefixConstants.SMS_EMAIL_ALERT_TYPE.COMPLETE_MSG, smsAndEmailDTO, organisation,smsAndEmailDTO.getLangId());
				} catch (Exception e) {
					LOGGER.error("Exception Occured For Sending SMS And Email To: " + smsAndEmailDTO.getConNo(), e);
				}
			});
		} else {
			LOGGER.info("No Bills Found For Sending SMS and Email");
		}
	}
	
	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public void billGenerationReminder7daysBeforeDue(QuartzSchedulerMaster runtimeBean, List<Object> parameterList) {
		Organisation organisation=runtimeBean.getOrgId();
		List<Object[]> billDataList = tbWtBillMasService.getbillSmsEmailReminder7daysBeforeDue();
		if (billDataList != null && !billDataList.isEmpty()) {
			billDataList.forEach(billData -> {
				SMSAndEmailDTO smsAndEmailDTO = new SMSAndEmailDTO();
				try {
					smsAndEmailDTO.setLangId(MainetConstants.ENGLISH);
					smsAndEmailDTO.setUserId(1l);
					
					if (billData[0] != null) {
						smsAndEmailDTO.setConNo(billData[0].toString());
					}
					if (billData[1] != null) {
						smsAndEmailDTO.setBillNo(billData[1].toString());
					}
					if (billData[2] != null) {
						SimpleDateFormat inputDate = new SimpleDateFormat(MainetConstants.DATE_AND_TIME_FORMAT);
						Date date = inputDate.parse(billData[2].toString());
						SimpleDateFormat outputDate = new SimpleDateFormat(MainetConstants.DATE_FORMAT);
						smsAndEmailDTO.setFrmDt(outputDate.format(date));
					}
					if (billData[3] != null) {
						SimpleDateFormat inputDate = new SimpleDateFormat(MainetConstants.DATE_AND_TIME_FORMAT);
						Date date = inputDate.parse(billData[3].toString());
						SimpleDateFormat outputDate = new SimpleDateFormat(MainetConstants.DATE_FORMAT);
						smsAndEmailDTO.setDueDt(outputDate.format(date));
					}
					if (billData[4] != null) {
						double value = Double.parseDouble(billData[4].toString());
						smsAndEmailDTO.setAppAmount(String.valueOf(Math.round(value)));
					} else {
						smsAndEmailDTO.setAppAmount("0");
					}
					if (billData[5] != null) {
						smsAndEmailDTO.setEmail(billData[5].toString());
					}
					if (billData[6] != null) {
						smsAndEmailDTO.setMobnumber(billData[6].toString());
					}
					if (billData[7] != null) {
						SimpleDateFormat inputDate = new SimpleDateFormat(MainetConstants.DATE_AND_TIME_FORMAT);
						Date date = inputDate.parse(billData[7].toString());
						SimpleDateFormat outputDate = new SimpleDateFormat(MainetConstants.DATE_FORMAT);
						smsAndEmailDTO.setLoaDate(outputDate.format(date));
					}
					if (billData[8] != null || billData[9] != null || billData[10] != null) {
					    StringBuilder appNameBuilder = new StringBuilder();
					    if (billData[8] != null) {
					        appNameBuilder.append(billData[8].toString());
					    }
					    if (billData[9] != null) {
					        if (appNameBuilder.length() > 0) appNameBuilder.append(" ");
					        appNameBuilder.append(billData[9].toString());
					    }
					    if (billData[10] != null) {
					        if (appNameBuilder.length() > 0) appNameBuilder.append(" ");
					        appNameBuilder.append(billData[10].toString());
					    }
					    smsAndEmailDTO.setAppName(appNameBuilder.toString());
					}
					
					ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER, "WaterBillGeneration.html",
							PrefixConstants.SMS_EMAIL_ALERT_TYPE.TASK_NOTIFICATION, smsAndEmailDTO, organisation,smsAndEmailDTO.getLangId());
					ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER, "WaterBillGeneration.html",
							PrefixConstants.SMS_EMAIL_ALERT_TYPE.SUBMITTED, smsAndEmailDTO, organisation,smsAndEmailDTO.getLangId());
				} catch (Exception e) {
					LOGGER.error("Exception Occured For Sending SMS And Email To: " + smsAndEmailDTO.getConNo(), e);
				}
			});
		} else {
			LOGGER.info("No Bills Found For Sending SMS and Email");
		}
	}
}
