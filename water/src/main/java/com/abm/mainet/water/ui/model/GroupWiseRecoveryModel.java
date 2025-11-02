package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.water.dto.ReportDto;

@Primary @Component
@Scope("session")
public class GroupWiseRecoveryModel extends AbstractFormModel {

    private static final long serialVersionUID = 1L;
    
    List<LookUp> locationList = new ArrayList<>();    
    ReportDto reportDto = new ReportDto();
    Map<Long, String> finacialMap = new HashMap<>();
   

	List<FinYearDTO> financialYear = new ArrayList<>();
   

    public List<LookUp> getLocationList() {
        return locationList;
    }

	public void setLocationList(List<LookUp> locationList) {
        this.locationList = locationList;
    }

    public ReportDto getReportDto() {
        return reportDto;
    }

    public void setReportDto(ReportDto reportDto) {
        this.reportDto = reportDto;
    }

    public Map<Long, String> getFinacialMap() {
        return finacialMap;
    }

    public void setFinacialMap(Map<Long, String> finacialMap) {
        this.finacialMap = finacialMap;
    }

    public List<FinYearDTO> getFinancialYear() {
        return financialYear;
    }

    public void setFinancialYear(List<FinYearDTO> financialYear) {
        this.financialYear = financialYear;
    }
 

}
