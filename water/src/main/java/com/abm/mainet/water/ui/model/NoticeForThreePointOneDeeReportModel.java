package com.abm.mainet.water.ui.model;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.water.dto.DisputeNoticeDTO;
import com.abm.mainet.water.dto.NoticeForThreePointOneDeeDTO;

@Primary @Component
@Scope(WebApplicationContext.SCOPE_SESSION)
public class NoticeForThreePointOneDeeReportModel extends AbstractFormModel{
	
private static final long serialVersionUID = 1L;
	
	private String connectionNo;
	private String reportType;
	private String text;
	private String conditionNo;
	private String number;
	private String sRDate;
	private String billNumber;
	private Long folio;
	private Long binder;
	private String address;
	private String addressLine1;
	private String addressLine2;
	private String addressLine3;
	private String addressLine4;
	List<DisputeNoticeDTO> bills;
	private String mmMaker;
	private Long meterSize;
	private String date2;
	private String date3;
	private String DatecondNo4;
	private String meterRedingDetails;
	private String CompanyDate;
	private String DatecondNo5;
	private String period;
	private String bmFromdt;
	private String bmTodt;
	
	private String meterNo;
	private String wardName;
	private String wardAddress1;
	private String wardAddress2;
	private String wardAddress3;
	private String wardAddress4;
	
	NoticeForThreePointOneDeeDTO noticeDto;
	private String conditionNo2;
	private String conditionNo3;
	private String conditionNo4;
	private String conditionNo5;
	private String conditionNo6;
	private String conditionNo7;
	private String conditionNo8;
	private String conditionValue7;
	private String conditionValue8;
	private String csName;
	private Boolean isError;
	private List<String> error;
	private String wardPhoneNumber;
	private String wardEmail;
	
	public String getConnectionNo() {
		return connectionNo;
	}
	public void setConnectionNo(String connectionNo) {
		this.connectionNo = connectionNo;
	}
	public String getReportType() {
		return reportType;
	}
	public void setReportType(String reportType) {
		this.reportType = reportType;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public String getConditionNo() {
		return conditionNo;
	}
	public void setConditionNo(String conditionNo) {
		this.conditionNo = conditionNo;
	}
	public String getNumber() {
		return number;
	}
	public void setNumber(String number) {
		this.number = number;
	}
	public String getsRDate() {
		return sRDate;
	}
	public void setsRDate(String sRDate) {
		this.sRDate = sRDate;
	}
	public String getBillNumber() {
		return billNumber;
	}
	public void setBillNumber(String billNumber) {
		this.billNumber = billNumber;
	}
	public Long getFolio() {
		return folio;
	}
	public void setFolio(Long folio) {
		this.folio = folio;
	}
	public Long getBinder() {
		return binder;
	}
	public void setBinder(Long binder) {
		this.binder = binder;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public List<DisputeNoticeDTO> getBills() {
		return bills;
	}
	public void setBills(List<DisputeNoticeDTO> bills) {
		this.bills = bills;
	}
	public String getMmMaker() {
		return mmMaker;
	}
	public void setMmMaker(String mmMaker) {
		this.mmMaker = mmMaker;
	}
	public Long getMeterSize() {
		return meterSize;
	}
	public void setMeterSize(Long meterSize) {
		this.meterSize = meterSize;
	}
	public String getDate2() {
		return date2;
	}
	public void setDate2(String date2) {
		this.date2 = date2;
	}
	public String getDate3() {
		return date3;
	}
	public void setDate3(String date3) {
		this.date3 = date3;
	}
	public String getDatecondNo4() {
		return DatecondNo4;
	}
	public void setDatecondNo4(String datecondNo4) {
		DatecondNo4 = datecondNo4;
	}
	public String getMeterRedingDetails() {
		return meterRedingDetails;
	}
	public void setMeterRedingDetails(String meterRedingDetails) {
		this.meterRedingDetails = meterRedingDetails;
	}
	public String getCompanyDate() {
		return CompanyDate;
	}
	public void setCompanyDate(String companyDate) {
		CompanyDate = companyDate;
	}
	public String getDatecondNo5() {
		return DatecondNo5;
	}
	public void setDatecondNo5(String datecondNo5) {
		DatecondNo5 = datecondNo5;
	}
	public String getAddressLine1() {
		return addressLine1;
	}
	public void setAddressLine1(String addressLine1) {
		this.addressLine1 = addressLine1;
	}
	public String getAddressLine2() {
		return addressLine2;
	}
	public void setAddressLine2(String addressLine2) {
		this.addressLine2 = addressLine2;
	}
	public String getAddressLine3() {
		return addressLine3;
	}
	public void setAddressLine3(String addressLine3) {
		this.addressLine3 = addressLine3;
	}
	public String getAddressLine4() {
		return addressLine4;
	}
	public void setAddressLine4(String addressLine4) {
		this.addressLine4 = addressLine4;
	}
	public String getPeriod() {
		return period;
	}
	public void setPeriod(String period) {
		this.period = period;
	}
	public String getBmFromdt() {
		return bmFromdt;
	}
	public void setBmFromdt(String bmFromdt) {
		this.bmFromdt = bmFromdt;
	}
	public String getBmTodt() {
		return bmTodt;
	}
	public void setBmTodt(String bmTodt) {
		this.bmTodt = bmTodt;
	}
	public String getMeterNo() {
		return meterNo;
	}
	public void setMeterNo(String meterNo) {
		this.meterNo = meterNo;
	}
	public String getWardName() {
		return wardName;
	}
	public void setWardName(String wardName) {
		this.wardName = wardName;
	}
	public String getWardAddress1() {
		return wardAddress1;
	}
	public void setWardAddress1(String wardAddress1) {
		this.wardAddress1 = wardAddress1;
	}
	public String getWardAddress2() {
		return wardAddress2;
	}
	public void setWardAddress2(String wardAddress2) {
		this.wardAddress2 = wardAddress2;
	}
	public String getWardAddress3() {
		return wardAddress3;
	}
	public void setWardAddress3(String wardAddress3) {
		this.wardAddress3 = wardAddress3;
	}
	public String getWardAddress4() {
		return wardAddress4;
	}
	public void setWardAddress4(String wardAddress4) {
		this.wardAddress4 = wardAddress4;
	}
	public NoticeForThreePointOneDeeDTO getNoticeDto() {
		return noticeDto;
	}
	public void setNoticeDto(NoticeForThreePointOneDeeDTO noticeDto) {
		this.noticeDto = noticeDto;
	}
	public String getConditionNo2() {
		return conditionNo2;
	}
	public void setConditionNo2(String conditionNo2) {
		this.conditionNo2 = conditionNo2;
	}
	public String getConditionNo3() {
		return conditionNo3;
	}
	public void setConditionNo3(String conditionNo3) {
		this.conditionNo3 = conditionNo3;
	}
	public String getConditionNo4() {
		return conditionNo4;
	}
	public void setConditionNo4(String conditionNo4) {
		this.conditionNo4 = conditionNo4;
	}
	public String getCsName() {
		return csName;
	}
	public void setCsName(String csName) {
		this.csName = csName;
	}
	public Boolean getIsError() {
		return isError;
	}
	public void setIsError(Boolean isError) {
		this.isError = isError;
	}
	public List<String> getError() {
		return error;
	}
	public void setError(List<String> error) {
		this.error = error;
	}
	public String getWardPhoneNumber() {
		return wardPhoneNumber;
	}
	public void setWardPhoneNumber(String wardPhoneNumber) {
		this.wardPhoneNumber = wardPhoneNumber;
	}
	public String getWardEmail() {
		return wardEmail;
	}
	public void setWardEmail(String wardEmail) {
		this.wardEmail = wardEmail;
	}
	public String getConditionNo5() {
		return conditionNo5;
	}
	public void setConditionNo5(String conditionNo5) {
		this.conditionNo5 = conditionNo5;
	}
	public String getConditionNo6() {
		return conditionNo6;
	}
	public void setConditionNo6(String conditionNo6) {
		this.conditionNo6 = conditionNo6;
	}
	public String getConditionNo7() {
		return conditionNo7;
	}
	public void setConditionNo7(String conditionNo7) {
		this.conditionNo7 = conditionNo7;
	}
	public String getConditionNo8() {
		return conditionNo8;
	}
	public void setConditionNo8(String conditionNo8) {
		this.conditionNo8 = conditionNo8;
	}
	public String getConditionValue7() {
		return conditionValue7;
	}
	public void setConditionValue7(String conditionValue7) {
		this.conditionValue7 = conditionValue7;
	}
	public String getConditionValue8() {
		return conditionValue8;
	}
	public void setConditionValue8(String conditionValue8) {
		this.conditionValue8 = conditionValue8;
	}
	
	
	
}
