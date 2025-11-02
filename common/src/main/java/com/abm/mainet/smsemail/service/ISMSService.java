package com.abm.mainet.smsemail.service;

public interface ISMSService {
    //ENH 108962 Template Id Added new SMS API
	public String sendSMSInBackground(String message, String mobileNumbers, int languageId, String templateId);
	
	//added sanu
	public String sendSMSInBackground(String message, String mobileNumbers, int languageId);


}
