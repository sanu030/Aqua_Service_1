package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "TB_WT_SLUM_MEMBER")
public class TbWtSulmMember implements Serializable{

	
	/**
	 * @author dipesh.mapare
	 */
	private static final long serialVersionUID = -7765077151299764238L;
	
	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "ABM_MEM_ID", nullable = false)
	private Long abmMemId;
	
	@Column(name = "ABM_MEM_CCN_NO")
	private String abmMemCcnNo;

	@Column(name = "ABM_MEM_NAME")
	private String abmMemName;

	@Column(name = "ABM_MEM_RATION_NO")
	private String abmMemRation;
	
	@Column(name = "ABM_MEM_ELEROLL_NO")
	private Integer abmMemEleRollNo;
	
	@Column(name = "ABM_MEM_CONSTIT_NO")
	private Integer abmMemConstitNo;
	
	@Column(name = "CREATEDAT")
	private Integer createDat;
	
	@Column(name = "CREATEDBY")
	private Integer createBy;
	
	@Column(name = "CREATEDDATETIME")
	private Date createDateTime;

	@Column(name = "UPDATEDAT")
	private Integer upDateDat;
	
	@Column(name = "UPDATEDBY")
	private Integer upDateBy;
	
	@Column(name = "UPDATEDDATETIME")
	private Date upDateDateTime;

	@Column(name = "ISDELETED", precision = 1, scale = 0, nullable = true)
	private String isDeleted;
	
	@Column(name = "CAO_TITLE")
	private String caoTitle;
	
	@Column(name = "CAO_FNAME")
	private String caoFname;
	
	@Column(name = "CAO_MNAME")
	private String caoMname;
	
	@Column(name = "CAO_LNAME")
	private String caoLname;
	
	@Column(name = "CAO_ADDRESS")
	private String caoAddress;
	
	@Column(name = "CAO_ELIGIBLE")
	private Long caoEligible;
	
	@Column(name = "CAO_ELIGBL_DOC_NO")
	private String caoEligblDocNo;
	
	@Column(name = "CAO_ADD_ELIGIBLE")
	private Long caoAddEligible;
	
	@Column(name = "CAO_ADD_ELIGIBLE_DOC_NO")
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



	public String[] getPkValues() {
		return new String[] { "WT", "TB_WT_SLUM_MEMBER", "ABM_MEM_ID" };
	}

}
