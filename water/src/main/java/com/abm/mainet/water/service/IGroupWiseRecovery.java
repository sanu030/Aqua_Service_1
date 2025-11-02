package com.abm.mainet.water.service;

import com.abm.mainet.water.dto.ReportDto;

public interface IGroupWiseRecovery {

    String getGroupCategoryWiseReport(ReportDto reportDto);

    String getWardWiseOutStandingReport(ReportDto reportDto);

}
