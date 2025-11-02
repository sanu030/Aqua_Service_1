package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.ui.model.AbstractFormModel;

@Primary @Component
@Scope(WebApplicationContext.SCOPE_SESSION)
public class SupplementaryReceiptPrintModel extends AbstractFormModel{    
    /**
     * 
     */
    private static final long serialVersionUID = 2735559700158725183L;
    
    private String userType;
    private String refNumber;
    private String flag;
    private ReceivableDemandEntryDTO receivableDemandEntryDto = new ReceivableDemandEntryDTO();
    private List<ReceivableDemandEntryDTO> receivableDemandEntryDtosList = new ArrayList<>();
    
    public String getUserType() {
        return userType;
    }
    public void setUserType(String userType) {
        this.userType = userType;
    } 
    public String getRefNumber() {
        return refNumber;
    }
    public void setRefNumber(String refNumber) {
        this.refNumber = refNumber;
    }
    public ReceivableDemandEntryDTO getReceivableDemandEntryDto() {
        return receivableDemandEntryDto;
    }
    public void setReceivableDemandEntryDto(ReceivableDemandEntryDTO receivableDemandEntryDto) {
        this.receivableDemandEntryDto = receivableDemandEntryDto;
    }
    public List<ReceivableDemandEntryDTO> getReceivableDemandEntryDtosList() {
        return receivableDemandEntryDtosList;
    }
    public void setReceivableDemandEntryDtosList(List<ReceivableDemandEntryDTO> receivableDemandEntryDtosList) {
        this.receivableDemandEntryDtosList = receivableDemandEntryDtosList;
    }
    public String getFlag() {
        return flag;
    }
    public void setFlag(String flag) {
        this.flag = flag;
    }
  
    
    

}
