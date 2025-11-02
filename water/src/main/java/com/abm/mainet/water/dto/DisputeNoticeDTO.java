package com.abm.mainet.water.dto;

import java.util.Date;
import java.util.List;


public class DisputeNoticeDTO {

	private static final long serialVersionUID = 1L;
	private Long dpNoticeId;
	
	private Long createdAt;
	private Long createdBy;
	private Date createdDate;
	private Long lastUpdatedAt;
	private Long lastUpdatedBy;
	private Date lastUpdatedDateTime;
	private String isDeleted;
	private String var1;
	private String valDetails;
	private String isAvl;
	private Long idnId;
	private Long srNo;
	private String condition;
	private String condNo;
	
	private Long orgId;
	private Long locId;
	private String remark;
	private Long conditionIdn;
	private String csCcn;
	private String type;
	private String period;
	private String bmNo;
	private String bmFromdt;
	private String bmTodt;
	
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
	List<DisputeNoticeDTO> bills;
	private String mmMaker;
	private Long meterSize;
	private String date2;
	private String date3;
	private String DatecondNo4;
	private String meterRedingDetails;
	private String CompanyDate;
	private String DatecondNo5;
	private List<String> error;
	private Boolean isError;
	
	
	public String getPeriod() {
		return period;
	}
	public void setPeriod(String period) {
		this.period = period;
	}
	public String getBmNo() {
		return bmNo;
	}
	public void setBmNo(String bmNo) {
		this.bmNo = bmNo;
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
	public Long getDpNoticeId() {
		return dpNoticeId;
	}
	public void setDpNoticeId(Long dpNoticeId) {
		this.dpNoticeId = dpNoticeId;
	}
	public Long getConditionIdn() {
		return conditionIdn;
	}
	public void setConditionIdn(Long conditionIdn) {
		this.conditionIdn = conditionIdn;
	}
	public String getCsCcn() {
		return csCcn;
	}
	public void setCsCcn(String csCcn) {
		this.csCcn = csCcn;
	}
	public Long getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Long createdAt) {
		this.createdAt = createdAt;
	}
	public Long getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}
	public Date getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	public Long getLastUpdatedAt() {
		return lastUpdatedAt;
	}
	public void setLastUpdatedAt(Long lastUpdatedAt) {
		this.lastUpdatedAt = lastUpdatedAt;
	}
	public Long getLastUpdatedBy() {
		return lastUpdatedBy;
	}
	public void setLastUpdatedBy(Long lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}
	public Date getLastUpdatedDateTime() {
		return lastUpdatedDateTime;
	}
	public void setLastUpdatedDateTime(Date lastUpdatedDateTime) {
		this.lastUpdatedDateTime = lastUpdatedDateTime;
	}
	public String getIsDeleted() {
		return isDeleted;
	}
	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
	}
	public String getVar1() {
		return var1;
	}
	public void setVar1(String var1) {
		this.var1 = var1;
	}
	public String getValDetails() {
		return valDetails;
	}
	public void setValDetails(String valDetails) {
		this.valDetails = valDetails;
	}
	public String getIsAvl() {
		return isAvl;
	}
	public void setIsAvl(String isAvl) {
		this.isAvl = isAvl;
	}
	public Long getIdnId() {
		return idnId;
	}
	public void setIdnId(Long idnId) {
		this.idnId = idnId;
	}
	public Long getSrNo() {
		return srNo;
	}
	public void setSrNo(Long srNo) {
		this.srNo = srNo;
	}
	public String getCondition() {
		return condition;
	}
	public void setCondition(String condition) {
		this.condition = condition;
	}
	public String getCondNo() {
		return condNo;
	}
	public void setCondNo(String condNo) {
		this.condNo = condNo;
	}
	public Long getOrgId() {
		return orgId;
	}
	public void setOrgId(Long orgId) {
		this.orgId = orgId;
	}
	public Long getLocId() {
		return locId;
	}
	public void setLocId(Long locId) {
		this.locId = locId;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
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
	public List<String> getError() {
		return error;
	}
	public void setError(List<String> error) {
		this.error = error;
	}
	public Boolean getIsError() {
		return isError;
	}
	public void setIsError(Boolean isError) {
		this.isError = isError;
	}
	
	
	
}
