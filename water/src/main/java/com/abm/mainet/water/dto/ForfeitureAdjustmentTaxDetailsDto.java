package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.math.BigDecimal;

public class ForfeitureAdjustmentTaxDetailsDto implements Serializable {

    private static final long serialVersionUID = 2839329103600379308L;
    
    private BigDecimal taxAmount = new BigDecimal("0");
    private Long taxId;
    private String taxDesc;
    
    
    public BigDecimal getTaxAmount() {
        return taxAmount;
    }
    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }
    public String getTaxDesc() {
        return taxDesc;
    }
    public void setTaxDesc(String taxDesc) {
        this.taxDesc = taxDesc;
    }
    public Long getTaxId() {
        return taxId;
    }
    public void setTaxId(Long taxId) {
        this.taxId = taxId;
    }
    
    
    
}
