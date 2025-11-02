package com.abm.mainet.water.dto;

import java.io.Serializable;


/**
 * The persistent class for the tb_wt_waterconn_idn_adcr_docs database table.
 * 
 */
public class TbWtWaterconnIdnAdcrDocDTO implements Serializable {
	private static final long serialVersionUID = 1L;

	private Long adcrDocId;

	private Long adcrId;

	private String docPath;

	private String docType;


	public Long getAdcrDocId() {
		return this.adcrDocId;
	}

	public void setAdcrDocId(Long adcrDocId) {
		this.adcrDocId = adcrDocId;
	}

	public Long getAdcrId() {
		return this.adcrId;
	}

	public void setAdcrId(Long adcrId) {
		this.adcrId = adcrId;
	}

	public String getDocPath() {
		return this.docPath;
	}

	public void setDocPath(String docPath) {
		this.docPath = docPath;
	}

	public String getDocType() {
		return this.docType;
	}

	public void setDocType(String docType) {
		this.docType = docType;
	}

}