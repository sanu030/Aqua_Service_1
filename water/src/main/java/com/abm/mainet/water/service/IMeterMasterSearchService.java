package com.abm.mainet.water.service;

import java.util.List;

import com.abm.mainet.water.dto.MeterDetailsEntryDTO;
import com.abm.mainet.water.dto.TbMeterMas;

public interface IMeterMasterSearchService {
	
	public List<MeterDetailsEntryDTO> getMeterDetails(final String meterNumber,final Long locId,final Long orgId);
	
	TbMeterMas getMeterDetailsyCcnNo (final String csCcn, final Long locId,final Long orgId);
	
	TbMeterMas getMeterDetailsyCcnNoForView (final String csCcn, final Long locId,final Long orgId);
	
}
