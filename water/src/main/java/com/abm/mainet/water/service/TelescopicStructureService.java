package com.abm.mainet.water.service;

import java.util.List;
import java.util.Map;

import com.abm.mainet.water.domain.TbWtBillMasEntity;
import com.abm.mainet.water.dto.WaterBillDataDTO;

public interface TelescopicStructureService {

	void saveTelescopicStructure(Map<Long, WaterBillDataDTO> billsCalDto, List<TbWtBillMasEntity> tbWtBillMasEntityList,
			Long locId);

	

}
