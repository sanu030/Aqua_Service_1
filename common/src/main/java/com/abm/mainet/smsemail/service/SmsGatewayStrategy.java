package com.abm.mainet.smsemail.service;

public interface SmsGatewayStrategy {

	//ENH 108962 Template Id Added new SMS API
	String sendSMS(String msgText, String mobileNumbers, int languageId, String templateId);
	
	/** Required legacy operation. added sanu */
    String sendSMS(String message, String mobileNumbers, int languageId);


}