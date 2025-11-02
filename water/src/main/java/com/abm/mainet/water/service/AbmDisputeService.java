package com.abm.mainet.water.service;

import com.abm.mainet.water.dto.AbmDisputeDto;

public interface AbmDisputeService {

	AbmDisputeDto fetchAbmDiputeDetailByDispCaseN(String dispCaseN);
	
	void updateAbmDisputeDispCrDrIdByDispId(Long dispCaseN, Long crDrId);

}
