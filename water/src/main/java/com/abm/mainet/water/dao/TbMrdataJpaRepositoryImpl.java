package com.abm.mainet.water.dao;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Set;

import javax.persistence.NoResultException;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dao.AbstractDAO;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.water.constant.QueryConstants;
import com.abm.mainet.water.domain.CycleMasterEntity;
import com.abm.mainet.water.domain.TbMrdataEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.WtMeterReadingMasEntity;
import com.abm.mainet.water.domain.WtMtrDetEntity;
import com.abm.mainet.water.dto.WtMeterReadingDetDTO;

/**
 * @author Rahul.Yadav
 *
 */
@Primary @Repository
public class TbMrdataJpaRepositoryImpl extends AbstractDAO<TbMrdataEntity> implements TbMrdataJpaRepository {

    private static final Logger LOGGER = LoggerFactory
            .getLogger(MeterCutOffRestorationRepositoryImpl.class);

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.dao.TbMrdataJpaRepository#saveTbMrDataEntity(com.abm.mainet.water.domain.TbMrdataEntity)
     */
    @Override
    public void saveTbMrDataEntity(final TbMrdataEntity tbMrdataEntity) {
        try {
            entityManager.merge(tbMrdataEntity);
        } catch (final Exception e) {
            LOGGER.error("Exception in meter reading save", e);
            throw new FrameworkException("Exception in meter reading save",e);
        }
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.dao.TbMrdataJpaRepository#findOne(java.lang.Long, long)
     */
    @Override
    public TbMrdataEntity findOne(final Long mrdId, final long orgid) {
        TbMrdataEntity data = null;
        final StringBuilder queryString = new StringBuilder(QueryConstants.WATER_MODULE_QUERY.METER_READING.METERDATA_BYMRID);

        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("mrdId", mrdId);
        query.setParameter("orgid", orgid);
        try {
            data = (TbMrdataEntity) query.getSingleResult();
        } catch (final Exception e) {
            LOGGER.error("Exception in meter reading search data mrdId:" + mrdId, e);
        }
        return data;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.dao.TbMrdataJpaRepository#getMrDataByCsidnAndOrgId(java.lang.Long, java.lang.Long)
     */
    @SuppressWarnings("unchecked")
    @Override
    public List<TbMrdataEntity> getMrDataByCsidnAndOrgId(final Long csIdn, final Long orgid) {
        final StringBuilder queryString = new StringBuilder(QueryConstants.WATER_MODULE_QUERY.METER_READING.METERDATA_BYCSIDN);

        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("csIdn", csIdn);
        query.setParameter("orgid", orgid);
        return query.getResultList();
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.dao.TbMrdataJpaRepository#getMrDataByCsidnAndOrgId(java.util.List, long)
     */
    @Override
    public List<TbMrdataEntity> getMrDataByCsidnAndOrgId(final List<Long> csIdn,
            final long orgid) {
        final String queryString = new String(QueryConstants.WATER_MODULE_QUERY.METER_READING.MAX_METERDATA_BYCSIDN);
        final Query query = entityManager.createQuery(queryString);
        query.setParameter("csIdn", csIdn);
        query.setParameter("orgid", orgid);
        return query.getResultList();
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.dao.TbMrdataJpaRepository#getMrDataByCsidnAndOrgId(java.util.List, long)
     */
    /*
     * @Override public List<WtMeterReadingMasEntity> getWTMrDataByCsidnAndOrgId(final List<Long> csIdn, final long orgid) { final
     * String queryString = new String(QueryConstants.WATER_MODULE_QUERY.METER_READING.MAX_METERDATA_BYCSIDN); final Query query =
     * entityManager.createQuery(queryString); query.setParameter("csIdn", csIdn); query.setParameter("orgid", orgid); return
     * query.getResultList(); }
     */

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.dao.TbMrdataJpaRepository#updateBillGeneratedFlagInMeter(long, long)
     */
    @Override
    public void updateBillGeneratedFlagInMeter(final Set<Long> connectionids, final long orgnisation) {
        final String queryString = new String(
                "update TbMrdataEntity m set m.billGen='Y' where m.orgid=:orgid and m.tbCsmrInfo.csIdn in(:csIdn)");
        final Query query = entityManager.createQuery(queryString);
        query.setParameter("csIdn", connectionids);
        query.setParameter("orgid", orgnisation);
        query.executeUpdate();
    }

    @Override
    public String validateBillPresentOrNot(final Long mmMtnid, final long orgid, final Date endDate) {
        String data = null;
        final Query query = entityManager.createQuery("select max(b.bmNo)  from TbMrdataEntity m ,TbWtBillMasEntity b where "
                + " m.tbCsmrInfo.csIdn=b.csIdn and m.orgid=b.orgid and m.mrdTo >= :bmTodt "
                + "and m.orgid=:orgid and m.mmMtnid=:mmMtnid");
        query.setParameter("mmMtnid", mmMtnid);
        query.setParameter("orgid", orgid);
        query.setParameter("bmTodt", endDate);
        try {
            data = (String) query.getSingleResult();
        } catch (final Exception e) {
            LOGGER.error("Exception in meter reading search data mmMtnid:" + mmMtnid, e);
        }
        return data;
    }

    @Override
    public List<TbMrdataEntity> meterReadingDataByCsidnAndOrgId(final List<Long> csIdn, final long orgid) {
        final StringBuilder queryString = new StringBuilder(
                "select m from TbMrdataEntity m where m.tbCsmrInfo.csIdn in(:csIdn) and m.orgid=:orgid order by m.mrdId desc ");
        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("csIdn", csIdn);
        query.setParameter("orgid", orgid);
        return query.getResultList();
    }

    @Override
    public WtMtrDetEntity saveWtTbMrDataEntity(WtMtrDetEntity wtMtrDetEntity) {
        // TODO Auto-generated method stub
        try {
            return entityManager.merge(wtMtrDetEntity);
        } catch (final Exception e) {
            LOGGER.error("Exception in meter reading save", e);
        }
        return wtMtrDetEntity;

    }

    @Override
    public List<WtMeterReadingMasEntity> getWtMrDataByCsidnAndOrgId(List<Long> csIdn, long orgid) {
        // TODO Auto-generated method stub
        final String queryString = new String(QueryConstants.WATER_MODULE_QUERY.METER_READING.MAX_METERDATA_BYCSIDN);
        final Query query = entityManager.createQuery(queryString);
        query.setParameter("csIdn", csIdn);
        query.setParameter("orgid", orgid);
        // return query.getResultList();
        return query.getResultList();
    }

    @Override
    public List<WtMtrDetEntity> wtMeterReadingDataByCsidnAndOrgId(List<Long> csIdn, long orgid, Long cmrId) {

        // TODO Auto-generated method stub
        if (cmrId == null) {
            cmrId = 0l;
        }
        final StringBuilder queryString = new StringBuilder(
                "SELECT m FROM WtMtrDetEntity m WHERE m.cmrCcnId IN :csIdn AND m.orgid=:orgid and m.isDeleted=:isDeletedFlag and cmrId not IN :cmrId ORDER BY m.cmrMeterId DESC ");
        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("csIdn", csIdn);
        query.setParameter("orgid", orgid);
        query.setParameter("cmrId", cmrId);
        query.setParameter("isDeletedFlag", "N");//Performance Fix Bind Results
        return query.getResultList();
    }

    @Override
    public List<CycleMasterEntity> findFrequencyAndCycle(Long freqency) {
        final StringBuilder queryString = new StringBuilder(
                "select a  from CycleMasterEntity a where a.cycleQuarter=:freqency ");
        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("freqency", freqency);
        // query.setParameter("dpDeptId", deptId);
        // TODO Auto-generated method stub
        return query.getResultList();
    }

    @Override
    public List<Object[]> findMeterReadingByCcn(WtMeterReadingDetDTO entityDTO) {

        final StringBuilder queryString = new StringBuilder(
                "SELECT " +
                        "a.CS_ID," +
                        "a.CS_CCN," +
                        "a.CS_CCNSTATUS," +
                        "a.CS_ESWATERREQ," +
                        "a.CS_METER_ID,  " +
                        "a.FQ_ID," +
                        "a.CS_COD_DWZID2," + // Binder
                        "a.CS_COD_DWZID3," + // Folio
                        "c.CMR_CCN_ID," +
                        "c.CMR_ID," +
                        "c.CMR_LST_RDG," +
                        "c.CMR_LST_RDG_DATE," +
                        "c.CMR_CYCLE_ID," +
                        "c.CMR_CPD_GAP," +
                        "c.CMR_CPD_MTRSTATUS," +
                        "b.MM_INITIAL_READING," +
                        "a.cs_date," +
                        "c.CMR_CMS_ID," +
                        "a.CS_NAME," +
                        "a.CS_MNAME," +
                        "a.CS_LNAME," +
                        "a.CS_EMAIL," +
                        "a.CS_NOOFUSERS," +
                        "a.CS_NOOFTAPS," +
                        "a.CS_METEREDCCN," +
                        "a.CS_CCNSIZE," +
                        "a.CS_NO_OF_FAMILIES," +
                        "a.CS_RATE_CODE," +
                        "a.BILLING_RULE," +
                        "a.CS_TRM_GROUP1," +
                        "a.CS_TRM_GROUP2," +
                        "a.CS_TRM_GROUP3," +
                        "a.CS_TRM_GROUP4," +
                        "a.CS_TRM_GROUP5," +
                        "a.GROUP_CATEGORY," +
                        "a.GROUP_CODE," +
                        "a.no_of_flats," +
                        "c.CMR_NOOFDAYS," +
                        "b.MM_OWNERSHIP," +
                        "a.SLUM_N_NSLUM, " +
                        "a.SEWERAGE_CHR_ALWD, " +
                        "a.CUT_STATUS, " +
                        "a.CS_QUOTA_KL, " +
                        "c.CMR_FY_ID, a.CS_FROMDT , a.CS_TODT " +
                        "FROM " +
                        "tb_wt_csmr_info a join TB_WT_METER_MAS b "
                        + "on b.METER_ID=a.CS_METER_ID left join "
                        + "(select * from tb_wt_meter_reading where ISDELETED =:isDeletedFlag) c " +
                        "ON c.CMR_CCN_ID=a.CS_ID " +
                        "WHERE a.CS_CCN=:csCcn  " +
                        "order by c.cmr_lst_rdg_date desc limit 1");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("csCcn", entityDTO.getCsCcn());
        query.setParameter("isDeletedFlag", "N");

        return query.getResultList();
    }

    @Override
    public List<Object[]> findwardZoneLookup() {
        // TODO Auto-generated method stub
        final StringBuilder queryString = new StringBuilder(
                "select LOC_ID, LOC_NAME_ENG from tb_location_mas  ORDER BY LOC_NAME_ENG");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        return query.getResultList();
    }

    @Override
    public Object[] findC10MokGapConsumption(WtMeterReadingDetDTO entityDTO) {
        Object[] data = null;
        final Query query = entityManager.createNativeQuery(QueryConstants.MeterReading.FIND_C10_MOK_GAP_CONSUMPTION);
        query.setParameter("csCcn", entityDTO.getCsCcn());
        query.setParameter("mokId", entityDTO.getMokId());
        if (entityDTO.getCmrId() != null) {
            query.setParameter("cmrId", entityDTO.getCmrId());
        } else {
            query.setParameter("cmrId", 0);
        }

        List<Object[]> retList = query.getResultList();

        if (retList != null && !retList.isEmpty()) {
            Object[] result = (Object[]) retList.get(0);
            return result;
        } else
            return data;

    }

    @SuppressWarnings("unchecked")
    @Override
    public List<Object[]> last3CyclesConsumption(WtMeterReadingDetDTO entityDTO) {
        // TODO Auto-generated method stub

        final StringBuilder queryString = new StringBuilder(
                "select a.CMR_CONSUMPTION,a.CMR_NOOFDAYS from tb_wt_meter_reading a where\r\n" +
                        " cmr_ccn_id=(select CS_ID from tb_wt_csmr_info where CS_CCN=:csCcn) \r\n" +
                        "  and a.isDeleted='N' order by CMR_LST_RDG_DATE desc limit 3");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("csCcn", entityDTO.getCsCcn());
        return query.getResultList();
    }

    @Override
    @Transactional
    public List<String> findWaterSupplyZone() {
        final Query query = entityManager.createNativeQuery(QueryConstants.MeterReading.FIND_WATERSUPPLY_ZONE);
        List<String> resultList = query.getResultList();
        return resultList;

    }

    @Override
    @Transactional
    public List<Object[]> findBinder() {
        // TODO Auto-generated method stub
        // TODO Auto-generated method stub.
        final StringBuilder queryString = new StringBuilder("SELECT DISTINCT BINDER_ID,BINDER_NUMBER FROM ABM_BINDER_MASTER");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        return query.getResultList();
    }

    @Override
    public List<Object[]> findCsCcnNum(WtMeterReadingDetDTO wtMrDTO) {
        // TODO Auto-generated method stub

        final StringBuilder queryString = new StringBuilder(
                "  select x.cs_ccn,x.CS_COD_DWZID3 from (select a.cs_ccn,b.CS_LINK_CS_ID,a.CS_COD_DWZID3 from (select  * from tb_wt_csmr_info where loc_id=:locId and cs_cod_dwzid1=:zone and fq_id=:fqId and CS_LINK is null and cs_cod_dwzid2=:binder and cs_id not in\r\n"
                        +
                        "                (select cmr_ccn_id from tb_wt_meter_reading where cmr_cycle_id=:cycle and cmr_fy_id=:fyId)) a left join \r\n"
                        +
                        "                (SELECT distinct COALESCE(CS_LINK_CS_ID,0) as CS_LINK_CS_ID FROM TB_WT_CSMR_INFO where COALESCE(CS_LINK_CS_ID,0)>0) b\r\n"
                        +
                        "                on a.CS_ID=b.CS_LINK_CS_ID ) x where x.CS_LINK_CS_ID is  null order by x.CS_COD_DWZID3 asc");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("locId", wtMrDTO.getWardZone1());
        query.setParameter("zone", wtMrDTO.getWardZone2());
        query.setParameter("binder", wtMrDTO.getWardZone3());
        query.setParameter("cycle", wtMrDTO.getCycle());
        query.setParameter("fyId", wtMrDTO.getFinYear());
        query.setParameter("fqId", wtMrDTO.getFrquency());
        List<Object[]> resultList = query.getResultList();

        return resultList;
    }

    @Override
    public List<BigInteger> get12MonCyclesForSlum(WtMeterReadingDetDTO entityDTO) {
        // TODO Auto-generated method stub

        final StringBuilder queryString = new StringBuilder(" select CMR_CPD_MTRSTATUS from tb_wt_meter_reading where\r\n"
                +
                " CMR_CCN_ID=:csidn and ISDELETED=:isDeletedFlag order by cmr_lst_rdg_date desc limit 12");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("csidn", entityDTO.getCmrCcnId());
        query.setParameter("isDeletedFlag", "N");//Performance Fix Bind Results
        List<BigInteger> resultList = query.getResultList();
        return resultList;
    }

    @Override
    public List<BigInteger> get4QuaCyclesForSlum(WtMeterReadingDetDTO entityDTO) {
        // TODO Auto-generated method stub

        final StringBuilder queryString = new StringBuilder(" select CMR_CPD_MTRSTATUS from tb_wt_meter_reading where\r\n"
                +
                " CMR_CCN_ID=:csidn  and ISDELETED=:isDeletedFlag order by cmr_lst_rdg_date desc limit 4");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("csidn", entityDTO.getCmrCcnId());
        query.setParameter("isDeletedFlag", "N");//Performance Fix Bind Results
        List<BigInteger> resultList = query.getResultList();
        return resultList;
    }

    @Override
    public List<BigInteger> get6MonCyclesForNonSlum(WtMeterReadingDetDTO entityDTO) {
        // TODO Auto-generated method stub
        final StringBuilder queryString = new StringBuilder(" select CMR_CPD_MTRSTATUS from tb_wt_meter_reading where\r\n"
                +
                " CMR_CCN_ID=:csidn  and ISDELETED=:isDeletedFlag order by cmr_lst_rdg_date desc limit 6");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("csidn", entityDTO.getCmrCcnId());
        query.setParameter("isDeletedFlag", "N");//Performance Fix Bind Results
        List<BigInteger> resultList = query.getResultList();
        return resultList;
    }

    @Override
    public List<BigInteger> get2QuaCyclesForNonSlum(WtMeterReadingDetDTO entityDTO) {
        // TODO Auto-generated method stub
        final StringBuilder queryString = new StringBuilder(" select CMR_CPD_MTRSTATUS from tb_wt_meter_reading where\r\n"
                +
                " CMR_CCN_ID=:csidn  and ISDELETED=:isDeletedFlag order by cmr_lst_rdg_date desc limit 2");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("csidn", entityDTO.getCmrCcnId());
        query.setParameter("isDeletedFlag", "N");//Performance Fix Bind Results
        List<BigInteger> resultList = query.getResultList();
        return resultList;
    }

    @Override
    public Object[] fetchDataForApproval(Long bmYear, Long cycleId, Long csIdn) {
        final StringBuilder queryString = new StringBuilder(
                "SELECT " +
                        "a.CS_CCN," +
                        "a.CS_CCNSTATUS," +
                        "a.CS_COD_DWZID3," + // Folio
                        "a.CS_LINK," +
                        "c.CMR_LST_RDG," +
                        "c.CMR_LST_RDG_DATE," +
                        "c.CMR_CPD_GAP," +
                        "c.CMR_CPD_MTRSTATUS, " +
                        "c.CMR_PREV_RDG_DATE, " +
                        "c.CMR_PREV_RDG," +
                        "c.CMR_CONSUMPTION, " +
                        "a.CS_COD_DWZID2, " +// Binder
                        "a.CS_ID," +
                        "a.CS_ESWATERREQ," +
                        "a.CS_METER_ID,  " +
                        "a.FQ_ID," +
                        "a.CS_NAME," +
                        "a.CS_MNAME," +
                        "a.CS_LNAME," +
                        "a.CS_EMAIL," +
                        "a.CS_NOOFUSERS," +
                        "a.CS_NOOFTAPS," +
                        "a.CS_METEREDCCN," +
                        "a.CS_CCNSIZE," +
                        "a.CS_NO_OF_FAMILIES," +
                        "a.CS_RATE_CODE," +
                        "a.BILLING_RULE," +
                        "a.CS_TRM_GROUP1," +
                        "a.CS_TRM_GROUP2," +
                        "a.CS_TRM_GROUP3," +
                        "a.CS_TRM_GROUP4," +
                        "a.CS_TRM_GROUP5," +
                        "a.GROUP_CATEGORY," +
                        "a.GROUP_CODE," +
                        "a.no_of_flats, " +
                        "c.CMR_LST_RDG_DAYS2," +
                        "a.SLUM_N_NSLUM " +
                        "FROM " +
                        "tb_wt_csmr_info a, " +
                        "tb_wt_meter_reading c " +
                        "WHERE a.CS_ID=c.cmr_ccn_id and " +
                        " c.cmr_cycle_id=:cycleId and " +
                        " c.cmr_fy_id=:finYear and " +
                        " c.cmr_ccn_id=:csIdn  ");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("csIdn", csIdn);
        query.setParameter("finYear", bmYear);
        query.setParameter("cycleId", cycleId);
        try {
            return (Object[]) query.getSingleResult();
        } catch (Exception e) {
            LOGGER.error("No result found for bill approval for csidn:" + csIdn, e);
        }
        return null;
    }

    /*
     * @Override public List<Object[]> findfamilyMeterReadingByCcn(WtMeterReadingDetDTO entityDTO) { // TODO Auto-generated method
     * stub final StringBuilder queryString = new StringBuilder( "SELECT " + "a.CS_ID," + "a.CS_CCN," + "a.CS_CCNSTATUS," +
     * "a.CS_ESWATERREQ," + "a.CS_METER_ID,  " + "a.FQ_ID," + "a.CS_COD_DWZID2," + // Binder "a.CS_COD_DWZID3," + // Folio
     * "c.CMR_CCN_ID," + "c.CMR_ID," + "c.CMR_LST_RDG," + "c.CMR_LST_RDG_DATE," + "c.CMR_CYCLE_ID," + "c.CMR_CPD_GAP," +
     * "c.CMR_CPD_MTRSTATUS," + "b.MM_INITIAL_READING," + "b.MM_INSTALL_DATE," + "c.CMR_CMS_ID," + "a.CS_NAME," + "a.CS_MNAME," +
     * "a.CS_LNAME," + "a.CS_EMAIL," + "a.CS_NOOFUSERS," + "a.CS_NOOFTAPS," + "a.CS_METEREDCCN," + "a.CS_CCNSIZE," +
     * "a.CS_NO_OF_FAMILIES," + "a.CS_RATE_CODE," + "a.BILLING_RULE," + "a.CS_TRM_GROUP1," + "a.CS_TRM_GROUP2," +
     * "a.CS_TRM_GROUP3," + "a.CS_TRM_GROUP4," + "a.CS_TRM_GROUP5," + "a.GROUP_CATEGORY," + "a.GROUP_CODE," + "a.no_of_flats," +
     * "c.CMR_NOOFDAYS," + "b.MM_OWNERSHIP," + "a.SLUM_N_NSLUM," + "a.CS_TRM_GROUP1 " + "FROM " + "TB_WT_METER_MAS  b," +
     * "tb_wt_csmr_info  a left join " + "tb_wt_meter_reading  c " + "ON c.CMR_CCN_ID=a.CS_ID " +
     * "WHERE a.CS_CCN=:csCcn or a.CS_LINK=:csCcn and " + "b.METER_ID=a.CS_METER_ID order by c.cmr_lst_rdg_date desc limit 1");
     * final Query query = entityManager.createNativeQuery(queryString.toString()); query.setParameter("csCcn",
     * entityDTO.getCsCcn()); return query.getResultList(); }
     */

    @Override
    public Integer findFamilyCcnsChildCount(WtMeterReadingDetDTO entityDTO) {
        // TODO Auto-generated method stub

        final StringBuilder queryString = new StringBuilder(
                "select count(distinct CS_CCN) from tb_wt_meter_reading a right join tb_wt_csmr_info b\r\n" +
                        "on a.cmr_ccn_id=b.cs_id where b.cs_link=:csCcn ");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("csCcn", entityDTO.getCsCcn());

        List<BigInteger> retList = query.getResultList();

        if (retList != null && !retList.isEmpty()) {
            BigInteger result = (BigInteger) retList.get(0);
            return result.intValue();
        } else
            return null;

    }

    @Override
    public Integer findChildReadingCount(WtMeterReadingDetDTO entityDTO) {
        // TODO Auto-generated method stub
        final StringBuilder queryString = new StringBuilder(
                "select count(distinct CS_CCN) from tb_wt_meter_reading a,tb_wt_csmr_info b\r\n" +
                        "where b.cs_link=:csCcn and a.cmr_ccn_id=b.cs_id and a.cmr_cycle_id=:cycleId and cmr_fy_id=:finYrId ");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("csCcn", entityDTO.getCsCcn());
        query.setParameter("cycleId", entityDTO.getCycle());
        query.setParameter("finYrId", entityDTO.getFinYear());

        List<BigInteger> retList = query.getResultList();
        if (retList != null && !retList.isEmpty()) {
            BigInteger result = (BigInteger) retList.get(0);
            return result.intValue();
        } else
            return null;
    }

    @Override
    public WtMtrDetEntity fetchMeterReadingData(Long cmeCmsId, long orgid) {
        final Query query = entityManager.createQuery("select a from WtMtrDetEntity a where a.cmrId=:cmrId and a.orgid=:orgid");
        query.setParameter("cmrId", cmeCmsId);
        query.setParameter("orgid", orgid);
        // return query.getResultList();
        return (WtMtrDetEntity) query.getSingleResult();
    }

    @Override
    public List<Object[]> getPreviousReading12CycleDetails(WtMeterReadingDetDTO mtrReadingDto) {
        // TODO Auto-generated method stub
        final StringBuilder queryString = new StringBuilder(
                "  select \r\n" +
                        "                         a.CMR_PREV_RDG_DATE, \r\n" +
                        "                         a.CMR_PREV_RDG, \r\n" +
                        "                         a.CMR_LST_RDG_DATE, \r\n" +
                        "                         a.CMR_LST_RDG, \r\n" +
                        "                         a.CMR_CPD_MTRSTATUS, \r\n" +
                        "                         a.CMR_CPD_GAP, \r\n" +
                        "                         a.CMR_NOOFDAYS, \r\n" +
                        "                         a.CMR_CONSUMPTION, \r\n" +
                        "                         c.BD_CUR_TAXAMT, \r\n" +
                        "                         b.BM_IDNO, \r\n" +
                        "                         b.BM_NO \r\n" +
                        "                         from tb_wt_meter_reading a, \r\n" +
                        "                         tb_wt_bill_mas b,\r\n" +
                        "                           tb_tax_mas e,\r\n" +
                        "                         tb_wt_bill_det c\r\n" +
                        "                         \r\n" +
                        "                         where  \r\n" +
                        "                         a.CMR_CCN_ID=b.CS_ID \r\n" +
                        "                         and a.CMR_FY_ID=b.BM_YEAR \r\n" +
                        "                         and a.CMR_CYCLE_ID=b.bm_CYCLE_ID \r\n" +
                        "                         and a.ISDELETED='N' and b.ISDELETED='N' \r\n" +
                        "                         and b.BM_IDNO=c.BM_IDNO \r\n" +
                        "                         and  c.TAX_ID = e.TAX_ID\r\n" +
                        "                         and a.CMR_CCN_ID=:csIdn \r\n" +
                        "                         and c.TAX_ID in (select tax_id from tb_tax_mas where TAX_CATEGORY2=       \r\n"
                        +
                        "                                       (select a.cod_id from         \r\n" +
                        "                                       (select cod_id,parent_id from tb_comparent_det where com_id=(select com_id from tb_comparent_mas where cpm_id in (select cpm_id from tb_comparam_mas where cpm_prefix='TAC')        \r\n"
                        +
                        "                                                               \r\n" +
                        "                                       and com_value='TSC') and cod_value='WC') a,tb_comparent_det b where a.parent_id=b.cod_id and b.cod_value='N')) and  e.TAX_applicable in (      \r\n"
                        +
                        "                                                                \r\n" +
                        "                                       select cpd_id from tb_comparam_det where cpm_id=(select cpm_id from tb_comparam_mas           \r\n"
                        +
                        "                         \r\n" +
                        "                                       where  cpm_prefix='CAA') and cpd_value='BILL')   \r\n" +
                        "\r\n" +
                        "                         order by a.CMR_LST_RDG_DATE desc limit 12");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("csIdn", mtrReadingDto.getCmrCcnId());
        return query.getResultList();
    }

    @Override
    public Object[] findInitialReading(Long cmrMeterId) {
        // TODO Auto-generated method stub
        final StringBuilder queryString = new StringBuilder(
                " select REST_RESTORE_RDG,REST_RESTORE_DATE from TB_WT_CCN_RESTORATION where rest_meter_id=:meterId  order by rest_restore_date limit 1");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("meterId", cmrMeterId);
        try {
            return (Object[]) query.getSingleResult();
        } catch (Exception e) {
            LOGGER.error("No REST_RESTORE_RDG found for TB_WT_CCN_RESTORATION  for rest_meter_id :" + cmrMeterId, e);
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<WtMtrDetEntity> fetchMeterReadingDataForCycle(WtMeterReadingDetDTO entityDTO, List<Long> csidn) {
        final Query query = entityManager.createQuery(
                "select a from WtMtrDetEntity a where a.cmrFyId=:cmrFyId and a.cmrCycleId=:cmrCycleId and a.isDeleted='N' and a.cmrCcnId in(:cmrCcnId)");
        query.setParameter("cmrFyId", entityDTO.getFinYear());
        query.setParameter("cmrCycleId", entityDTO.getCycle());
        query.setParameter("cmrCcnId", csidn);
        return query.getResultList();
    }

    @Override
    public List<String> fetchWardWiseZone(Long locId) {
        // TODO Auto-generated method stub

        final StringBuilder queryString = new StringBuilder(
                "select distinct supplyZone  from WardWiseMappinEntity a where a.locId=:locId ");
        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("locId", locId);

        return query.getResultList();

    }

    @Override
    public List<Long> fetchZoneWiseWard(String zoneId) {
        // TODO Auto-generated method stub
        final StringBuilder queryString = new StringBuilder(
                "select distinct binderNum  from WardWiseMappinEntity a where a.supplyZone=:zoneId ");
        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("zoneId", zoneId);

        return query.getResultList();
    }

    @Override
    public List<Object[]> findCsCcnNumFamily(WtMeterReadingDetDTO wtMrDTO) {
        // TODO Auto-generated method stub
        final StringBuilder queryString = new StringBuilder(
                "  select x.cs_ccn,x.CS_COD_DWZID3 from (select a.cs_ccn,b.CS_LINK_CS_ID,a.CS_COD_DWZID3 from (select  * from tb_wt_csmr_info where loc_id=:locId and cs_cod_dwzid1=:zone and fq_id=:fqId and CS_LINK is null and cs_cod_dwzid2=:binder and cs_id not in\r\n"
                        +
                        "                (select cmr_ccn_id from tb_wt_meter_reading where cmr_cycle_id=:cycle and cmr_fy_id=:fyId)) a left join \r\n"
                        +
                        "                (SELECT distinct COALESCE(CS_LINK_CS_ID,0) as CS_LINK_CS_ID FROM TB_WT_CSMR_INFO where COALESCE(CS_LINK_CS_ID,0)>0) b\r\n"
                        +
                        "                on a.CS_ID=b.CS_LINK_CS_ID ) x where x.CS_LINK_CS_ID is not null order by x.CS_COD_DWZID3 asc");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("locId", wtMrDTO.getWardZone1());
        query.setParameter("zone", wtMrDTO.getWardZone2());
        query.setParameter("binder", wtMrDTO.getWardZone3());
        query.setParameter("cycle", wtMrDTO.getCycle());
        query.setParameter("fyId", wtMrDTO.getFinYear());
        query.setParameter("fqId", wtMrDTO.getFrquency());
        List<Object[]> resultList = query.getResultList();

        return resultList;
    }

    @Override
    public String findwardName(Long locId) {

        final Query query = createQuery("SELECT m.locArea FROM LocationMasEntity m WHERE m.locId =?1");
        query.setParameter(1, locId);
        List<String> retList = query.getResultList();
        if (retList != null && !retList.isEmpty()) {
            String result = (String) retList.get(0);
            return result.toString();
        } else
            return null;
    }

    @Override
    public Object[] getAq8ReasonCodeByCsId(Long csIdn) {
        // TODO Auto-generated method stub

        final Query query = entityManager
                .createQuery(
                        "SELECT ct.cutId,ct.cutReasonAqId,ct.cutCutoffDate,ct.cutCutOffRdg from TbWaterCutOffEntity ct where ct.cutCcnId=:csIdn and aprvFlag=:aprvFlag order by ct.cutCutoffDate desc");
        query.setParameter("csIdn", csIdn);
        query.setParameter("aprvFlag", "A");

        query.setMaxResults(1);
        try {
            return (Object[]) query.getSingleResult();
        } catch (Exception e) {
            LOGGER.error("No REST_RESTORE_RDG found for TbWaterCutOffEntity  for csIdn :" + csIdn, e);

        }
        return null;

    }

    @Override
    public Object[] getAq8ReasonCodeForRestorationByCutId(Long cutId) {
        // TODO Auto-generated method stub
        Object[] data = null;
        final Query query = entityManager
                .createQuery(
                        "SELECT ct.restReasonAq8Id,ct.restRestoreDate,ct.restRestoreRdg from TbWaterRestorationEntity ct where ct.restCutId=:cutId order by ct.restRestoreDate desc");
        query.setParameter("cutId", cutId);
        query.setMaxResults(1);
        try {
            data = (Object[]) query.getSingleResult();
        } catch (final Exception e) {
            LOGGER.error("Exception in meter reading search data cutId:" + cutId, e);
        }
        return data;
    }

    @Override
    public WtMtrDetEntity fetchReadingDetailsForCycleYear(WtMeterReadingDetDTO entityDTO, Long csIdn) {

        final Query query = entityManager.createQuery(
                "select a from WtMtrDetEntity a where a.cmrFyId=:cmrFyId and a.cmrCycleId=:cmrCycleId and a.cmrCcnId =:cmrCcnId and isDeleted='N' ");
        query.setParameter("cmrFyId", entityDTO.getFinYear());
        query.setParameter("cmrCycleId", entityDTO.getCycle());
        query.setParameter("cmrCcnId", csIdn);
        try {
            return (WtMtrDetEntity) query.getSingleResult();
        } catch (NoResultException e) {
            LOGGER.error("NO Record for Meter reading validation done for csidn:" + csIdn, e);
            return null;
        }

    }

    @Override
    public String getCycleByCycleId(Long cycle) {
        final StringBuilder queryString = new StringBuilder(
                "select a.cycleDisplays  from CycleMasterEntity a where a.cycleId=:cycleId ");
        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("cycleId", cycle);
        return (String) query.getSingleResult();
    }

    @Override
    public Object[] getCsIdnByCcn(String ccnNum) {
        // TODO Auto-generated method stub
        final StringBuilder queryString = new StringBuilder(
                "select a.csIdn,a.csCcnStatus,a.cutStatus,a.billingRule,a.noOfFlats  from TbWtCsmrInfoEntity a where a.csCcn=:ccnNum ");
        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("ccnNum", ccnNum);

        try {
            return (Object[]) query.getSingleResult();
        } catch (NoResultException e) {
            LOGGER.error("NO Record for Meter reading validation done for csidn:" + ccnNum, e);
            return null;
        }

    }

    @Override
    public Object[] getLastMeterReadingCycleId(Long csIdn) {
        // TODO Auto-generated method stubWtMtrDetEntity

        final StringBuilder queryString = new StringBuilder(
                "select a.cmrCycleId,a.cmrFyId  from WtMtrDetEntity a where a.cmrCcnId=:csIdn and a.isDeleted=:isDeletedFlag order by cmrLstReadingDate desc ");
        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("csIdn", csIdn);
        query.setParameter("isDeletedFlag", "N"); //Performance Fix Bind Results
            query.setMaxResults(1);

        try {
        	  return (Object[]) query.getSingleResult();
        } catch (NoResultException e) {
            LOGGER.error("NO Record for Meter reading validation done for csidn:" + csIdn, e);
            return null;
        }

    }

    @Override
    public List<Long> findCyclesByfeqId(Long feq) {
        // TODO Auto-generated method stub CycleMasterEntity

        final StringBuilder queryString = new StringBuilder(
                "select  a.cycleId from CycleMasterEntity a where a.cycleQuarter=:feq order by cycleMonOrder");
        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("feq", feq);
        return query.getResultList();

    }

    @Override
    public CycleMasterEntity getCycleMasterByCycleId(Long cycleId) {
        // TODO Auto-generated method stub
        final StringBuilder queryString = new StringBuilder(
                "select  a from CycleMasterEntity a where a.cycleId=:cycleId");
        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("cycleId", cycleId);
        return (CycleMasterEntity) query.getSingleResult();
    }

    @Override
    public Date getCutDateByCcnId(Long ccnId) {
        // TODO Auto-generated method stub

        final StringBuilder queryString = new StringBuilder(
                "select  a.cutCutoffDate from TbWaterCutOffEntity a where a.cutCcnId=:ccnId order by cutCutoffDate desc");
        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("ccnId", ccnId);
        query.setMaxResults(1);
        try {
            return (Date) query.getSingleResult();
        } catch (NoResultException e) {
            LOGGER.error("NO Record for Meter reading validation done for csidn:" + ccnId, e);
            return null;
        }

    }

    @Override
    public List<Object[]> findCsCcnNumFamilyConnection(WtMeterReadingDetDTO wtMrDTO) {

        // TODO Auto-generated method stub
        final StringBuilder queryString = new StringBuilder(
                "SELECT a.cs_id,a.cs_ccn,a.CS_COD_DWZID3,a.CUT_STATUS,a.CS_CCNSTATUS,b.BM_BILL_APPROVED FROM \r\n" + 
                        "(SELECT a.cs_id,a.cs_ccn, b.CS_LINK_CS_ID,a.CUT_STATUS,a.CS_CCNSTATUS,a.CS_COD_DWZID3\r\n" +
                "FROM tb_wt_csmr_info A    LEFT JOIN (SELECT DISTINCT COALESCE(CS_LINK_CS_ID, 0) AS CS_LINK_CS_ID    \r\n" + 
                        "FROM TB_WT_CSMR_INFO WHERE COALESCE(CS_LINK_CS_ID, 0) > 0) B ON a.CS_ID = b.CS_LINK_CS_ID\r\n" +
                        "WHERE loc_id =:locId AND cs_cod_dwzid1 =:zone AND fq_id =:fqId AND CS_LINK IS NULL\r\n" +
                "AND cs_cod_dwzid2 =:binder AND b.CS_LINK_CS_ID IS NOT NULL AND A.CS_CCN is not null) a left join\r\n" + 
                "(SELECT cs_id,bm_cycle_id,bm_year,BM_BILL_APPROVED FROM tb_wt_bill_mas WHERE bm_cycle_id =:cycle\r\n" + 
                " AND bm_year =:fyId and isdeleted=:isDeletedFlag and BM_BILL_APPROVED<>:billApproveFlag) b  on a.cs_id=b.cs_id \r\n" + 
                " left join (SELECT cs_id,bm_cycle_id,bm_year,BM_BILL_APPROVED FROM tb_wt_bill_mas WHERE bm_cycle_id =:cycle\r\n" + 
                " AND bm_year =:fyId and isdeleted=:isDeletedFlag  and BM_BILL_APPROVED=:billApproveFlag) c  on a.cs_id=c.cs_id \r\n" + 
                " where c.cs_id is null order by a.CS_COD_DWZID3 desc");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("locId", wtMrDTO.getWardZone1());
        query.setParameter("zone", wtMrDTO.getWardZone2());
        query.setParameter("binder", wtMrDTO.getWardZone3());
        query.setParameter("cycle", wtMrDTO.getCycle());
        query.setParameter("fyId", wtMrDTO.getFinYear());
        query.setParameter("fqId", wtMrDTO.getFrquency());
        query.setParameter("isDeletedFlag", "N"); // Performance Fix Bind Results
        query.setParameter("billApproveFlag", "Y"); // Performance Fix Bind Results
        List<Object[]> resultList = query.getResultList();

        return resultList;

    }

    @Override
    public List<String> findCsCcnNumFamilyConnectionMterReadg(WtMeterReadingDetDTO wtMrDTO) {

        // TODO Auto-generated method stub
        final StringBuilder queryString = new StringBuilder(
                "SELECT b.cs_id,b.cs_ccn,b.CS_COD_DWZID3,b.CUT_STATUS,b.CS_CCNSTATUS,BM_BILL_APPROVED FROM (SELECT cs_id,bm_cycle_id,bm_year,BM_BILL_APPROVED FROM tb_wt_bill_mas WHERE bm_cycle_id =:cycle AND bm_year =:fqId and isdeleted='N') a right join\r\n"
                        +
                        "(SELECT a.cs_id,a.cs_ccn, b.CS_LINK_CS_ID,a.CUT_STATUS,a.CS_CCNSTATUS, a.CS_COD_DWZID3\r\n" +
                        "FROM tb_wt_csmr_info A\r\n" +
                        "LEFT JOIN (SELECT DISTINCT COALESCE(CS_LINK_CS_ID, 0) AS CS_LINK_CS_ID\r\n" +
                        "FROM TB_WT_CSMR_INFO WHERE COALESCE(CS_LINK_CS_ID, 0) > 0) B ON a.CS_ID = b.CS_LINK_CS_ID\r\n" +
                        "WHERE loc_id =:locId AND cs_cod_dwzid1 =:zone AND fq_id =:fyId AND CS_LINK IS NULL\r\n" +
                        "AND cs_cod_dwzid2 =:binder AND b.CS_LINK_CS_ID IS NOT NULL ) b on a.cs_id=b.cs_id");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("locId", wtMrDTO.getWardZone1());
        query.setParameter("zone", wtMrDTO.getWardZone2());
        query.setParameter("binder", wtMrDTO.getWardZone3());
        query.setParameter("cycle", wtMrDTO.getCycle());
        query.setParameter("fyId", wtMrDTO.getFinYear());
        query.setParameter("fqId", wtMrDTO.getFrquency());
        List<String> resultList = query.getResultList();

        return resultList;

    }

    @Override
    public List<Object[]> findCsCcnNumIndividualConnection(WtMeterReadingDetDTO wtMrDTO) {

        // TODO Auto-generated method stub
        final StringBuilder queryString = new StringBuilder(
                "SELECT a.cs_id,a.cs_ccn,a.CS_COD_DWZID3,a.CUT_STATUS,a.CS_CCNSTATUS,b.BM_BILL_APPROVED FROM \r\n" + 
                        "(SELECT a.cs_id,a.cs_ccn, b.CS_LINK_CS_ID,a.CUT_STATUS,a.CS_CCNSTATUS, a.CS_COD_DWZID3\r\n" +
                "FROM tb_wt_csmr_info A    LEFT JOIN (SELECT DISTINCT COALESCE(CS_LINK_CS_ID, 0) AS CS_LINK_CS_ID    \r\n" + 
                        "FROM TB_WT_CSMR_INFO WHERE COALESCE(CS_LINK_CS_ID, 0) > 0) B ON a.CS_ID = b.CS_LINK_CS_ID\r\n" +
                        "WHERE loc_id =:locId AND cs_cod_dwzid1 =:zone AND fq_id =:fqId AND CS_LINK IS NULL and isdeleted=:isDeletedFlag \r\n" +
                "AND cs_cod_dwzid2 =:binder AND b.CS_LINK_CS_ID IS  NULL AND A.CS_CCN is not null) a left join\r\n" + 
                "(SELECT cs_id,bm_cycle_id,bm_year,BM_BILL_APPROVED FROM tb_wt_bill_mas WHERE bm_cycle_id =:cycle\r\n" + 
                " AND bm_year =:fyId and isdeleted=:isDeletedFlag and BM_BILL_APPROVED<>:billApproveFlag) b  on a.cs_id=b.cs_id \r\n" + 
                " left join (SELECT cs_id,bm_cycle_id,bm_year,BM_BILL_APPROVED FROM tb_wt_bill_mas WHERE bm_cycle_id =:cycle\r\n" + 
                " AND bm_year =:fyId and isdeleted=:isDeletedFlag  and BM_BILL_APPROVED=:billApproveFlag) c  on a.cs_id=c.cs_id \r\n" + 
                " where c.cs_id is null order by a.CS_COD_DWZID3 desc");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("locId", wtMrDTO.getWardZone1());
        query.setParameter("zone", wtMrDTO.getWardZone2());
        query.setParameter("binder", wtMrDTO.getWardZone3());
        query.setParameter("cycle", wtMrDTO.getCycle());
        query.setParameter("fyId", wtMrDTO.getFinYear());
        query.setParameter("fqId", wtMrDTO.getFrquency());
        query.setParameter("isDeletedFlag", "N"); // Performance Fix Bind Results
        query.setParameter("billApproveFlag", "Y"); // Performance Fix Bind Results
        List<Object[]> resultList = query.getResultList();

        return resultList;
    }

    @Override
    public List<String> findCsCcnNumIndividualConnectionMterReadg(WtMeterReadingDetDTO wtMrDTO) {

        // TODO Auto-generated method stub
        final StringBuilder queryString = new StringBuilder(
                "SELECT b.cs_ccn FROM (SELECT cmr_ccn_id,cmr_cycle_id,cmr_fy_id  FROM tb_wt_meter_reading WHERE cmr_cycle_id =:cycle AND cmr_fy_id =:fyId) a,\r\n"
                        +
                        "(SELECT a.cs_id,a.cs_ccn, b.CS_LINK_CS_ID, a.CS_COD_DWZID3\r\n" +
                        "FROM tb_wt_csmr_info A \r\n" +
                        "LEFT JOIN (SELECT DISTINCT COALESCE(CS_LINK_CS_ID, 0) AS CS_LINK_CS_ID\r\n" +
                        "FROM TB_WT_CSMR_INFO WHERE COALESCE(CS_LINK_CS_ID, 0) > 0) B ON a.CS_ID = b.CS_LINK_CS_ID\r\n" +
                        "WHERE     loc_id =:locId AND cs_cod_dwzid1 =:zone AND fq_id =:fqId AND CS_LINK IS NULL\r\n" +
                        "AND cs_cod_dwzid2 =:binder AND b.CS_LINK_CS_ID IS NULL ) b WHERE cmr_cycle_id =:cycle AND cmr_fy_id =:fyId\r\n"
                        +
                        "and a.cmr_ccn_id=b.cs_id \r\n" +
                        "");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("locId", wtMrDTO.getWardZone1());
        query.setParameter("zone", wtMrDTO.getWardZone2());
        query.setParameter("binder", wtMrDTO.getWardZone3());
        query.setParameter("cycle", wtMrDTO.getCycle());
        query.setParameter("fyId", wtMrDTO.getFinYear());
        query.setParameter("fqId", wtMrDTO.getFrquency());
        List<String> resultList = query.getResultList();

        return resultList;
    }





    @Override
    public List<WtMtrDetEntity> fetch12CycleMeterReadingRecords(Long ccnId, Long cmrId,int maxLimit) {
        // TODO Auto-generated method stub

        if (cmrId == null) {
            cmrId = 0l;
        }
        final StringBuilder queryString = new StringBuilder(
                "select mr from WtMtrDetEntity mr where mr.cmrCcnId=:ccnId and mr.isDeleted=:isDeletedFlag and mr.cmrId not in (:cmrId) order by cmrLstReadingDate desc");
        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("ccnId", ccnId);
        query.setParameter("cmrId", cmrId);
        query.setParameter("isDeletedFlag", "N");//Performance Fix Bind Results
        query.setMaxResults(maxLimit);
        return query.getResultList();
    }

    @Override
    public List<Object[]> findCcnNumFamilyConnectionWithMeterReading(WtMeterReadingDetDTO wtMrDTO) {
        // change query
        // TODO Auto-generated method stub
        final StringBuilder queryString = new StringBuilder(
                "SELECT B.CS_CCN, B.CS_COD_DWZID3, BM_IDNO\r\n" +
                        "  FROM TB_WT_METER_READING A,\r\n" +
                        "       (SELECT A.CS_ID,\r\n" +
                        "               A.CS_CCN,\r\n" +
                        "               B.CS_LINK_CS_ID,\r\n" +
                        "               A.CS_COD_DWZID3\r\n" +
                        "          FROM TB_WT_CSMR_INFO A\r\n" +
                        "               LEFT JOIN\r\n" +
                        "               (SELECT DISTINCT COALESCE(CS_LINK_CS_ID, 0) AS CS_LINK_CS_ID\r\n" +
                        "                  FROM TB_WT_CSMR_INFO\r\n" +
                        "                 WHERE COALESCE(CS_LINK_CS_ID, 0) > 0) B\r\n" +
                        "                  ON A.CS_ID = B.CS_LINK_CS_ID\r\n" +
                        "         WHERE     A.LOC_ID = :LOCID\r\n" +
                        "               AND A.CS_COD_DWZID1 = :ZONE\r\n" +
                        "               AND A.FQ_ID = :FQID\r\n" +
                        "               AND A.CS_LINK IS NULL\r\n" +
                        "               AND A.CS_COD_DWZID2 = :BINDER\r\n" +
                        "               AND B.CS_LINK_CS_ID IS NOT NULL) B,\r\n" +
                        "       TB_WT_BILL_MAS C\r\n" +
                        " WHERE     CMR_CYCLE_ID = :CYCLE\r\n" +
                        "       AND CMR_FY_ID = :FYID\r\n" +
                        "       AND A.CMR_CCN_ID = B.CS_ID\r\n" +
                        "       AND B.CS_ID = C.CS_ID\r\n" +
                        "       AND C.BM_BILL_APPROVED <> 'Y'\r\n" +
                        "       AND C.BM_CMR_ID = A.CMR_ID\r\n" +
                        "       AND A.ISDELETED <> 'Y'\r\n" +
                        "       AND C.ISDELETED <> 'Y' order by B.CS_COD_DWZID3 asc");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("LOCID", wtMrDTO.getWardZone1());
        query.setParameter("ZONE", wtMrDTO.getWardZone2());
        query.setParameter("BINDER", wtMrDTO.getWardZone3());
        query.setParameter("CYCLE", wtMrDTO.getCycle());
        query.setParameter("FYID", wtMrDTO.getFinYear());
        query.setParameter("FQID", wtMrDTO.getFrquency());
        List<Object[]> resultList = query.getResultList();

        return resultList;

    }

    @Override
    public List<Object[]> findCcnNumIndividualConnectionWithMeterReading(WtMeterReadingDetDTO wtMrDTO) {

        final StringBuilder queryString = new StringBuilder(
                "SELECT B.CS_CCN, B.CS_COD_DWZID3, BM_IDNO\r\n" +
                        "  FROM TB_WT_METER_READING A,\r\n" +
                        "       (SELECT A.CS_ID,\r\n" +
                        "               A.CS_CCN,\r\n" +
                        "               B.CS_LINK_CS_ID,\r\n" +
                        "               A.CS_COD_DWZID3\r\n" +
                        "          FROM TB_WT_CSMR_INFO A\r\n" +
                        "               LEFT JOIN\r\n" +
                        "               (SELECT DISTINCT COALESCE(CS_LINK_CS_ID, 0) AS CS_LINK_CS_ID\r\n" +
                        "                  FROM TB_WT_CSMR_INFO\r\n" +
                        "                 WHERE COALESCE(CS_LINK_CS_ID, 0) > 0) B\r\n" +
                        "                  ON A.CS_ID = B.CS_LINK_CS_ID\r\n" +
                        "         WHERE     A.LOC_ID = :LOCID\r\n" +
                        "               AND A.CS_COD_DWZID1 = :ZONE\r\n" +
                        "               AND A.FQ_ID = :FQID\r\n" +
                        "               AND A.CS_LINK IS NULL\r\n" +
                        "               AND A.CS_COD_DWZID2 = :BINDER\r\n" +
                        "               AND B.CS_LINK_CS_ID IS NULL) B,\r\n" +
                        "       TB_WT_BILL_MAS C\r\n" +
                        " WHERE     CMR_CYCLE_ID = :CYCLE\r\n" +
                        "       AND CMR_FY_ID = :FYID\r\n" +
                        "       AND C.BM_YEAR = CMR_FY_ID\r\n" +
                        "       AND C.BM_CYCLE_ID = CMR_CYCLE_ID\r\n" +
                        "       AND A.CMR_CCN_ID = B.CS_ID\r\n" +
                        "       AND B.CS_ID = C.CS_ID\r\n" +
                        "       AND C.BM_BILL_APPROVED <> 'Y'\r\n" +
                        "       AND C.ISDELETED <> 'Y' order by B.CS_COD_DWZID3 asc");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("LOCID", wtMrDTO.getWardZone1());
        query.setParameter("ZONE", wtMrDTO.getWardZone2());
        query.setParameter("BINDER", wtMrDTO.getWardZone3());
        query.setParameter("CYCLE", wtMrDTO.getCycle());
        query.setParameter("FYID", wtMrDTO.getFinYear());
        query.setParameter("FQID", wtMrDTO.getFrquency());
        List<Object[]> resultList = query.getResultList();

        return resultList;
    }

    // fetching latest meter reading for edit
    @Override
    public List<Object[]> findWaterMeterReadingByCcn(WtMeterReadingDetDTO entityDTO) {

        final StringBuilder queryString = new StringBuilder("                                           SELECT A.CS_ID,\r\n" +
                "                               A.CS_CCN,\r\n" +
                "                               A.CS_CCNSTATUS,\r\n" +
                "                               A.CS_ESWATERREQ,\r\n" +
                "                               A.CS_METER_ID,\r\n" +
                "                               A.FQ_ID,\r\n" +
                "                               A.CS_COD_DWZID2,\r\n" +
                "                               A.CS_COD_DWZID3,\r\n" +
                "                               C.CMR_CCN_ID,\r\n" +
                "                               C.CMR_ID,\r\n" +
                "                               C.CMR_LST_RDG,\r\n" +
                "                               C.CMR_LST_RDG_DATE,\r\n" +
                "                               C.CMR_CYCLE_ID,\r\n" +
                "                               C.CMR_CPD_GAP,\r\n" +
                "                               C.CMR_CPD_MTRSTATUS,\r\n" +
                "                               B.MM_INITIAL_READING,\r\n" +
                "                               B.MM_INSTALL_DATE,\r\n" +
                "                               C.CMR_CMS_ID,\r\n" +
                "                               A.CS_NAME,\r\n" +
                "                               A.CS_MNAME,\r\n" +
                "                               A.CS_LNAME,\r\n" +
                "                               A.CS_EMAIL,\r\n" +
                "                               A.CS_NOOFUSERS,\r\n" +
                "                               A.CS_NOOFTAPS,\r\n" +
                "                               A.CS_METEREDCCN,\r\n" +
                "                               A.CS_CCNSIZE,\r\n" +
                "                               A.CS_NO_OF_FAMILIES,\r\n" +
                "                               A.CS_RATE_CODE,\r\n" +
                "                               A.BILLING_RULE,\r\n" +
                "                               A.CS_TRM_GROUP1,\r\n" +
                "                               A.CS_TRM_GROUP2,\r\n" +
                "                               A.CS_TRM_GROUP3,\r\n" +
                "                               A.CS_TRM_GROUP4,\r\n" +
                "                               A.CS_TRM_GROUP5,\r\n" +
                "                               A.GROUP_CATEGORY,\r\n" +
                "                               A.GROUP_CODE,\r\n" +
                "                               A.NO_OF_FLATS,\r\n" +
                "                               C.CMR_NOOFDAYS,\r\n" +
                "                               B.MM_OWNERSHIP,\r\n" +
                "                               A.SLUM_N_NSLUM,\r\n" +
                "                               A.SEWERAGE_CHR_ALWD,\r\n" +
                "                               A.CUT_STATUS,\r\n" +
                "                               C.CMR_FY_ID,\r\n" +
                "                               C.CMR_PREV_RDG_DATE,\r\n" +
                "                               C.CMR_PREV_RDG,\r\n" +
                "                               C.CMR_CONSUMPTION,\r\n" +
                "                               C.EXTRA_CONSUMPTION,\r\n" +
                "                               D.BM_IDNO,\r\n" +
                "                               C.CMR_LST_RDG_DAYS2,\r\n" +
                "                               A.CS_QUOTA_KL,\r\n" +
                "                               C.C01FLAG,\r\n" +
                "                               D.BM_BILL_APPROVED,\r\n" +
                "                               C.CMR_WTP,\r\n" +
                "                               A.CS_FROMDT,\r\n" +
                "                               A.CS_TODT\r\n" +
                "                          FROM TB_WT_METER_MAS B,\r\n" +
                "                               TB_WT_CSMR_INFO A\r\n" +
                "                               LEFT JOIN TB_WT_METER_READING C ON C.CMR_CCN_ID = A.CS_ID\r\n" +
                "                               LEFT JOIN TB_WT_BILL_MAS D ON D.BM_CMR_ID = C.CMR_ID\r\n" +
                "                         WHERE A.CS_CCN =:CSCCN \r\n" +
                "                               AND B.METER_ID = A.CS_METER_ID\r\n" +
                "                               AND D.BM_YEAR = CMR_FY_ID\r\n" +
                "                               AND D.BM_CYCLE_ID = CMR_CYCLE_ID\r\n" +
                "                               AND D.ISDELETED = 'N'\r\n" +
                "                               AND CMR_CYCLE_ID =:CYCLE   \r\n" +
                "                               AND A.CS_COD_DWZID1 =:ZONE \r\n" +
                "                               AND A.FQ_ID =:FQID \r\n" +
                "                               AND A.CS_COD_DWZID2 =:BINDER \r\n" +
                "                               AND CMR_FY_ID =:FYID \r\n" +
                "                               AND D.BM_CMR_ID = C.CMR_ID\r\n" +
                "                               ORDER BY C.CMR_LST_RDG_DATE DESC\r\n" +
                "                         LIMIT 1");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("CSCCN", entityDTO.getCsCcn());
        query.setParameter("ZONE", entityDTO.getWardZone2());
        query.setParameter("BINDER", entityDTO.getWardZone3());
        query.setParameter("CYCLE", entityDTO.getCycle());
        query.setParameter("FYID", entityDTO.getFinYear());
        query.setParameter("FQID", entityDTO.getFrquency());
        return query.getResultList();
    }

    // updates meter reading based on meter reading id
    @Override
    public void updateMeterReading(WtMtrDetEntity wtMtrDetEntity, Organisation organisation) {
        final StringBuilder queryString = new StringBuilder(
                "UPDATE TB_WT_METER_READING\r\n" +
                        "   SET CMR_CPD_GAP = :CMR_CPD_GAP,\r\n" +
                        "       CMR_CONSUMPTION = :CMR_CONSUMPTION,\r\n" +
                        "       CMR_NOOFDAYS = :CMR_NOOFDAYS,\r\n" +
                        "       CMR_CPD_MTRSTATUS = :CMR_CPD_MTRSTATUS,\r\n" +
                        "       CMR_LST_RDG = :CMR_LST_RDG,\r\n" +
                        "       CMR_LST_RDG_DATE = :CMR_LST_RDG_DATE,\r\n" +
                        "       C01FLAG = :C01FLAG,\r\n" +
                        "       UPDATED_BY = :UPDATED_BY,\r\n" +
                        "       UPDATED_DATE = :UPDATED_DATE,\r\n" +
                        "       EXTRA_CONSUMPTION = :EXTRA_CONSUMPTION\r\n" + //Defect #75475 new column added to set
                        " WHERE     ORGID = :ORGID\r\n" +
                        "       AND CMR_CYCLE_ID = :CMR_CYCLE_ID\r\n" +
                        "       AND CMR_ID = :CMR_ID\r\n" +
                        "       AND CMR_CCN_ID = :CMR_CCN_ID");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("ORGID", organisation.getOrgid());
        query.setParameter("CMR_CYCLE_ID", wtMtrDetEntity.getCmrCycleId());
        query.setParameter("CMR_ID", wtMtrDetEntity.getCmrId());
        query.setParameter("CMR_CCN_ID", wtMtrDetEntity.getCmrCcnId());
        query.setParameter("CMR_CPD_GAP", wtMtrDetEntity.getCpdGap());
        query.setParameter("CMR_CONSUMPTION", wtMtrDetEntity.getCmrConsumption());
        query.setParameter("CMR_NOOFDAYS", wtMtrDetEntity.getCmrNoOfDays());
        query.setParameter("CMR_CPD_MTRSTATUS", wtMtrDetEntity.getCpdMetStatus());
        query.setParameter("CMR_LST_RDG", wtMtrDetEntity.getCmrLstRdg());
        query.setParameter("CMR_LST_RDG_DATE", wtMtrDetEntity.getCmrLstReadingDate());
        query.setParameter("C01FLAG", wtMtrDetEntity.getC01Flag());
        query.setParameter("UPDATED_BY", wtMtrDetEntity.getUpdatedBy());
        query.setParameter("UPDATED_DATE", new Date());// set current date
        query.setParameter("EXTRA_CONSUMPTION", wtMtrDetEntity.getExtraConsumption());

        try {
            query.executeUpdate();
        } catch (Exception e) {
            LOGGER.error("Exception in update meter reading", e);
            throw new FrameworkException(e);
        }
    }

    @Override
    public Object[] getCutDateandCutIdByCcnId(Long ccnId, Date mrDate) {
        final StringBuilder queryString = new StringBuilder(
                "select  a.cutCutoffDate,a.cutId,a.cutReasonAqId,a.cutCutOffRdg,a.cutMeterId  from TbWaterCutOffEntity a where a.cutCcnId=:ccnId and a.IsDeleted='N' and  a.cutCutoffDate<=:mrDate and (a.aprvFlag=:flag or a.aprvFlag is null) order by cutCutoffDate desc");
        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("ccnId", ccnId);
        query.setParameter("mrDate", mrDate);
        query.setParameter("flag", MainetConstants.FlagA);
        query.setMaxResults(1);
        try {
            return (Object[]) query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    @Override
    public Object[] getRestoreDataByCutId(Long cutid, Date mrDate) {
        // TODO Auto-generated method stub
        final StringBuilder queryString = new StringBuilder(
                "SELECT ct.restReasonAq8Id,ct.restRestoreDate,ct.restRestoreRdg from TbWaterRestorationEntity ct where ct.restCutId=:cutid and ct.IsDeleted='N' and ct.restRestoreDate<=:mrDate and (ct.aprvFlag=:flag or ct.aprvFlag is null) order by ct.restRestoreDate desc");
        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("cutid", cutid);
        query.setParameter("mrDate", mrDate);
        query.setParameter("flag", MainetConstants.FlagA);
        query.setMaxResults(1);
        try {
            return (Object[]) query.getSingleResult();
        } catch (NoResultException e) {
            LOGGER.error("NO Record for  cutid:" + cutid, e);
            return null;
        }
    }

    @Override
    public List<Object[]> getMeterReadingDetailsOnEdit(String csCcn, Long locId) {
        final StringBuilder queryString = new StringBuilder("SELECT A.CS_ID, A.CS_CCN,\r\n" +
                "                                               A.CS_CCNSTATUS,\r\n" +
                "                                               A.FQ_ID,\r\n" +
                "                                               A.CS_COD_DWZID1,\r\n" +
                "                                               A.CS_COD_DWZID2, \r\n" +
                "                                               A.LOC_ID,\r\n" +
                "                                               C.CMR_FY_ID,\r\n" +
                "                                               C.CMR_CYCLE_ID,\r\n" +
                "                                               A.CS_LINK, \r\n" +
                "                                               D.BM_BILL_APPROVED \r\n" +    //Bill Approval Flag updated to fix Defect75475
                "                                          FROM \r\n" +
                "                                               TB_WT_CSMR_INFO A\r\n" +
                "                                               LEFT JOIN TB_WT_METER_READING C ON C.CMR_CCN_ID = A.CS_ID\r\n" +
                "                                               LEFT JOIN TB_WT_BILL_MAS D ON D.CS_ID = A.CS_ID\r\n" +
                "                                         WHERE     A.CS_CCN =:CSCCN \r\n" +
                "                                               AND D.BM_YEAR = CMR_FY_ID\r\n" +
                "                                               AND D.BM_CYCLE_ID = CMR_CYCLE_ID\r\n" +
                "                                               AND D.ISDELETED = 'N' AND A.LOC_ID=:locId \r\n" +
                "                                        ORDER BY C.CMR_ID DESC\r\n" +
                "                                         LIMIT 1");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("CSCCN", csCcn);
        query.setParameter("locId", locId);
        return query.getResultList();
    }

    @Override
    public String findBmApprFlagByCsId(Long ccnId) {
        final StringBuilder queryString = new StringBuilder(
                "select b.BM_BILL_APPROVED from tb_wt_bill_mas b where b.ISDELETED='N' and b.BM_CMR_ID=\r\n" +
                        "(select max(mr.CMR_ID) from tb_wt_meter_reading mr where mr.CMR_CCN_ID=:ccnId and mr.ISDELETED=:isDeletedFlag\r\n" +
                        ")");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("ccnId", ccnId);
        query.setParameter("isDeletedFlag", "N");
        query.setMaxResults(1);
        try {
            return (String) query.getSingleResult();
        } catch (NoResultException e) {
            LOGGER.error("NO Record for Meter reading validation done for csidn:" + ccnId);
            return null;
        }
    }

    @Override
    public List<Object[]> fetchBinderByWard(Long locId) {
        // TODO Auto-generated method stub
        final StringBuilder queryString = new StringBuilder(
                "select distinct a.binderId,a.binderNum  from WardWiseMappinEntity a where a.locId=:locId ");
        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("locId", locId);

        try {
            return query.getResultList();
        } catch (Exception e) {
            LOGGER.error("Exception in fetching Binder By Ward", e);
            throw new FrameworkException("Exception in fetching Binder By Ward", e);
        }
    }

	@Override
	public Object[] findC10MokGapConsumptionForQuarter(WtMeterReadingDetDTO entityDTO) {
		Object[] data = null;
        final StringBuilder queryString = new StringBuilder("SELECT CMR_CONSUMPTION, CMR_NOOFDAYS\r\n" +
                "  FROM (SELECT *\r\n" +
                "          FROM TB_WT_METER_READING\r\n" +
                "         WHERE isDeleted='N' and CMR_CCN_ID = (SELECT CS_ID\r\n" +
                "                               FROM TB_WT_CSMR_INFO\r\n" +
                "                              WHERE CS_CCN =:csCcn) ORDER BY CMR_LST_RDG_DATE DESC LIMIT 4) A\r\n" +
                " WHERE A.CMR_CPD_MTRSTATUS=:mokId AND A.CMR_ID NOT IN (:cmrId) ORDER BY A.CMR_LST_RDG_DATE DESC LIMIT 1 ");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("csCcn", entityDTO.getCsCcn());
        query.setParameter("mokId", entityDTO.getMokId());
        if (entityDTO.getCmrId() != null) {
            query.setParameter("cmrId", entityDTO.getCmrId());
        } else {
            query.setParameter("cmrId", 0);
        }

        // TODO Auto-generated method stub

        List<Object[]> retList = query.getResultList();

        if (retList != null && !retList.isEmpty()) {
            Object[] result = (Object[]) retList.get(0);
            return result;
        } else
            return data;

	}
       
	@Override
	public List<TbWtCsmrInfoEntity> fetchChildConnectionsByParent(String csCcn) {

		final StringBuilder queryString = new StringBuilder( "select ci from TbWtCsmrInfoEntity ci where ci.csLink=:csCcn order by csCcn ");
		final Query query = entityManager.createQuery(queryString.toString());
		query.setParameter("csCcn", csCcn);

		try {
			return query.getResultList();
		} catch (Exception e) {
			LOGGER.error("Exception in fetching for child conecctions with status", e);
			throw new FrameworkException("Exception in fetching for child conecctions with status", e);
		}
	}
	
	@Override
    public List<BigInteger> get12MonCyclesForSlumForDateToApply(WtMeterReadingDetDTO entityDTO,String dateToApply100PerConsum) {
        // TODO Auto-generated method stub

        final StringBuilder queryString = new StringBuilder(" select CMR_CPD_MTRSTATUS from tb_wt_meter_reading where\r\n"
                +
                " CMR_CCN_ID=:csidn and ISDELETED='N' and cmr_lst_rdg_date >=:dateToApply100PerConsum order by cmr_lst_rdg_date desc limit 12");
        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("csidn", entityDTO.getCmrCcnId());
        query.setParameter("dateToApply100PerConsum", dateToApply100PerConsum);
        List<BigInteger> resultList = query.getResultList();
        return resultList;
    }
	
	 @Override
	    public List<BigInteger> get4QuaCyclesForSlumForDateToApply(WtMeterReadingDetDTO entityDTO , String dateToApply100PerConsum) {
	        // TODO Auto-generated method stub

	        final StringBuilder queryString = new StringBuilder(" select CMR_CPD_MTRSTATUS from tb_wt_meter_reading where\r\n"
	                +
	                " CMR_CCN_ID=:csidn  and ISDELETED='N'  and cmr_lst_rdg_date >=:dateToApply100PerConsum  order by cmr_lst_rdg_date desc limit 4");
	        final Query query = entityManager.createNativeQuery(queryString.toString());
	        query.setParameter("csidn", entityDTO.getCmrCcnId());
	        query.setParameter("dateToApply100PerConsum", dateToApply100PerConsum);
	        List<BigInteger> resultList = query.getResultList();
	        return resultList;
	    }
	 
	 @Override
	    public List<BigInteger> get6MonCyclesForNonSlumForDateToApply(WtMeterReadingDetDTO entityDTO , String dateToApply100PerConsum) {
	        // TODO Auto-generated method stub
	        final StringBuilder queryString = new StringBuilder(" select CMR_CPD_MTRSTATUS from tb_wt_meter_reading where\r\n"
	                +
	                " CMR_CCN_ID=:csidn  and ISDELETED='N' and cmr_lst_rdg_date >=:dateToApply100PerConsum  order by cmr_lst_rdg_date desc limit 6");
	        final Query query = entityManager.createNativeQuery(queryString.toString());
	        query.setParameter("csidn", entityDTO.getCmrCcnId());
	        query.setParameter("dateToApply100PerConsum", dateToApply100PerConsum);
	        List<BigInteger> resultList = query.getResultList();
	        return resultList;
	    }
	 
	 @Override
	    public List<BigInteger> get2QuaCyclesForNonSlumForDateToApply(WtMeterReadingDetDTO entityDTO , String dateToApply100PerConsum) {
	        // TODO Auto-generated method stub
	        final StringBuilder queryString = new StringBuilder(" select CMR_CPD_MTRSTATUS from tb_wt_meter_reading where\r\n"
	                +
	                " CMR_CCN_ID=:csidn  and ISDELETED='N' and cmr_lst_rdg_date >=:dateToApply100PerConsum   order by cmr_lst_rdg_date desc limit 2");
	        final Query query = entityManager.createNativeQuery(queryString.toString());
	        query.setParameter("csidn", entityDTO.getCmrCcnId());
	        query.setParameter("dateToApply100PerConsum", dateToApply100PerConsum);
	        List<BigInteger> resultList = query.getResultList();
	        return resultList;
	    }
	 
	 @Override
	    public List<String> fetchgroupCodeBygroupCategory(Long groupCategory) {
	        // TODO Auto-generated method stub
	        final StringBuilder queryString = new StringBuilder(
	                "select group_code\r\n" + 
	                "\r\n" + 
	                "from tb_wt_csmr_info where group_code is not null and group_code!=''\r\n" + 
	                "\r\n" + 
	                "and ISDELETED='N' and group_category=:groupCategory\r\n" + 
	                "\r\n" + 
	                "group by group_code");
	        final Query query = entityManager.createNativeQuery(queryString.toString());
	        query.setParameter("groupCategory", groupCategory);
	        return query.getResultList();
	    }
	 
	    @Override
	    public Object[] findMaxMeterReading(Long cmrMeterId,Long csId) {
	        // TODO Auto-generated method stub
	        final StringBuilder queryString = new StringBuilder(
	                "select a.CMR_LST_RDG,b.MM_MAX_READING from TB_WT_METER_READING  a, tb_wt_meter_mas b where a.CMR_METER_ID=b.METER_ID\r\n" + 
	                "and a.CMR_CCN_ID=:csId and a.CMR_METER_ID=:meterId and CMR_LST_RDG is not null and CMR_LST_RDG<>0 ORDER BY CMR_ID desc LIMIT 1");
	        final Query query = entityManager.createNativeQuery(queryString.toString());
	        query.setParameter("meterId", cmrMeterId);
	        query.setParameter("csId", csId);
	        try {
	            return (Object[]) query.getSingleResult();
	        } catch (Exception e) {
	            LOGGER.error("No data found in meter Reading for csId :" + csId +" meterId : "+ cmrMeterId, e);
	        }
	        return null;
	    }
	    
	    @Override
	    public List<WtMtrDetEntity> fetchLastYearMeterReadingRecords(Long ccnId, Long cmrId , Date currentReadingDate ,Date fromDate) {
	        // TODO Auto-generated method stub

	        if (cmrId == null) {
	            cmrId = 0l;
	        }
	        final StringBuilder queryString = new StringBuilder(
	                "select mr from WtMtrDetEntity mr where mr.cmrCcnId=:ccnId and mr.isDeleted=:isDeletedFlag and mr.cmrId not in (:cmrId) and mr.cmrLstReadingDate between :fromDate and :currentReadingDate  order by mr.cmrLstReadingDate desc");
	        final Query query = entityManager.createQuery(queryString.toString());
	        query.setParameter("ccnId", ccnId);
	        query.setParameter("cmrId", cmrId);
	        query.setParameter("currentReadingDate", currentReadingDate);
	        query.setParameter("fromDate", fromDate);
	        query.setParameter("isDeletedFlag", "N");//Performance Fix Bind Results
	     
	        return query.getResultList();
	    }
	    
	    @Override
	    public List<BigInteger> get6MonCyclesForSlumCommercialForDateToApply(WtMeterReadingDetDTO entityDTO , String dateToApply100PerConsum) {
	        // TODO Auto-generated method stub
	        final StringBuilder queryString = new StringBuilder(" select CMR_CPD_MTRSTATUS from tb_wt_meter_reading where\r\n"
	                +
	                " CMR_CCN_ID=:csidn  and ISDELETED='N' and cmr_lst_rdg_date >=:dateToApply100PerConsum  order by cmr_lst_rdg_date desc limit 6");
	        final Query query = entityManager.createNativeQuery(queryString.toString());
	        query.setParameter("csidn", entityDTO.getCmrCcnId());
	        query.setParameter("dateToApply100PerConsum", dateToApply100PerConsum);
	        List<BigInteger> resultList = query.getResultList();
	        return resultList;
	    }
	    
	    @Override
	    public List<BigInteger> get2QuaCyclesForSlumCommercialForDateToApply(WtMeterReadingDetDTO entityDTO , String dateToApply100PerConsum) {
	        // TODO Auto-generated method stub
	        final StringBuilder queryString = new StringBuilder(" select CMR_CPD_MTRSTATUS from tb_wt_meter_reading where\r\n"
	                +
	                " CMR_CCN_ID=:csidn  and ISDELETED='N' and cmr_lst_rdg_date >=:dateToApply100PerConsum   order by cmr_lst_rdg_date desc limit 2");
	        final Query query = entityManager.createNativeQuery(queryString.toString());
	        query.setParameter("csidn", entityDTO.getCmrCcnId());
	        query.setParameter("dateToApply100PerConsum", dateToApply100PerConsum);
	        List<BigInteger> resultList = query.getResultList();
	        return resultList;
	    }
}
