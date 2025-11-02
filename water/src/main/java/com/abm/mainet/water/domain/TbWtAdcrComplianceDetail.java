package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;
import org.springframework.context.annotation.Primary;


/**
 * The persistent class for the tb_wt_adcr_compliance_details database table.
 * 
 */
@Primary @Entity
@Table(name="tb_wt_adcr_compliance_details")
@NamedQuery(name="TbWtAdcrComplianceDetail.findAll", query="SELECT t FROM TbWtAdcrComplianceDetail t")
@Where(clause = "isdeleted='N'")
public class TbWtAdcrComplianceDetail implements Serializable {
	private static final long serialVersionUID = 1L;

	
	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name="ABM_ADCR_COMP_DET_SRNO")
	private Long abmAdcrCompDetSrno;
	
	@Column(name="ABM_ADCR_COMP_CODE")
	private String abmAdcrCompCode;


	@Column(name="ABM_ADCR_COMP_DOCUMENT")
	private String abmAdcrCompDocument;

	@Column(name="ABM_ADCR_COMP_TYPE")
	private String abmAdcrCompType;

	@Column(name="ABM_ADCR_IDNID")
	private String abmAdcrIdnid;

	@Temporal(TemporalType.DATE)
	private Date createddatetime;

	private String isdeleted;

	public TbWtAdcrComplianceDetail() {
	}

	public String getAbmAdcrCompCode() {
		return this.abmAdcrCompCode;
	}

	public void setAbmAdcrCompCode(String abmAdcrCompCode) {
		this.abmAdcrCompCode = abmAdcrCompCode;
	}

	public Long getAbmAdcrCompDetSrno() {
		return this.abmAdcrCompDetSrno;
	}

	public void setAbmAdcrCompDetSrno(Long abmAdcrCompDetSrno) {
		this.abmAdcrCompDetSrno = abmAdcrCompDetSrno;
	}

	public String getAbmAdcrCompDocument() {
		return this.abmAdcrCompDocument;
	}

	public void setAbmAdcrCompDocument(String abmAdcrCompDocument) {
		this.abmAdcrCompDocument = abmAdcrCompDocument;
	}

	public String getAbmAdcrCompType() {
		return this.abmAdcrCompType;
	}

	public void setAbmAdcrCompType(String abmAdcrCompType) {
		this.abmAdcrCompType = abmAdcrCompType;
	}

	public Date getCreateddatetime() {
		return this.createddatetime;
	}

	public void setCreateddatetime(Date createddatetime) {
		this.createddatetime = createddatetime;
	}

	public String getIsdeleted() {
		return this.isdeleted;
	}

	public void setIsdeleted(String isdeleted) {
		this.isdeleted = isdeleted;
	}
	
	public String[] getPkValues() {
		return new String[] { "WT", "tb_wt_adcr_compliance_details", "ABM_ADCR_COMP_DET_SRNO" };
	}

    public String getAbmAdcrIdnid() {
        return abmAdcrIdnid;
    }

    public void setAbmAdcrIdnid(String abmAdcrIdnid) {
        this.abmAdcrIdnid = abmAdcrIdnid;
    }

}