package com.abm.mainet.water.dto;

import java.io.Serializable;

public class PFormDTO implements Serializable {

	private static final long serialVersionUID = -4613018395728668762L;

	private Long processFourId;
	private Long idnNumber;
	private Long ccnCategoryTypeId;
	private String ccnCategoryTypeDesc;
	private String ccnCategoryTypeCode;
	private String pFormId;
	public Long getProcessFourId() {
		return processFourId;
	}

	public void setProcessFourId(Long processFourId) {
		this.processFourId = processFourId;
	}

	public Long getIdnNumber() {
		return idnNumber;
	}

	public void setIdnNumber(Long idnNumber) {
		this.idnNumber = idnNumber;
	}

	public Long getCcnCategoryTypeId() {
		return ccnCategoryTypeId;
	}

	public void setCcnCategoryTypeId(Long ccnCategoryTypeId) {
		this.ccnCategoryTypeId = ccnCategoryTypeId;
	}

	public String getCcnCategoryTypeDesc() {
		return ccnCategoryTypeDesc;
	}

	public void setCcnCategoryTypeDesc(String ccnCategoryTypeDesc) {
		this.ccnCategoryTypeDesc = ccnCategoryTypeDesc;
	}

	public String getpFormId() {
		return pFormId;
	}

	public void setpFormId(String pFormId) {
		this.pFormId = pFormId;
	}

	public String getCcnCategoryTypeCode() {
		return ccnCategoryTypeCode;
	}

	public void setCcnCategoryTypeCode(String ccnCategoryTypeCode) {
		this.ccnCategoryTypeCode = ccnCategoryTypeCode;
	}

}
