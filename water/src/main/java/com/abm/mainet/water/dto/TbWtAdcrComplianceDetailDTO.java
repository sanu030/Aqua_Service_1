package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.abm.mainet.common.integration.dto.DocumentDetailsVO;


/**
 * The persistent class for the tb_wt_adcr_compliance_details database table.
 * 
 */
public class TbWtAdcrComplianceDetailDTO implements Serializable {
	private static final long serialVersionUID = 1L;

	
	private Long abmAdcrCompDetSrno;
	
	private String abmAdcrCompCode;

	private String abmAdcrCompDocument;

	private String abmAdcrCompType;

	private Long abmAdcrIdnid;

	private Date createddatetime;

	private String isdeleted;
	
	private String isCompliant;
	
	private String refNo;
        
        private List<DocumentDetailsVO> document;
	
	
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

	public Long getAbmAdcrIdnid() {
		return this.abmAdcrIdnid;
	}

	public void setAbmAdcrIdnid(Long abmAdcrIdnid) {
		this.abmAdcrIdnid = abmAdcrIdnid;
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

    public String getIsCompliant() {
        return isCompliant;
    }

    public List<DocumentDetailsVO> getDocument() {
        return document;
    }

    public void setIsCompliant(String isCompliant) {
        this.isCompliant = isCompliant;
    }

    public void setDocument(List<DocumentDetailsVO> document) {
        this.document = document;
    }

    public String getRefNo() {
        return refNo;
    }

    public void setRefNo(String refNo) {
        this.refNo = refNo;
    }


}