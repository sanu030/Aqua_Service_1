package com.abm.mainet.water.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.abm.mainet.water.dto.WaterRateChangeDTO;
import com.abm.mainet.water.repository.WaterRateChangeMasterRepository;

@Primary @Service
public class WaterRateChangeMasterServiceImpl implements WaterRateChangeMasterService {
    @Autowired
    private WaterRateChangeMasterRepository waterRateChangeMasterRepository;

    @Override
    public List<WaterRateChangeDTO> searchRecords(Long finyearId, long orgid) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public WaterRateChangeDTO viewRecord(Long rateId, long orgid) {
        // TODO Auto-generated method stub
        return null;
    }

}
