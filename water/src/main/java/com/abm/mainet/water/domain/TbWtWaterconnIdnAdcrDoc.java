package com.abm.mainet.water.domain;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;


/**
 * The persistent class for the tb_wt_waterconn_idn_adcr_docs database table.
 * 
 */
@Primary @Entity
@Table(name="tb_wt_waterconn_idn_adcr_docs")
@NamedQuery(name="TbWtWaterconnIdnAdcrDoc.findAll", query="SELECT t FROM TbWtWaterconnIdnAdcrDoc t")
public class TbWtWaterconnIdnAdcrDoc implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name="ADCR_DOC_ID")
	private Long adcrDocId;

	@Column(name="ADCR_ID")
	private Long adcrId;

	@Column(name="DOC_PATH")
	private String docPath;

	@Column(name="DOC_TYPE")
	private String docType;

	public TbWtWaterconnIdnAdcrDoc() {
	}
	
	public String[] getPkValues() {
		return new String[] { "WT", "tb_wt_waterconn_idn_adcr_docs", "ADCR_DOC_ID" };
	}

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