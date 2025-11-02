package com.abm.mainet.water.ui.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.water.dto.WaterRateChangeDTO;
import com.abm.mainet.water.service.WaterRateChangeMasterService;

@Primary @Component
@Scope("session")
public class WaterRateChangeModel extends AbstractFormModel {

    private static final long serialVersionUID = 2364718806905520613L;

    @Autowired
    private WaterRateChangeMasterService waterRateChangeMasterService;

    List<WaterRateChangeDTO> rateList = null;

    WaterRateChangeDTO rateDto = null;

    @Override
    public boolean saveForm() {

        return true;
    }

    public List<WaterRateChangeDTO> getRateList() {
        return rateList;
    }

    public void setRateList(List<WaterRateChangeDTO> rateList) {
        this.rateList = rateList;
    }

    public WaterRateChangeDTO getRateDto() {
        return rateDto;
    }

    public void setRateDto(WaterRateChangeDTO rateDto) {
        this.rateDto = rateDto;
    }

}
