package com.abm.mainet.water.dao;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Set;

import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.water.domain.CycleMasterEntity;
import com.abm.mainet.water.domain.TbMrdataEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.WtMeterReadingMasEntity;
import com.abm.mainet.water.domain.WtMtrDetEntity;
import com.abm.mainet.water.dto.WtMeterReadingDetDTO;

/**
 * Repository : TbMrdata.
 */
public interface TbMrdataJpaRepository {

    /**
     * @param tbMrdataEntity
     */
    void saveTbMrDataEntity(TbMrdataEntity tbMrdataEntity);

    WtMtrDetEntity saveWtTbMrDataEntity(WtMtrDetEntity wtMtrDetEntity);

    /**
     * @param mrdId
     * @param orgid
     * @return
     */
    TbMrdataEntity findOne(Long mrdId, long orgid);

    /**
     * @param csIdn
     * @param orgid
     * @return
     */
    List<TbMrdataEntity> getMrDataByCsidnAndOrgId(Long csIdn, Long orgid);

    /**
     * @param csIdn
     * @param orgid
     * @return
     */
    List<TbMrdataEntity> getMrDataByCsidnAndOrgId(List<Long> csIdn, long orgid);

    List<WtMeterReadingMasEntity> getWtMrDataByCsidnAndOrgId(List<Long> csIdn, long orgid);

    /**
     * @param connectionids
     * @param orgnisation
     */
    void updateBillGeneratedFlagInMeter(Set<Long> connectionids, long orgnisation);

    String validateBillPresentOrNot(Long mmMtnid, long orgid, Date endDate);

    List<TbMrdataEntity> meterReadingDataByCsidnAndOrgId(List<Long> csIdn, long orgid);

    List<WtMtrDetEntity> wtMeterReadingDataByCsidnAndOrgId(List<Long> csIdn, long orgid, Long cmrId);

    List<CycleMasterEntity> findFrequencyAndCycle(Long freqency);

    List<String> fetchWardWiseZone(Long locId);

    List<Long> fetchZoneWiseWard(String zoneId);

    List<Object[]> findMeterReadingByCcn(WtMeterReadingDetDTO entityDTO);

    List<Object[]> last3CyclesConsumption(WtMeterReadingDetDTO entityDTO);

    List<BigInteger> get12MonCyclesForSlum(WtMeterReadingDetDTO entityDTO);

    List<BigInteger> get4QuaCyclesForSlum(WtMeterReadingDetDTO entityDTO);

    List<BigInteger> get6MonCyclesForNonSlum(WtMeterReadingDetDTO entityDTO);

    List<BigInteger> get2QuaCyclesForNonSlum(WtMeterReadingDetDTO entityDTO);

    Object[] findC10MokGapConsumption(WtMeterReadingDetDTO entityDTO);
    
    Object[] findC10MokGapConsumptionForQuarter(WtMeterReadingDetDTO entityDTO);

    Integer findFamilyCcnsChildCount(WtMeterReadingDetDTO entityDTO);

    Integer findChildReadingCount(WtMeterReadingDetDTO entityDTO);

    List<Object[]> findwardZoneLookup();

    List<String> findWaterSupplyZone();

    List<Object[]> findBinder();

    List<Object[]> findCsCcnNum(WtMeterReadingDetDTO wtMrDTO);

    Object[] fetchDataForApproval(Long bmYear, Long cycleId, Long csIdn);

    WtMtrDetEntity fetchMeterReadingData(Long cmeCmsId, long orgid);

    List<Object[]> getPreviousReading12CycleDetails(WtMeterReadingDetDTO meterReadingDTO);

    String findwardName(Long locId);

    Object[] findInitialReading(Long cmrMeterId);

    List<WtMtrDetEntity> fetchMeterReadingDataForCycle(WtMeterReadingDetDTO entityDTO, List<Long> csidn);

    List<Object[]> findCsCcnNumFamily(WtMeterReadingDetDTO wtMrDTO);

    Object[] getAq8ReasonCodeByCsId(Long csIdn);

    Object[] getAq8ReasonCodeForRestorationByCutId(Long cutId);

    WtMtrDetEntity fetchReadingDetailsForCycleYear(WtMeterReadingDetDTO entityDTO, Long csIdn);

    String getCycleByCycleId(Long cycle);

    Object[] getCsIdnByCcn(String ccnNum);

    Object[] getLastMeterReadingCycleId(Long csIdn);

    List<Long> findCyclesByfeqId(Long feq);

    CycleMasterEntity getCycleMasterByCycleId(Long cycleId);

    Date getCutDateByCcnId(Long ccnId);

    List<Object[]> findCsCcnNumFamilyConnection(WtMeterReadingDetDTO wtMrDTO);

    List<String> findCsCcnNumFamilyConnectionMterReadg(WtMeterReadingDetDTO wtMrDTO);

    List<Object[]> findCsCcnNumIndividualConnection(WtMeterReadingDetDTO wtMrDTO);

    List<String> findCsCcnNumIndividualConnectionMterReadg(WtMeterReadingDetDTO wtMrDTO);

    List<Object[]> findCcnNumFamilyConnectionWithMeterReading(WtMeterReadingDetDTO wtMrDTO);

    List<Object[]> findCcnNumIndividualConnectionWithMeterReading(WtMeterReadingDetDTO wtMrDTO);

    List<Object[]> findWaterMeterReadingByCcn(WtMeterReadingDetDTO entityDTO);

    void updateMeterReading(WtMtrDetEntity wtMtrDetEntity, Organisation organisation);

    Object[] getCutDateandCutIdByCcnId(Long ccnId, Date mrDate);

    Object[] getRestoreDataByCutId(Long cutid, Date mrDate);

    /* List<Object[]> findfamilyMeterReadingByCcn(WtMeterReadingDetDTO entityDTO); */

    /*
     * @Query("select a  from CycleMasterEntity a where a.orgId=:orgId and a.dpDeptId=:deptId") List<CycleMasterEntity>
     * findFrequencyAndCycle(@Param("orgId") Long orgId, @Param("deptId") Long deptId);
     */

    // todod
    List<Object[]> getMeterReadingDetailsOnEdit(String csCcn, Long LocId);

    String findBmApprFlagByCsId(Long ccnId);
    
    List<Object[]> fetchBinderByWard(Long locId);

	List<WtMtrDetEntity> fetch12CycleMeterReadingRecords(Long ccnId, Long cmrId, int maxLimit);
	
	List<TbWtCsmrInfoEntity> fetchChildConnectionsByParent(String csCcn);
	
	List<BigInteger> get12MonCyclesForSlumForDateToApply(WtMeterReadingDetDTO entityDTO,String dateToApply100PerConsum);
	
	List<BigInteger> get4QuaCyclesForSlumForDateToApply(WtMeterReadingDetDTO entityDTO,String dateToApply100PerConsum);
	
	List<BigInteger> get6MonCyclesForNonSlumForDateToApply(WtMeterReadingDetDTO entityDTO ,String dateToApply100PerConsum);
	
	List<BigInteger> get2QuaCyclesForNonSlumForDateToApply(WtMeterReadingDetDTO entityDTO ,String dateToApply100PerConsum);
	
	List<String> fetchgroupCodeBygroupCategory(Long groupCategory);

    Object[] findMaxMeterReading(Long cmrMeterId, Long csId);

    List<WtMtrDetEntity> fetchLastYearMeterReadingRecords(Long ccnId, Long cmrId, Date currentReadingDate , Date fromDate);

	List<BigInteger> get6MonCyclesForSlumCommercialForDateToApply(WtMeterReadingDetDTO entityDTO,String dateToApply100PerConsum);

	List<BigInteger> get2QuaCyclesForSlumCommercialForDateToApply(WtMeterReadingDetDTO entityDTO, String dateToApply100PerConsum);
}
