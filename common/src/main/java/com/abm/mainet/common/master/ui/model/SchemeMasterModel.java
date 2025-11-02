package com.abm.mainet.common.master.ui.model;

import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.master.dto.SchemeMasterDto;
import com.abm.mainet.common.ui.model.AbstractFormModel;

@Component
@Scope("session")
public class SchemeMasterModel extends AbstractFormModel {

    /**
     * 
     */
    private static final long serialVersionUID = 7045862310470782261L;

    private SchemeMasterDto schemeMasterDto;

    private List<SchemeMasterDto> schemeMasterDtoList;

    private String mode;// V-view ,E-Edit

    public SchemeMasterDto getSchemeMasterDto() {
        return schemeMasterDto;
    }

    public void setSchemeMasterDto(SchemeMasterDto schemeMasterDto) {
        this.schemeMasterDto = schemeMasterDto;
    }

    public List<SchemeMasterDto> getSchemeMasterDtoList() {
        return schemeMasterDtoList;
    }

    public void setSchemeMasterDtoList(List<SchemeMasterDto> schemeMasterDtoList) {
        this.schemeMasterDtoList = schemeMasterDtoList;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

}
