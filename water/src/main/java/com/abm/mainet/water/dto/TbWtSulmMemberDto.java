package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;

public class TbWtSulmMemberDto implements Serializable {
	/**
	 * @author dipesh mapare
	 */
	private static final long serialVersionUID = -926853055974764768L;
	
	
	private Long abmMemId;
	
	
	private String abmMemCcnNo;

	
	private String abmMemName;

	
	private String abmMemRation;
	
	
	private Integer abmMemEleRollNo;
	
	
	private Integer abmMemConstitNo;
	
	
	private Integer createDat;
	
	
	private Integer createBy;
	
	
	private Date createDateTime;


	private Integer upDateDat;
	

	private Integer upDateBy;
	
	
	private Date upDateDateTime;

	
	private String isDeleted;
	
	
	
	private String caoTitle;
	
	
	private String caoFname;
	

	private String caoMname;
	
	
	private String caoLname;
	

	private String caoAddress;
	

	private Long caoEligible;
	
	
	private String caoEligblDocNo;
	

	private Long caoAddEligible;
	

	private String caoAddEligibleDocNo;


	public Long getAbmMemId() {
		return abmMemId;
	}


	public void setAbmMemId(Long abmMemId) {
		this.abmMemId = abmMemId;
	}


	public String getAbmMemCcnNo() {
		return abmMemCcnNo;
	}


	public void setAbmMemCcnNo(String abmMemCcnNo) {
		this.abmMemCcnNo = abmMemCcnNo;
	}


	public String getAbmMemName() {
		return abmMemName;
	}


	public void setAbmMemName(String abmMemName) {
		this.abmMemName = abmMemName;
	}


	public String getAbmMemRation() {
		return abmMemRation;
	}


	public void setAbmMemRation(String abmMemRation) {
		this.abmMemRation = abmMemRation;
	}


	public Integer getAbmMemEleRollNo() {
		return abmMemEleRollNo;
	}


	public void setAbmMemEleRollNo(Integer abmMemEleRollNo) {
		this.abmMemEleRollNo = abmMemEleRollNo;
	}


	public Integer getAbmMemConstitNo() {
		return abmMemConstitNo;
	}


	public void setAbmMemConstitNo(Integer abmMemConstitNo) {
		this.abmMemConstitNo = abmMemConstitNo;
	}


	public Integer getCreateDat() {
		return createDat;
	}


	public void setCreateDat(Integer createDat) {
		this.createDat = createDat;
	}


	public Integer getCreateBy() {
		return createBy;
	}


	public void setCreateBy(Integer createBy) {
		this.createBy = createBy;
	}


	public Date getCreateDateTime() {
		return createDateTime;
	}


	public void setCreateDateTime(Date createDateTime) {
		this.createDateTime = createDateTime;
	}


	public Integer getUpDateDat() {
		return upDateDat;
	}


	public void setUpDateDat(Integer upDateDat) {
		this.upDateDat = upDateDat;
	}


	public Integer getUpDateBy() {
		return upDateBy;
	}


	public void setUpDateBy(Integer upDateBy) {
		this.upDateBy = upDateBy;
	}


	public Date getUpDateDateTime() {
		return upDateDateTime;
	}


	public void setUpDateDateTime(Date upDateDateTime) {
		this.upDateDateTime = upDateDateTime;
	}


	public String getIsDeleted() {
		return isDeleted;
	}


	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
	}


	public String getCaoTitle() {
		return caoTitle;
	}


	public void setCaoTitle(String caoTitle) {
		this.caoTitle = caoTitle;
	}


	public String getCaoFname() {
		return caoFname;
	}


	public void setCaoFname(String caoFname) {
		this.caoFname = caoFname;
	}


	public String getCaoMname() {
		return caoMname;
	}


	public void setCaoMname(String caoMname) {
		this.caoMname = caoMname;
	}


	public String getCaoLname() {
		return caoLname;
	}


	public void setCaoLname(String caoLname) {
		this.caoLname = caoLname;
	}


	public String getCaoAddress() {
		return caoAddress;
	}


	public void setCaoAddress(String caoAddress) {
		this.caoAddress = caoAddress;
	}


	public Long getCaoEligible() {
		return caoEligible;
	}


	public void setCaoEligible(Long caoEligible) {
		this.caoEligible = caoEligible;
	}


	public String getCaoEligblDocNo() {
		return caoEligblDocNo;
	}


	public void setCaoEligblDocNo(String caoEligblDocNo) {
		this.caoEligblDocNo = caoEligblDocNo;
	}


	public Long getCaoAddEligible() {
		return caoAddEligible;
	}


	public void setCaoAddEligible(Long caoAddEligible) {
		this.caoAddEligible = caoAddEligible;
	}


	public String getCaoAddEligibleDocNo() {
		return caoAddEligibleDocNo;
	}


	public void setCaoAddEligibleDocNo(String caoAddEligibleDocNo) {
		this.caoAddEligibleDocNo = caoAddEligibleDocNo;
	}
	
	
	
	
	
}
