package com.abm.mainet.common.dao;

import java.util.List;

import com.abm.mainet.common.domain.CitizenDashboardView;
import com.abm.mainet.common.dto.CitizenDashBoardReqDTO;

public interface ICitizenDashBoardDAO {

    List<CitizenDashboardView> getAllApplicationsOfCitizen(CitizenDashBoardReqDTO request);
}
