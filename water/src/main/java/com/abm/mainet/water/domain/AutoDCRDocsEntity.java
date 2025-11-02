package com.abm.mainet.water.domain;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_WT_WATERCONN_IDN_ADCR_DOCS")
public class AutoDCRDocsEntity implements Serializable{  
    
    /**
     * 
     */
    private static final long serialVersionUID = -186163758591495387L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "ADCR_DOC_ID", nullable = false)
    private Long adcrDocId;   
    
    @Column(name = "ADCR_ID")
    private Long adcrId;
    
    @Column(name = "DOC_TYPE")
    private String documentType;
    
    @Column(name = "DOC_PATH")
    private String uploadedDocumentPath;

    public Long getAdcrDocId() {
        return adcrDocId;
    }

    public void setAdcrDocId(Long adcrDocId) {
        this.adcrDocId = adcrDocId;
    }

    public Long getAdcrId() {
        return adcrId;
    }

    public void setAdcrId(Long adcrId) {
        this.adcrId = adcrId;
    }

    public String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public String getUploadedDocumentPath() {
        return uploadedDocumentPath;
    }

    public void setUploadedDocumentPath(String uploadedDocumentPath) {
        this.uploadedDocumentPath = uploadedDocumentPath;
    }
    
    public String[] getPkValues() {

        return new String[] { "WT", "TB_WT_WATERCONN_IDN_ADCR_DOCS", "ADCR_DOC_ID" };
    }


}
