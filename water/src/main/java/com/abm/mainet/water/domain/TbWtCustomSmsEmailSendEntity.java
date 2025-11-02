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
@Table(name = "TB_WT_CUSTOM_SMS_EMAIL_SEND")
public class TbWtCustomSmsEmailSendEntity implements Serializable {
	/**
	 * @author manish.chaurasiya
	 */
	private static final long serialVersionUID = -1153695317002202193L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "CSM_ID", precision = 12, scale = 0, nullable = false)
	private Long csmId;

	@Column(name = "APM_APPLICATION_ID", precision = 12, scale = 0, nullable = true)
	private Long apmApplicationId;

	@Column(name = "CS_CCN", precision = 12, scale = 0, nullable = true)
	private String csCcn;

	@Column(name = "MOBILE_NUMBER", precision = 12, scale = 0, nullable = true)
	private String mobileNumber;

	@Column(name = "EMAIL_ID", precision = 200, scale = 0, nullable = true)
	private String emailId;

	@Column(name = "AMOUNT")
	private Double amount;

	@Column(name = "STATUS", precision = 1, scale = 0, nullable = true)
	private String status;

	@Column(name = "FIELD_F1")
	private Double fieldF1;

	@Column(name = "FIELD_F2")
	private Double fieldF2;

	@Column(name = "FIELD_F3", precision = 200, scale = 0, nullable = true)
	private String fieldF3;

	@Column(name = "FIELD_F4", precision = 200, scale = 0, nullable = true)
	private String fieldF4;

	@Column(name = "FIELD_F5", nullable = true)
	private Date fieldF5;

	@Column(name = "FIELD_F6", nullable = true)
	private Date fieldF6;

	public Long getCsmId() {
		return csmId;
	}

	public void setCsmId(Long csmId) {
		this.csmId = csmId;
	}

	public Long getApmApplicationId() {
		return apmApplicationId;
	}

	public void setApmApplicationId(Long apmApplicationId) {
		this.apmApplicationId = apmApplicationId;
	}

	public String getCsCcn() {
		return csCcn;
	}

	public void setCsCcn(String csCcn) {
		this.csCcn = csCcn;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getFieldF3() {
		return fieldF3;
	}

	public void setFieldF3(String fieldF3) {
		this.fieldF3 = fieldF3;
	}

	public String getFieldF4() {
		return fieldF4;
	}

	public void setFieldF4(String fieldF4) {
		this.fieldF4 = fieldF4;
	}

	public Date getFieldF5() {
		return fieldF5;
	}

	public void setFieldF5(Date fieldF5) {
		this.fieldF5 = fieldF5;
	}

	public Date getFieldF6() {
		return fieldF6;
	}

	public void setFieldF6(Date fieldF6) {
		this.fieldF6 = fieldF6;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public Double getFieldF1() {
		return fieldF1;
	}

	public void setFieldF1(Double fieldF1) {
		this.fieldF1 = fieldF1;
	}

	public Double getFieldF2() {
		return fieldF2;
	}

	public void setFieldF2(Double fieldF2) {
		this.fieldF2 = fieldF2;
	}

	public String[] getPkValues() {
		return new String[] { "WT", "TB_WT_CUSTOM_SMS_EMAIL_SEND", "CSM_ID" };
	}

}
