package com.abm.mainet.common.master.dto;

import java.util.ArrayList;
import java.util.List;

public class BillOwnerDetails
{

	String OwnerName;
	String OwnerAddress;
	
	String BinderNo;
	String Status;
	private String ccnStatus;
	private String billingRule;
	
	private boolean familyMainAdditionalTelescopic = false;
	private boolean	familySubCpTelescopic=false;
	private boolean	familySubCpNonTelescopic=false;
	private boolean	mainAdditionalNonTelescopic=false;
	private String paidFlag;
	private Long cycleId;
	private Long financialYearId;
	private Long orgId;
	private String billAprvFlag;
	
	private List<Long> csIdList=new ArrayList<>();
	
	
	public String getOwnerName() {
		return OwnerName;
	}
	public void setOwnerName(String ownerName) {
		OwnerName = ownerName;
	}
	public String getOwnerAddress() {
		return OwnerAddress;
	}
	public void setOwnerAddress(String ownerAddress) {
		OwnerAddress = ownerAddress;
	}
	public String getBinderNo() {
		return BinderNo;
	}
	public void setBinderNo(String binderNo) {
		BinderNo = binderNo;
	}
	public String getStatus() {
		return Status;
	}
	public void setStatus(String status) {
		Status = status;
	}
	public String getCcnStatus() {
		return ccnStatus;
	}
	public void setCcnStatus(String ccnStatus) {
		this.ccnStatus = ccnStatus;
	}
	public String getBillingRule() {
		return billingRule;
	}
	public void setBillingRule(String billingRule) {
		this.billingRule = billingRule;
	}
	public boolean isFamilyMainAdditionalTelescopic() {
		return familyMainAdditionalTelescopic;
	}
	public void setFamilyMainAdditionalTelescopic(boolean familyMainAdditionalTelescopic) {
		this.familyMainAdditionalTelescopic = familyMainAdditionalTelescopic;
	}
	public boolean isFamilySubCpTelescopic() {
		return familySubCpTelescopic;
	}
	public void setFamilySubCpTelescopic(boolean familySubCpTelescopic) {
		this.familySubCpTelescopic = familySubCpTelescopic;
	}
	public boolean isFamilySubCpNonTelescopic() {
		return familySubCpNonTelescopic;
	}
	public void setFamilySubCpNonTelescopic(boolean familySubCpNonTelescopic) {
		this.familySubCpNonTelescopic = familySubCpNonTelescopic;
	}
	public List<Long> getCsIdList() {
		return csIdList;
	}
	public void setCsIdList(List<Long> csIdList) {
		this.csIdList = csIdList;
	}
	public boolean isMainAdditionalNonTelescopic() {
		return mainAdditionalNonTelescopic;
	}
	public void setMainAdditionalNonTelescopic(boolean mainAdditionalNonTelescopic) {
		this.mainAdditionalNonTelescopic = mainAdditionalNonTelescopic;
	}
	public String getPaidFlag() {
		return paidFlag;
	}
	public void setPaidFlag(String paidFlag) {
		this.paidFlag = paidFlag;
	}
	public Long getCycleId() {
		return cycleId;
	}
	public void setCycleId(Long cycleId) {
		this.cycleId = cycleId;
	}
	public Long getFinancialYearId() {
		return financialYearId;
	}
	public void setFinancialYearId(Long financialYearId) {
		this.financialYearId = financialYearId;
	}
	public Long getOrgId() {
		return orgId;
	}
	public void setOrgId(Long orgId) {
		this.orgId = orgId;
	}
	public String getBillAprvFlag() {
		return billAprvFlag;
	}
	public void setBillAprvFlag(String billAprvFlag) {
		this.billAprvFlag = billAprvFlag;
	}
	
}
