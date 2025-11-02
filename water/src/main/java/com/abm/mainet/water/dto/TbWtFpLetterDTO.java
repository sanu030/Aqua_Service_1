package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TbWtFpLetterDTO implements Serializable {

	private static final long serialVersionUID = -3694622964663408177L;
	private Long fpFormId;
	private Long fpFormNo;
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
	private List<String> condNo = new ArrayList<>();
	private String condTenTextBox;
	private String condElevenTextBox;
	private String condTwelveTextBox;
	private String condThirteenTextBox;
	private String condSeventeenTextBox;
	private String condEighteenTextBox;
	private String condNineTeenTextBox;
	private String condTwentyTextBox;
	private String condFourteenTextBox;
	private String condTwentyOneTextBox;
	private Long orgId;
	private Long locId;
	private String remark;
	private String type;
	
	public List<String> getCondNo() {
		return condNo;
	}

	public void setCondNo(List<String> condNo) {
		this.condNo = condNo;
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

	public String getCondTenTextBox() {
		return condTenTextBox;
	}

	public void setCondTenTextBox(String condTenTextBox) {
		this.condTenTextBox = condTenTextBox;
	}

	public String getCondElevenTextBox() {
		return condElevenTextBox;
	}

	public void setCondElevenTextBox(String condElevenTextBox) {
		this.condElevenTextBox = condElevenTextBox;
	}

	public String getCondTwelveTextBox() {
		return condTwelveTextBox;
	}

	public void setCondTwelveTextBox(String condTwelveTextBox) {
		this.condTwelveTextBox = condTwelveTextBox;
	}

	public String getCondThirteenTextBox() {
		return condThirteenTextBox;
	}

	public void setCondThirteenTextBox(String condThirteenTextBox) {
		this.condThirteenTextBox = condThirteenTextBox;
	}

	public Long getFpFormId() {
		return fpFormId;
	}

	public void setFpFormId(Long fpFormId) {
		this.fpFormId = fpFormId;
	}

	public Long getFpFormNo() {
		return fpFormNo;
	}

	public void setFpFormNo(Long fpFormNo) {
		this.fpFormNo = fpFormNo;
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

	public String getCondSeventeenTextBox() {
		return condSeventeenTextBox;
	}

	public void setCondSeventeenTextBox(String condSeventeenTextBox) {
		this.condSeventeenTextBox = condSeventeenTextBox;
	}

	public String getCondEighteenTextBox() {
		return condEighteenTextBox;
	}

	public void setCondEighteenTextBox(String condEighteenTextBox) {
		this.condEighteenTextBox = condEighteenTextBox;
	}

	public String getCondNineTeenTextBox() {
		return condNineTeenTextBox;
	}

	public void setCondNineTeenTextBox(String condNineTeenTextBox) {
		this.condNineTeenTextBox = condNineTeenTextBox;
	}

	public String getCondTwentyTextBox() {
		return condTwentyTextBox;
	}

	public void setCondTwentyTextBox(String condTwentyTextBox) {
		this.condTwentyTextBox = condTwentyTextBox;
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

	public String getCondFourteenTextBox() {
		return condFourteenTextBox;
	}

	public void setCondFourteenTextBox(String condFourteenTextBox) {
		this.condFourteenTextBox = condFourteenTextBox;
	}

	public String getCondTwentyOneTextBox() {
		return condTwentyOneTextBox;
	}

	public void setCondTwentyOneTextBox(String condTwentyOneTextBox) {
		this.condTwentyOneTextBox = condTwentyOneTextBox;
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


	 
}
