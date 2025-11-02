package com.abm.mainet.cfc.challan.dto;

import java.io.Serializable;
import java.util.Map;

public class PineLabRequestDto implements Serializable {

	private static final long serialVersionUID = 16666666666666666L;
	
	private String appKey;
	private Map<String,String> pushTo;
	private String username;
	private String amount;
	private String mode;
	private String accountLabel;
	private String externalRefNumber;
	private String externalRefNumber2;
	private String externalRefNumber3;
	private String externalRefNumber4;
	private String externalRefNumber5;
	private String externalRefNumber6;
	private String externalRefNumber7;
	
	public String getAppKey() {
		return appKey;
	}
	public void setAppKey(String appKey) {
		this.appKey = appKey;
	}
	public Map<String, String> getPushTo() {
		return pushTo;
	}
	public void setPushTo(Map<String, String> pushTo) {
		this.pushTo = pushTo;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	public String getMode() {
		return mode;
	}
	public void setMode(String mode) {
		this.mode = mode;
	}
	public String getAccountLabel() {
		return accountLabel;
	}
	public void setAccountLabel(String accountLabel) {
		this.accountLabel = accountLabel;
	}
	public String getExternalRefNumber() {
		return externalRefNumber;
	}
	public void setExternalRefNumber(String externalRefNumber) {
		this.externalRefNumber = externalRefNumber;
	}
	public String getExternalRefNumber2() {
		return externalRefNumber2;
	}
	public void setExternalRefNumber2(String externalRefNumber2) {
		this.externalRefNumber2 = externalRefNumber2;
	}
	public String getExternalRefNumber3() {
		return externalRefNumber3;
	}
	public void setExternalRefNumber3(String externalRefNumber3) {
		this.externalRefNumber3 = externalRefNumber3;
	}
	public String getExternalRefNumber4() {
		return externalRefNumber4;
	}
	public void setExternalRefNumber4(String externalRefNumber4) {
		this.externalRefNumber4 = externalRefNumber4;
	}
	public String getExternalRefNumber5() {
		return externalRefNumber5;
	}
	public void setExternalRefNumber5(String externalRefNumber5) {
		this.externalRefNumber5 = externalRefNumber5;
	}
	public String getExternalRefNumber6() {
		return externalRefNumber6;
	}
	public void setExternalRefNumber6(String externalRefNumber6) {
		this.externalRefNumber6 = externalRefNumber6;
	}
	public String getExternalRefNumber7() {
		return externalRefNumber7;
	}
	public void setExternalRefNumber7(String externalRefNumber7) {
		this.externalRefNumber7 = externalRefNumber7;
	}
	
	@Override
	public String toString() {
		return "PineLabRequestDto [appKey=" + appKey + ", pushTo=" + pushTo + ", username=" + username + ", amount="
				+ amount + ", mode=" + mode + ", accountLabel=" + accountLabel + ", externalRefNumber="
				+ externalRefNumber + ", externalRefNumber2=" + externalRefNumber2 + ", externalRefNumber3="
				+ externalRefNumber3 + ", externalRefNumber4=" + externalRefNumber4 + ", externalRefNumber5="
				+ externalRefNumber5 + ", externalRefNumber6=" + externalRefNumber6 + ", externalRefNumber7="
				+ externalRefNumber7 + "]";
	}
}
