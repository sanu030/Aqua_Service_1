package com.abm.mainet.water.service;

import java.util.List;

import com.abm.mainet.water.dto.WaterRateChangeDTO;

public interface WaterRateChangeMasterService {

    List<WaterRateChangeDTO> searchRecords(Long finyearId, long orgid);

    WaterRateChangeDTO viewRecord(Long rateId, long orgid);

}
