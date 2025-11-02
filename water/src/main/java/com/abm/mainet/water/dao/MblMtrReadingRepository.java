package com.abm.mainet.water.dao;

import java.util.List;

import com.abm.mainet.water.domain.CycleMasterEntity;
import com.abm.mainet.water.domain.MblMtrReadingEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;

public interface MblMtrReadingRepository {

	public TbWtCsmrInfoEntity getCsmrInfoByCcnId(String csCcn, Long orgId);

	public List<CycleMasterEntity> getMasCycleId(Long cycleQuarter);

	public Object[] fetchMeterReadingDetailsByCsIdn(Long csId, Long orgId);

	public MblMtrReadingEntity fetchMobileMeterReadingDtls(String csCcn, Long orgId, Long cmrCycleId, Long financialYearId);

	public MblMtrReadingEntity fetchMobileMeterReadingDtls(Long csId, Long cmrCycleId, Long financialYearId);

	public MblMtrReadingEntity findMobileMeterReadingById(final Long cmrMobileId);

	public void saveMobileMeterReadingDtls(final MblMtrReadingEntity entity);
	
	public int checkMeterReadingExist(Long csId, Long cmrCycleId, Long financialYearId);

}