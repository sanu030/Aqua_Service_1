package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.GenericGenerator;

import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name = "TB_DBD_METERINFO")
public class DBDMeterInfoEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")

	@Column(name = "DBD_ID")
	private Long dbdId;

	@Column(name = "CONNECTION_NUMBER")
	private String ccnNo;

	@Column(name = "METER_READING_DATE")
	@Temporal(TemporalType.DATE)
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
	private Date date;

	@Column(name = "METER_READING")
	private String volume;

	@Column(name = "STATUS_CODE")
	private String statusCode;

	@Column(name = "ALERTS")
	private String alerts;

	@Column(name = "MODIFIED_DATE")
	private Date modifiedDate;

	@Column(name = "ERROR_MESSAGE")
	private String errorMessage;

	@Column(name = "RESPONSE_BODY")
	private String responseBody;

	public String[] getPkValues() {
		return new String[] { "WT", "TB_DBD_METERINFO", "DBD_ID" };
	}

	public Long getDbdId() {
		return dbdId;
	}

	public void setDbdId(Long dbdId) {
		this.dbdId = dbdId;
	}

	public String getCcnNo() {
		return ccnNo;
	}

	public void setCcnNo(String ccnNo) {
		this.ccnNo = ccnNo;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getVolume() {
		return volume;
	}

	public void setVolume(String volume) {
		this.volume = volume;
	}

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public String getAlerts() {
		return alerts;
	}

	public void setAlerts(String alerts) {
		this.alerts = alerts;
	}

	public Date getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(Date modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public String getResponseBody() {
		return responseBody;
	}

	public void setResponseBody(String responseBody) {
		this.responseBody = responseBody;
	}

}
