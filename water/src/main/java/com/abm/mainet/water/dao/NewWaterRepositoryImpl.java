package com.abm.mainet.water.dao;

import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.persistence.NoResultException;
import javax.persistence.Query;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dao.AbstractDAO;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.WardZoneBlockDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.payment.entity.PaymentTransactionMas;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.water.constant.QueryConstants;
import com.abm.mainet.water.domain.NeftReconcillationEntity;
import com.abm.mainet.water.domain.OldCcnAddressEntity;
import com.abm.mainet.water.domain.PaymentGateWayReconcillationCsvEntity;
import com.abm.mainet.water.domain.PlumberMaster;
import com.abm.mainet.water.domain.TbKCsmrInfoMH;
import com.abm.mainet.water.domain.TbKLinkCcn;
import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.domain.TbWTCsmrInfoEditEntity;
import com.abm.mainet.water.domain.TbWtCcnLinkInfo;
import com.abm.mainet.water.domain.TbWtCcnStatusQuotaInfo;
import com.abm.mainet.water.domain.TbWtCsmrAddEditEntity;
import com.abm.mainet.water.domain.TbWtCsmrAddEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.TbWtCsmrRoadTypes;
import com.abm.mainet.water.domain.TbWtCustomSmsEmailSendEntity;
import com.abm.mainet.water.domain.TbWtOldCcnMasterEntity;
import com.abm.mainet.water.domain.TbWtPriorbill;
import com.abm.mainet.water.domain.WtMeterReadingMasEntity;
import com.abm.mainet.water.dto.MeterReadingDTO;
import com.abm.mainet.water.dto.TbCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtCcnLinkInfoDTO;
import com.abm.mainet.water.dto.TbWtCcnStatusQuotaDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.WtMeterReadingDTO;
import com.abm.mainet.water.service.WaterServiceMapper;

/**
 * @author deepika.pimpale
 *
 */
@Primary @Repository
public class NewWaterRepositoryImpl extends AbstractDAO<TbKCsmrInfoMH>
        implements
        NewWaterRepository {

    @Resource
    private WaterServiceMapper waterServiceMapper;

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.rest.water.dao.WaterRepository#saveCsmrInfo(com
     * .abm.mainetservice.rest.water.entity.TbKCsmrInfoMH)
     */
    @Override
    public void saveCsmrInfo(final TbWtCsmrInfoEntity csmrInfo) {

        entityManager.persist(csmrInfo);

    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.rest.water.dao.NewWaterRepository#getVerifiedPlumberId (java.lang.String)
     */
    @Override
    public PlumberMaster getVerifiedPlumberId(final String plumNo) {
        PlumberMaster plumber = null;

        final Query query = entityManager
                .createQuery(
                        "SELECT m FROM PlumberMaster m,PlumberRenewalRegisterMaster r WHERE m.plumId=r.plum_id and m.plumLicNo =? AND (?  between m.plumLicFromDate and m.plumLicToDate or ? between r.rn_fromdate and r.rn_todate)");
        query.setParameter(1, plumNo);
        query.setParameter(2, new Date());
        query.setParameter(3, new Date());
        try {
            plumber = (PlumberMaster) query.getSingleResult();
        } catch (NoResultException e) {

        }
        return plumber;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.rest.water.dao.NewWaterRepository# getApplicantInformationById(long)
     */
    @Override
    public TbWtCsmrInfoEntity getApplicantInformationById(final long applicationId,
            final long orgId) {
        try {
            final Query query = entityManager
                    .createQuery("SELECT c FROM TbWtCsmrInfoEntity c WHERE c.apmApplicationId=? and c.orgId=?");
            query.setParameter(1, applicationId);
            query.setParameter(2, orgId);
            final TbWtCsmrInfoEntity master = (TbWtCsmrInfoEntity) query.getSingleResult();
            master.getOwnerList();
            return master;
        } catch (Exception e) {
            return null;
        }

    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.rest.water.dao.NewWaterRepository#updateCsmrInfo
     * (com.abm.mainetservice.rest.water.entity.TbKCsmrInfoMH)
     */
    @Override
    public void updateCsmrInfo(final TbWtCsmrInfoEntity master) {

        entityManager.merge(master);

    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.rest.water.dao.NewWaterRepository#getAvgConsumtionById (java.lang.Long, long)
     */
    @Override
    public Long getAvgConsumtionById(final Long instId, final long orgid) {
        // TODO Auto-generated method stub
        final Query query = entityManager
                .createQuery("SELECT i.instLitPerDay FROM InstituteEntity i "
                        + "WHERE i.instId =?  AND i.orgid=?");

        query.setParameter(1, instId);
        query.setParameter(2, orgid);
        final Long average = (Long) query.getSingleResult();
        return average;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.rest.water.dao.NewWaterRepository#getSlopeValueByLength (java.lang.Long, long)
     */
    @Override
    public Double getSlopeValueByLength(final Long rcLength, final Organisation org) {

        final Query query = entityManager
                .createQuery("SELECT s.spValue FROM SlopeMaster s "
                        + "WHERE ? between s.spFrom AND s.spTo AND s.orgId=?");

        query.setParameter(1, rcLength);
        query.setParameter(2, org);
        final Double slopeValue = (Double) query.getSingleResult();
        return slopeValue;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.rest.water.dao.NewWaterRepository#getDiameteSlab (java.lang.Double,
     * com.abm.mainet.common.domain.Organisation)
     */
    @Override
    public Double getDiameteSlab(final Double diameter, final Organisation organisation) {
        final Query query = entityManager
                .createQuery("SELECT d.cnsValue FROM DiameterEntity d "
                        + "WHERE ? between d.cnsFrom AND d.cnsTo AND d.orgId=?");

        query.setParameter(1, diameter);
        query.setParameter(2, organisation);
        final Double diameterSlab = (Double) query.getSingleResult();
        return diameterSlab;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.dao.NewWaterRepository# findWaterRecordsForMeterReading
     * (com.abm.mainet.water.dto.MeterReadingDTO)
     */
    // @Override
    public List<WtMeterReadingMasEntity> findWaterRecordsForMeterReading(
            WtMeterReadingDTO entityDTO, Long meteredtype,
            Date endDate) {

        final StringBuilder queryString = new StringBuilder(
                QueryConstants.WATER_MODULE_QUERY.METER_READING.METER_READING_DATAMAX);
        if ((entityDTO.getMeterType() != null)
                && entityDTO.getMeterType().equals(MainetConstants.FlagS)) {
            queryString.append(" ) ");
            queryString.append(" and s.csCcn=:csCcn ");
        }

        else {
            if (endDate != null) {
                queryString.append(" and d.mrdTo < :endDate ) ");
            } else {
                queryString.append(" ) ");
            }

            /*
             * if ((entityDTO.getWardZone1() != null) && (entityDTO.getWardZone1() > 0)) {
             * queryString.append(" and s.codDwzid1=:codDwzid1 "); } if ((entityDTO.getWardZone2() != null) &&
             * (entityDTO.getWardZone2() > 0)) { queryString.append(" and s.codDwzid2=:codDwzid2 "); } if
             * ((entityDTO.getWardZone3() != null) && (entityDTO.getWardZone3() > 0)) {
             * queryString.append(" and s.codDwzid3=:codDwzid3 "); } if ((entityDTO.getWardZone4() != null) &&
             * (entityDTO.getWardZone4() > 0)) { queryString.append(" and s.codDwzid4=:codDwzid4 "); } if
             * ((entityDTO.getWardZone5() != null) && (entityDTO.getWardZone5() > 0)) {
             * queryString.append(" and s.codDwzid5=:codDwzid5 "); } if ((entityDTO.getTariff1() != null) &&
             * (entityDTO.getTariff1() > 0)) { queryString.append(" and s.trmGroup1=:trmGroup1 "); } if ((entityDTO.getTariff2()
             * != null) && (entityDTO.getTariff2() > 0)) { queryString.append(" and s.trmGroup2=:trmGroup2 "); } if
             * ((entityDTO.getTariff3() != null) && (entityDTO.getTariff3() > 0)) {
             * queryString.append(" and s.trmGroup3=:trmGroup3 "); } if ((entityDTO.getTariff4() != null) &&
             * (entityDTO.getTariff4() > 0)) { queryString.append(" and s.trmGroup4=:trmGroup4 "); } if ((entityDTO.getTariff5()
             * != null) && (entityDTO.getTariff5() > 0)) { queryString.append(" and s.trmGroup5=:trmGroup5 "); } if
             * ((entityDTO.getConSize() != null) && (entityDTO.getConSize() > 0)) {
             * queryString.append(" and s.csCcnsize=:csCcnsize "); }
             */
        }
        final Query query = entityManager.createQuery(queryString.toString());

        query.setParameter("orgId", entityDTO.getOrgid());
        query.setParameter("csMeteredCcn", meteredtype);

        if ((entityDTO.getMeterType() != null)
                && entityDTO.getMeterType().equals(MainetConstants.FlagS)) {
            query.setParameter("csCcn", entityDTO.getCsCcn());
        } else {
            if (endDate != null) {
                query.setParameter("endDate", endDate);
            }
            /*
             * if ((entityDTO.getWardZone1() != null) && (entityDTO.getWardZone1() > 0)) { query.setParameter("codDwzid1",
             * entityDTO.getWardZone1()); } if ((entityDTO.getWardZone2() != null) && (entityDTO.getWardZone2() > 0)) {
             * query.setParameter("codDwzid2", entityDTO.getWardZone2()); } if ((entityDTO.getWardZone3() != null) &&
             * (entityDTO.getWardZone3() > 0)) { query.setParameter("codDwzid3", entityDTO.getWardZone3()); } if
             * ((entityDTO.getWardZone4() != null) && (entityDTO.getWardZone4() > 0)) { query.setParameter("codDwzid4",
             * entityDTO.getWardZone4()); } if ((entityDTO.getWardZone5() != null) && (entityDTO.getWardZone5() > 0)) {
             * query.setParameter("codDwzid5", entityDTO.getWardZone5()); } if ((entityDTO.getTariff1() != null) &&
             * (entityDTO.getTariff1() > 0)) { query.setParameter("trmGroup1", entityDTO.getTariff1()); } if
             * ((entityDTO.getTariff2() != null) && (entityDTO.getTariff2() > 0)) { query.setParameter("trmGroup2",
             * entityDTO.getTariff2()); } if ((entityDTO.getTariff3() != null) && (entityDTO.getTariff3() > 0)) {
             * query.setParameter("trmGroup3", entityDTO.getTariff3()); } if ((entityDTO.getTariff4() != null) &&
             * (entityDTO.getTariff4() > 0)) { query.setParameter("trmGroup4", entityDTO.getTariff4()); } if
             * ((entityDTO.getTariff5() != null) && (entityDTO.getTariff5() > 0)) { query.setParameter("trmGroup5",
             * entityDTO.getTariff5()); } if ((entityDTO.getConSize() != null) && (entityDTO.getConSize() > 0)) {
             * query.setParameter("csCcnsize", entityDTO.getConSize()); }
             */
        }
        @SuppressWarnings("unchecked")
        final List<WtMeterReadingMasEntity> result = query.getResultList();

        return result;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.dao.NewWaterRepository# findNewWaterRecordsForMeterReading
     * (com.abm.mainet.water.dto.MeterReadingDTO)
     */
    // @Override
    public List<Object[]> findNewWaterRecordsForMeterReading(
            final MeterReadingDTO entityDTO, final Long meteredtype) {

        final StringBuilder queryString = new StringBuilder(
                QueryConstants.WATER_MODULE_QUERY.METER_READING.NEW_METER_READING_DATAMAX);
        if ((entityDTO.getMeterType() != null)
                && entityDTO.getMeterType().equals(MainetConstants.FlagS)) {
            queryString.append(" and s.csCcn=:csCcn ");
        } else {
            if ((entityDTO.getWardZone1() != null) && (entityDTO.getWardZone1() > 0)) {
                queryString.append(" and s.codDwzid1=:codDwzid1 ");
            }
            if ((entityDTO.getWardZone2() != null) && (entityDTO.getWardZone2() > 0)) {
                queryString.append(" and s.codDwzid2=:codDwzid2 ");
            }
            if ((entityDTO.getWardZone3() != null) && (entityDTO.getWardZone3() > 0)) {
                queryString.append(" and s.codDwzid3=:codDwzid3 ");
            }
            if ((entityDTO.getWardZone4() != null) && (entityDTO.getWardZone4() > 0)) {
                queryString.append(" and s.codDwzid4=:codDwzid4 ");
            }
            if ((entityDTO.getWardZone5() != null) && (entityDTO.getWardZone5() > 0)) {
                queryString.append(" and s.codDwzid5=:codDwzid5 ");
            }

            if ((entityDTO.getTariff1() != null) && (entityDTO.getTariff1() > 0)) {
                queryString.append(" and s.trmGroup1=:trmGroup1 ");
            }
            if ((entityDTO.getTariff2() != null) && (entityDTO.getTariff2() > 0)) {
                queryString.append(" and s.trmGroup2=:trmGroup2 ");
            }
            if ((entityDTO.getTariff3() != null) && (entityDTO.getTariff3() > 0)) {
                queryString.append(" and s.trmGroup3=:trmGroup3 ");
            }
            if ((entityDTO.getTariff4() != null) && (entityDTO.getTariff4() > 0)) {
                queryString.append(" and s.trmGroup4=:trmGroup4 ");
            }
            if ((entityDTO.getTariff5() != null) && (entityDTO.getTariff5() > 0)) {
                queryString.append(" and s.trmGroup5=:trmGroup5 ");
            }
            if ((entityDTO.getConSize() != null) && (entityDTO.getConSize() > 0)) {
                queryString.append(" and s.csCcnsize=:csCcnsize ");
            }
        }

        final Query query = entityManager.createQuery(queryString.toString());

        query.setParameter("orgId", entityDTO.getOrgid());
        query.setParameter("csMeteredccn", meteredtype);

        if ((entityDTO.getMeterType() != null)
                && entityDTO.getMeterType().equals(MainetConstants.FlagS)) {
            query.setParameter("csCcn", entityDTO.getCsCcn());
        } else {
            if ((entityDTO.getWardZone1() != null) && (entityDTO.getWardZone1() > 0)) {
                query.setParameter("codDwzid1", entityDTO.getWardZone1());
            }
            if ((entityDTO.getWardZone2() != null) && (entityDTO.getWardZone2() > 0)) {
                query.setParameter("codDwzid2", entityDTO.getWardZone2());
            }
            if ((entityDTO.getWardZone3() != null) && (entityDTO.getWardZone3() > 0)) {
                query.setParameter("codDwzid3", entityDTO.getWardZone3());
            }
            if ((entityDTO.getWardZone4() != null) && (entityDTO.getWardZone4() > 0)) {
                query.setParameter("codDwzid4", entityDTO.getWardZone4());
            }
            if ((entityDTO.getWardZone5() != null) && (entityDTO.getWardZone5() > 0)) {
                query.setParameter("codDwzid5", entityDTO.getWardZone5());
            }

            if ((entityDTO.getTariff1() != null) && (entityDTO.getTariff1() > 0)) {
                query.setParameter("trmGroup1", entityDTO.getTariff1());
            }
            if ((entityDTO.getTariff2() != null) && (entityDTO.getTariff2() > 0)) {
                query.setParameter("trmGroup2", entityDTO.getTariff2());
            }
            if ((entityDTO.getTariff3() != null) && (entityDTO.getTariff3() > 0)) {
                query.setParameter("trmGroup3", entityDTO.getTariff3());
            }
            if ((entityDTO.getTariff4() != null) && (entityDTO.getTariff4() > 0)) {
                query.setParameter("trmGroup4", entityDTO.getTariff4());
            }
            if ((entityDTO.getTariff5() != null) && (entityDTO.getTariff5() > 0)) {
                query.setParameter("trmGroup5", entityDTO.getTariff5());
            }
            if ((entityDTO.getConSize() != null) && (entityDTO.getConSize() > 0)) {
                query.setParameter("csCcnsize", entityDTO.getConSize());
            }
        }
        @SuppressWarnings("unchecked")
        final List<Object[]> result = query.getResultList();

        return result;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.dao.NewWaterRepository# getWaterConnectionDetailsById(java.lang.Long, java.lang.Long)
     */
    @Override
    public TbKCsmrInfoMH getWaterConnectionDetailsById(final Long consumerIdNo,
            final Long orgId) {

        final Query query = entityManager
                .createQuery("SELECT c FROM TbKCsmrInfoMH c WHERE c.csIdn=?1 and c.orgId=?2 ");
        query.setParameter(1, consumerIdNo);
        query.setParameter(2, orgId);
        final TbKCsmrInfoMH master = (TbKCsmrInfoMH) query.getSingleResult();
        return master;
    }

    @Override
    public TbWtCsmrInfoEntity getTbWaterConnectionDetailsById(final Long consumerIdNo,
            final Long orgId) {

        final Query query = entityManager
                .createQuery("SELECT c FROM TbWtCsmrInfoEntity c WHERE c.csIdn=?1 and c.orgId=?2 ");
        query.setParameter(1, consumerIdNo);
        query.setParameter(2, orgId);
        final TbWtCsmrInfoEntity master = (TbWtCsmrInfoEntity) query.getSingleResult();
        return master;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.dao.NewWaterRepository#getRoadListById(long)
     */
    @Override
    public List<TbWtCsmrRoadTypes> getRoadListById(final TbKCsmrInfoMH master) {
        List<TbWtCsmrRoadTypes> roadList = null;
        final Query query = entityManager
                .createQuery("SELECT r FROM TbWtCsmrRoadTypes r "
                        + "WHERE  r.crtCsIdn =?");

        query.setParameter(1, master);
        roadList = query.getResultList();
        return roadList;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.dao.NewWaterRepository# getReconnectionRoadDiggingListByAppId(java.lang.Long, java.lang.Long)
     */
    @SuppressWarnings("unchecked")
    @Override
    public List<TbWtCsmrRoadTypes> getReconnectionRoadDiggingListByAppId(
            final Long applicationId, final Long orgId) {

        List<TbWtCsmrRoadTypes> roadList = null;
        final Query query = entityManager
                .createQuery("SELECT r FROM TbWtCsmrRoadTypes r "
                        + "WHERE  r.apmApplicationId =? AND r.orgId.orgid =? AND r.isDeleted =? ");

        query.setParameter(1, applicationId);
        query.setParameter(2, orgId);
        query.setParameter(3, MainetConstants.RnLCommon.N_FLAG);

        roadList = query.getResultList();

        return roadList;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.dao.NewWaterRepository# saveReconnectionRoadDiggingDetails(java.util.List)
     */
    @Override
    public void saveReconnectionRoadDiggingDetails(
            final List<TbWtCsmrRoadTypes> csmrRoadTypesEntity) {

        for (final TbWtCsmrRoadTypes roadTypes : csmrRoadTypesEntity) {
            entityManager.merge(roadTypes);
        }

    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.dao.NewWaterRepository#getwaterRecordsForBill (com.abm.mainet.water.dto.TbCsmrInfoDTO)
     */
    @Override
    public List<TbKCsmrInfoMH> getwaterRecordsForBill(final TbCsmrInfoDTO entity,
            final String contype) {
        final Organisation org = new Organisation();
        org.setOrgid(entity.getOrgId());
        String meterType = null;
        String queryData = QueryConstants.WATER_MODULE_QUERY.WATER_TABLE_CSMRINFO.BILLING_RECORD;
        if (contype.equals(MainetConstants.NewWaterServiceConstants.DUE_DATE_Meter)) {
            meterType = CommonMasterUtility.getNonHierarchicalLookUpObject(entity.getCsMeteredccn(), org).getLookUpCode();
            if (MainetConstants.NewWaterServiceConstants.METER.equals(meterType)) {
                queryData = QueryConstants.WATER_MODULE_QUERY.WATER_TABLE_CSMRINFO.BILLING_METER_QUERY;
            } else {
                queryData = QueryConstants.WATER_MODULE_QUERY.WATER_TABLE_CSMRINFO.BILLING_NONMETER_QUERY;
            }
        }
        StringBuilder queryString = new StringBuilder(queryData);

        if ((contype != null) && contype.equals(MainetConstants.FlagS)) {
            queryString.append(" and w.csCcn=:csCcn ");
        } else {
            if ((entity.getCodDwzid1() != null) && (entity.getCodDwzid1() > 0)) {
                queryString.append(" and w.codDwzid1=:codDwzid1 ");
            }
            if ((entity.getCodDwzid2() != null) && (entity.getCodDwzid2() > 0)) {
                queryString.append(" and w.codDwzid2=:codDwzid2 ");
            }
            if ((entity.getCodDwzid3() != null) && (entity.getCodDwzid3() > 0)) {
                queryString.append(" and w.codDwzid3=:codDwzid3 ");
            }
            if ((entity.getCodDwzid4() != null) && (entity.getCodDwzid4() > 0)) {
                queryString.append(" and w.codDwzid4=:codDwzid4 ");
            }
            if ((entity.getCodDwzid5() != null) && (entity.getCodDwzid5() > 0)) {
                queryString.append(" and w.codDwzid5=:codDwzid5 ");
            }
            if ((entity.getTrmGroup1() != null) && (entity.getTrmGroup1() > 0)) {
                queryString.append(" and w.trmGroup1=:trmGroup1 ");
            }
            if ((entity.getTrmGroup2() != null) && (entity.getTrmGroup2() > 0)) {
                queryString.append(" and w.trmGroup2=:trmGroup2 ");
            }
            if ((entity.getTrmGroup3() != null) && (entity.getTrmGroup3() > 0)) {
                queryString.append(" and w.trmGroup3=:trmGroup3 ");
            }
            if ((entity.getTrmGroup4() != null) && (entity.getTrmGroup4() > 0)) {
                queryString.append(" and w.trmGroup4=:trmGroup4 ");
            }
            if ((entity.getTrmGroup5() != null) && (entity.getTrmGroup5() > 0)) {
                queryString.append(" and w.trmGroup5=:trmGroup5 ");
            }
            if ((entity.getCsCcnsize() != null) && (entity.getCsCcnsize() > 0)) {
                queryString.append(" and w.csCcnsize=:csCcnsize ");
            }
            if ((entity.getCsMeteredccn() != null)
                    && (entity.getCsMeteredccn() > 0)) {
                queryString.append(" and w.csMeteredccn=:csMeteredccn ");
            }
        }

        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("orgId", entity.getOrgId());
        if ((contype != null) && contype.equals(MainetConstants.FlagS)) {
            query.setParameter("csCcn", entity.getCsCcn());
        } else {
            if ((entity.getCodDwzid1() != null) && (entity.getCodDwzid1() > 0)) {
                query.setParameter("codDwzid1", entity.getCodDwzid1());
            }
            if ((entity.getCodDwzid2() != null) && (entity.getCodDwzid2() > 0)) {
                query.setParameter("codDwzid2", entity.getCodDwzid2());
            }
            if ((entity.getCodDwzid3() != null) && (entity.getCodDwzid3() > 0)) {
                query.setParameter("codDwzid3", entity.getCodDwzid3());
            }
            if ((entity.getCodDwzid4() != null) && (entity.getCodDwzid4() > 0)) {
                query.setParameter("codDwzid4", entity.getCodDwzid4());
            }
            if ((entity.getCodDwzid5() != null) && (entity.getCodDwzid5() > 0)) {
                query.setParameter("codDwzid5", entity.getCodDwzid5());
            }
            if ((entity.getTrmGroup1() != null) && (entity.getTrmGroup1() > 0)) {
                query.setParameter("trmGroup1", entity.getTrmGroup1());
            }
            if ((entity.getTrmGroup2() != null) && (entity.getTrmGroup2() > 0)) {
                query.setParameter("trmGroup2", entity.getTrmGroup2());
            }
            if ((entity.getTrmGroup3() != null) && (entity.getTrmGroup3() > 0)) {
                query.setParameter("trmGroup3", entity.getTrmGroup3());
            }
            if ((entity.getTrmGroup4() != null) && (entity.getTrmGroup4() > 0)) {
                query.setParameter("trmGroup4", entity.getTrmGroup4());
            }
            if ((entity.getTrmGroup5() != null) && (entity.getTrmGroup5() > 0)) {
                query.setParameter("trmGroup5", entity.getTrmGroup5());
            }
            if ((entity.getCsCcnsize() != null) && (entity.getCsCcnsize() > 0)) {
                query.setParameter("csCcnsize", entity.getCsCcnsize());
            }
            if ((entity.getCsMeteredccn() != null)
                    && (entity.getCsMeteredccn() > 0)) {
                query.setParameter("csMeteredccn", entity.getCsMeteredccn());
            }
            if (MainetConstants.NewWaterServiceConstants.NON_METER.equals(meterType)) {
                query.setParameter("currDate", new Date());
            }
        }
        @SuppressWarnings("unchecked")
        List<TbKCsmrInfoMH> result = query.getResultList();
        if (contype.equals(MainetConstants.FlagS) && (result != null) && !result.isEmpty()) {
            final TbKCsmrInfoMH water = result.get(0);
            meterType = CommonMasterUtility.getNonHierarchicalLookUpObject(water.getCsMeteredccn(), org).getLookUpCode();
            if (MainetConstants.NewWaterServiceConstants.METER.equals(meterType)) {
                queryData = QueryConstants.WATER_MODULE_QUERY.WATER_TABLE_CSMRINFO.BILLING_METER_QUERY;
            } else {
                queryData = QueryConstants.WATER_MODULE_QUERY.WATER_TABLE_CSMRINFO.BILLING_NONMETER_QUERY;
            }
            queryString = new StringBuilder(queryData);
            queryString.append(" and w.csCcn=" + "'" + water.getCsCcn() + "'");
            final Query query1 = entityManager.createQuery(queryString.toString());
            query1.setParameter("orgId", entity.getOrgId());
            if (MainetConstants.NewWaterServiceConstants.NON_METER.equals(meterType)) {
                query1.setParameter("currDate", new Date());
            }
            result = query1.getResultList();
        }
        return result;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.dao.NewWaterRepository# getBillPrintingSearchDetail (com.abm.mainet.water.dto.TbCsmrInfoDTO,
     * java.lang.String)
     */
    @Override
    public List<Object[]> getBillPrintingSearchDetail(final TbWtCsmrInfoDTO entity,
            final String conType) {
        final StringBuilder queryString = new StringBuilder(
                QueryConstants.WATER_MODULE_QUERY.BILL_MAS_QUERY.BILL_PRINTING);
        /*
         * if ((conType != null) && !conType.equals(MainetConstants.FlagS)) { if ((entity.getCodDwzid1() != null) &&
         * (entity.getCodDwzid1() > 0)) { queryString.append(" and w.codDwzid1=:codDwzid1 "); } if ((entity.getCodDwzid2() !=
         * null) && (entity.getCodDwzid2() > 0)) { queryString.append(" and w.codDwzid2=:codDwzid2 "); } if
         * ((entity.getCodDwzid3() != null) && (entity.getCodDwzid3() > 0)) { queryString.append(" and w.codDwzid3=:codDwzid3 ");
         * } if ((entity.getCodDwzid4() != null) && (entity.getCodDwzid4() > 0)) {
         * queryString.append(" and w.codDwzid4=:codDwzid4 "); } if ((entity.getCodDwzid5() != null) && (entity.getCodDwzid5() >
         * 0)) { queryString.append(" and w.codDwzid5=:codDwzid5 "); } if ((entity.getCsMeteredccn() != null) &&
         * (entity.getCsMeteredccn() > 0)) { queryString.append(" and w.csMeteredccn=:csMeteredccn "); } if (entity.getCsFromdt()
         * != null) { queryString.append(" and b.bmBilldt >=:fromDate "); } if (entity.getCsTodt() != null) {
         * queryString.append(" and b.bmBilldt <=:toDate "); } }
         */
        if ((conType != null) && conType.equals(MainetConstants.FlagS)) {
            queryString.append(" and w.csCcn=:csCcn ");
        }

        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("orgId", entity.getOrgId());
        query.setParameter("csCcn", entity.getCsCcn());
        /*
         * if ((conType != null) && !conType.equals(MainetConstants.FlagS)) { if ((entity.getCodDwzid1() != null) &&
         * (entity.getCodDwzid1() > 0)) { query.setParameter("codDwzid1", entity.getCodDwzid1()); } if ((entity.getCodDwzid2() !=
         * null) && (entity.getCodDwzid2() > 0)) { query.setParameter("codDwzid2", entity.getCodDwzid2()); } if
         * ((entity.getCodDwzid3() != null) && (entity.getCodDwzid3() > 0)) { query.setParameter("codDwzid3",
         * entity.getCodDwzid3()); } if ((entity.getCodDwzid4() != null) && (entity.getCodDwzid4() > 0)) {
         * query.setParameter("codDwzid4", entity.getCodDwzid4()); } if ((entity.getCodDwzid5() != null) && (entity.getCodDwzid5()
         * > 0)) { query.setParameter("codDwzid5", entity.getCodDwzid5()); } if ((entity.getCsMeteredccn() != null) &&
         * (entity.getCsMeteredccn() > 0)) { query.setParameter("csMeteredccn", entity.getCsMeteredccn()); } if
         * (entity.getCsFromdt() != null) { query.setParameter("fromDate", entity.getCsFromdt()); } if (entity.getCsTodt() !=
         * null) { query.setParameter("toDate", entity.getCsTodt()); } }
         */
        /*
         * if ((conType != null) && conType.equals(MainetConstants.FlagS)) { query.setParameter("csCcn", entity.getCsCcn()); }
         */
        @SuppressWarnings("unchecked")
        final List<Object[]> result = query.getResultList();
        return result;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.dao.NewWaterRepository#getWaterConnectionDetailsConNumber(java.lang.String, long)
     */
    @Override
    public TbKCsmrInfoMH getWaterConnectionDetailsConNumber(final String ccnNumber,
            final long orgid) {
        TbKCsmrInfoMH master = null;

        final Query query = entityManager
                .createQuery("SELECT c FROM TbKCsmrInfoMH c WHERE c.csCcn=? and c.orgId=?");
        query.setParameter(1, ccnNumber);
        query.setParameter(2, orgid);
        master = (TbKCsmrInfoMH) query.getSingleResult();

        return master;
    }

    @Override
    public TbKCsmrInfoMH fetchConnectionDetails(final String csCcn, final Long orgid,
            final String active) {
        TbKCsmrInfoMH master = null;

        final Query query = entityManager
                .createQuery("SELECT c FROM TbKCsmrInfoMH c WHERE c.csCcn=? and c.orgId=? and c.csIsBillingActive=?");
        query.setParameter(1, csCcn);
        query.setParameter(2, orgid);
        query.setParameter(3, active);
        master = (TbKCsmrInfoMH) query.getSingleResult();

        return master;
    }

    @Override
    public List<Object[]> fetchBillsForDistributionEntry(final WardZoneBlockDTO entity, final String billCcnType,
            final Long distriutionType, final String connectionNo, final long orgId) {
        final StringBuilder queryString = new StringBuilder(
                QueryConstants.WATER_MODULE_QUERY.BILL_MAS_QUERY.BILL_PRINTING);
        queryString.append(" and b.bmDuedate is null ");

        if ((billCcnType != null) && billCcnType.equals(MainetConstants.FlagS)) {
            queryString.append(" and w.csCcn=:csCcn ");
        } else {
            if (entity.getAreaDivision1() > 0) {
                queryString.append(" and w.codDwzid1=:codDwzid1 ");
            }
            if (entity.getAreaDivision2() > 0) {
                queryString.append(" and w.codDwzid2=:codDwzid2 ");
            }
            if (entity.getAreaDivision3() > 0) {
                queryString.append(" and w.codDwzid3=:codDwzid3 ");
            }
            if (entity.getAreaDivision4() > 0) {
                queryString.append(" and w.codDwzid4=:codDwzid4 ");
            }
            if (entity.getAreaDivision5() > 0) {
                queryString.append(" and w.codDwzid5=:codDwzid5 ");
            }
        }
        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("orgId", orgId);
        if ((billCcnType != null) && billCcnType.equals(MainetConstants.FlagS)) {
            query.setParameter("csCcn", connectionNo);
        } else {
            if (entity.getAreaDivision1() > 0) {
                query.setParameter("codDwzid1", entity.getAreaDivision1());
            }
            if (entity.getAreaDivision2() > 0) {
                query.setParameter("codDwzid2", entity.getAreaDivision2());
            }
            if (entity.getAreaDivision3() > 0) {
                query.setParameter("codDwzid3", entity.getAreaDivision3());
            }
            if (entity.getAreaDivision4() > 0) {
                query.setParameter("codDwzid4", entity.getAreaDivision4());
            }
            if (entity.getAreaDivision5() > 0) {
                query.setParameter("codDwzid5", entity.getAreaDivision5());
            }
        }
        @SuppressWarnings("unchecked")
        final List<Object[]> result = query.getResultList();
        return result;
    }

    @Override
    public List<Object[]> fetchNoticesForDistributionEntry(final WardZoneBlockDTO entity, final String billCcnType,
            final String connectionNo, final long orgId, final Long noticeType) {
        final StringBuilder queryString = new StringBuilder(
                QueryConstants.WATER_MODULE_QUERY.BILL_MAS_QUERY.NOTICE_DISTRIBUTION);

        if ((billCcnType != null) && billCcnType.equals(MainetConstants.FlagS)) {
            queryString.append(" and w.csCcn=:csCcn ");
        } else {
            if (entity.getAreaDivision1() > 0) {
                queryString.append(" and w.codDwzid1=:codDwzid1 ");
            }
            if (entity.getAreaDivision2() > 0) {
                queryString.append(" and w.codDwzid2=:codDwzid2 ");
            }
            if (entity.getAreaDivision3() > 0) {
                queryString.append(" and w.codDwzid3=:codDwzid3 ");
            }
            if (entity.getAreaDivision4() > 0) {
                queryString.append(" and w.codDwzid4=:codDwzid4 ");
            }
            if (entity.getAreaDivision5() > 0) {
                queryString.append(" and w.codDwzid5=:codDwzid5 ");
            }
        }
        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("orgId", orgId);
        query.setParameter("cpdNottype", noticeType);
        if ((billCcnType != null) && billCcnType.equals(MainetConstants.FlagS)) {
            query.setParameter("csCcn", connectionNo);
        } else {
            if (entity.getAreaDivision1() > 0) {
                query.setParameter("codDwzid1", entity.getAreaDivision1());
            }
            if (entity.getAreaDivision2() > 0) {
                query.setParameter("codDwzid2", entity.getAreaDivision2());
            }
            if (entity.getAreaDivision3() > 0) {
                query.setParameter("codDwzid3", entity.getAreaDivision3());
            }
            if (entity.getAreaDivision4() > 0) {
                query.setParameter("codDwzid4", entity.getAreaDivision4());
            }
            if (entity.getAreaDivision5() > 0) {
                query.setParameter("codDwzid5", entity.getAreaDivision5());
            }
        }
        @SuppressWarnings("unchecked")
        final List<Object[]> result = query.getResultList();
        return result;
    }

    @Override
    public TbKCsmrInfoMH fetchConnectionDetailsByConnNo(String csCcn, Long orgid) {
        TbKCsmrInfoMH master = null;

        final Query query = entityManager
                .createQuery("SELECT c FROM TbKCsmrInfoMH c WHERE c.csCcn=? and c.orgId=?");
        query.setParameter(1, csCcn);
        query.setParameter(2, orgid);
        master = (TbKCsmrInfoMH) query.getSingleResult();

        return master;
    }

    @Override
    public TbWtCsmrInfoEntity fetchConnectionByCsIdn(Long csIdn, Long orgid) {
    	try {
        final Query query = entityManager
                .createQuery("SELECT c FROM TbWtCsmrInfoEntity c WHERE c.csIdn=? and c.orgId=?");
        query.setParameter(1, csIdn);
        query.setParameter(2, orgid);
        return (TbWtCsmrInfoEntity) query.getSingleResult();
    	} catch (NoResultException e) {

        }
        return null;
    }

    @Override
    public TbKCsmrInfoMH fetchConnectionFromOldCcnNumber(String csOldccn, long orgid) {
        try {
            final Query query = entityManager
                    .createQuery("SELECT c FROM TbKCsmrInfoMH c WHERE c.csOldccn=? and c.orgId=?");
            query.setParameter(1, csOldccn);
            query.setParameter(2, orgid);
            return (TbKCsmrInfoMH) query.getSingleResult();
        } catch (NoResultException e) {

        }
        return null;
    }

    @Override
    public List<WtMeterReadingMasEntity> findNewWaterRecordsForMeterReading(WtMeterReadingDTO entityDTO, Long meteredtype) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public List<WtMeterReadingMasEntity> findWaterRecordsForMeterReading(WtMeterReadingDTO entityDTO,
            Long meteredtype) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public List<Object[]> fetchCcnDetails(TbWtCsmrInfoDTO csmrInfo) {
        // TODO Auto-generated method stub

        final StringBuilder queryString = new StringBuilder("select a.cs_ccn,\r\n" +
                "a.cs_name,\r\n" +
                "a.Loc_ID,\r\n" +
                "a.cs_cod_dwzid2,\r\n" +
                "a.cs_cod_dwzid3,\r\n" +
                "a.cs_eswaterreq,\r\n" +
                "a.cs_discap,\r\n" +
                "a.cs_ccnsize,\r\n" +
                "a.group_code,\r\n" +
                "a.SEWERAGE_CHR_ALWD,\r\n" +
                "a.fq_id,\r\n" +
                "a.no_of_flats,\r\n" +
                "a.CS_QUOTA_KL,\r\n" +
                "b.LOC_NAME,\r\n" +
                "c.MM_OWNERSHIP,\r\n" +
                "c.MM_MTRMAKE\r\n," +
                "a.CS_ID\r\n," +
                "a.CS_CCNSTATUS\r\n," +
                "concat_ws(' ',COALESCE(d.CS_ADDRESS_LINE1,''),COALESCE(d.CS_ADDRESS_LINE2,''),COALESCE(d.CS_ADDRESS_LINE3,''),COALESCE(d.CS_ADDRESS_LINE4,''),COALESCE(d.CS_PINCODE)) address\r\n" +
                "from \r\n" +
                "tb_wt_csmr_info a,\r\n" +
                "abm_location b,\r\n" +
                "tb_wt_meter_mas c, \r\n" +
                "tb_wt_csmr_add d \r\n" +
                "where a.loc_id=b.loc_id \r\n" +
                "and a.CS_ID=d.CS_ID \r\n" +
                "and a.CS_METER_ID=c.METER_ID and a.cs_ccn=:csCcn ");

        final Query query = entityManager.createNativeQuery(queryString.toString());
        query.setParameter("csCcn", csmrInfo.getCsCcn());

        return query.getResultList();
    }

    @Override
    public TbWtCsmrInfoEntity fetchFamilyConnection(String csCcn) {
        final Query query = entityManager
                .createQuery("SELECT c FROM TbWtCsmrInfoEntity c WHERE c.csCcn=?");
        query.setParameter(1, csCcn);
        try {
            return (TbWtCsmrInfoEntity) query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    @Override
    public void saveExistingLinkCCN(TbKLinkCcn linkCCn) {
        entityManager.persist(linkCCn);

    }

    @Override
    public List<TbKLinkCcn> fetchExistingLinkCcn(Long csIdn) {
        final Query query = entityManager
                .createQuery("SELECT c FROM TbKLinkCcn c WHERE c.csIdn=?");
        query.setParameter(1, csIdn);
        return query.getResultList();
    }

    @Override
    public TbWtCsmrAddEntity fetchAddressData(Long csIdn) {
        final Query query = entityManager
                .createQuery("SELECT c FROM TbWtCsmrAddEntity c WHERE c.csIdn.csIdn=?");
        query.setParameter(1, csIdn);
        return (TbWtCsmrAddEntity) query.getSingleResult();
    }

    @Override
    public Object[] fetchConnectionDetails(String connectionNo) {
        try {
            final Query query = entityManager
                    .createNativeQuery("select x.mm_meter_size_id,x.cs_name,x.cs_cod_dwzid3,x.cs_ccnsize,coalesce(x.bm_total_outstanding, 0.00) as bm_total_outstanding,y.BM_BILLDT,x.CS_TRM_GROUP1,x.CS_CASE_N,x.CS_CCNSTATUS, \r\n"
                    		+ "x.CS_SEC_ID,x.CS_RATE_CODE,x.cs_cod_dwzid2,x.LOC_ID \r\n"
                    		+ "from \r\n"
                    		+ "(select d.cs_id,e.mm_meter_size_id,d.cs_name,d.cs_cod_dwzid3,d.cs_ccnsize,sum(a.bm_total_outstanding) bm_total_outstanding, \r\n"
                    		+ "d.CS_TRM_GROUP1,d.CS_CASE_N,d.CS_CCNSTATUS,d.CS_SEC_ID,d.CS_RATE_CODE,d.cs_cod_dwzid2,d.LOC_ID \r\n"
                    		+ "from tb_wt_csmr_info d \r\n"
                    		+ "left join tb_wt_meter_mas e on d.CS_METER_ID=e.METER_ID \r\n"
                    		+ "left join tb_wt_bill_mas a on a.cs_id=d.cs_id AND a.isdeleted = 'N' AND a.bm_paid_flag <> 'Y'\r\n"
                    		+ "AND ((a.BM_BILL_APPROVED = 'Y'  AND (a.BM_BILL_STAT = 'DR' OR (a.BM_BILL_STAT IS NULL AND  a.bm_bill_dispute<>'Y')))  \r\n"
                    		+ "OR  (a.BM_BILL_APPROVED = 'P'  AND  a.bm_bill_dispute<>'Y' AND (a.BM_BILL_STAT = 'CR' OR a.BM_BILL_STAT = 'DR'))) \r\n"
                    		+ "left join tb_financialyear b on a.BM_YEAR=b.FA_YEARID \r\n"
                    		+ "left join abm_cycle_master c on a.BM_CYCLE_ID=c.CYCLE_ID   \r\n"
                    		+ "where d.cs_ccn=:ccnNO \r\n"
                    		+ "group by d.cs_id,e.mm_meter_size_id,d.cs_name,d.cs_cod_dwzid3,d.cs_ccnsize,d.CS_TRM_GROUP1,d.CS_CASE_N,d.CS_CCNSTATUS,d.CS_SEC_ID,d.CS_RATE_CODE, \r\n"
                    		+ "d.cs_cod_dwzid2,d.LOC_ID ) x \r\n"
                    		+ "left join \r\n"
                    		+ "(select a.*,b.BM_BILLDT from \r\n"
                    		+ "(select d.cs_id,max(BM_IDNO) as BM_IDNO from tb_wt_csmr_info d \r\n"
                    		+ "left join tb_wt_bill_mas a on d.cs_id=a.cs_id AND a.isdeleted = 'N' \r\n"
                    		+ "where d.cs_ccn=:ccnNO\r\n"
                    		+ "group by d.cs_id) a,tb_wt_bill_mas b where a.BM_IDNO = b.BM_IDNO) y on x.cs_id = y.cs_id;");
            query.setParameter("ccnNO", connectionNo);
            return (Object[]) query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }

    }

    @Override
    public Long fetchZoneBinderWiseFolio(Long locId, Long binder, Long folio) {
        final Query query = entityManager
                .createQuery(
                        "SELECT count(c) FROM TbWtCsmrInfoEntity c WHERE c.locId=:locId and c.csCodDwzId2=:csCodDwzId2 and c.csCodDwzId3=:csCodDwzId3 and c.csCcn IS NOT NULL");
        query.setParameter("locId", locId);//Defect. #124772
        query.setParameter("csCodDwzId2", binder);
        query.setParameter("csCodDwzId3", folio);
        try {
            return (Long) query.getSingleResult();
        } catch (NoResultException e) {
            return 0l;
        }
    }

    /*
     * @Override public void saveOldCsmrInfo(TbWtOldCcnMasterEntity oldCsmrInfo) { // TODO Auto-generated method stub
     * entityManager.persist(oldCsmrInfo); }
     */

    @Override
    public void saveOldCsmrInfo(TbWtOldCcnMasterEntity oldCsmrInfo) {
        // TODO Auto-generated method stub

        entityManager.merge(oldCsmrInfo);

    }

    @Override
    public boolean findCcnFromCcnMaster(String csCcn) {
        // TODO Auto-generated method stub
        final StringBuilder queryString = new StringBuilder(
                "select count(1)  from TbWtCsmrInfoEntity a where a.csCcn=:csCcn ");
        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("csCcn", csCcn);
        query.getSingleResult();
        Long ccnResult = (Long) query.getSingleResult();
        if (ccnResult > 0) {
            return true;
        } else
            return false;

    }

    @Override
    public void saveOldCcnAddress(OldCcnAddressEntity oldCcnAddressEntity) {
        // TODO Auto-generated method stub
        entityManager.persist(oldCcnAddressEntity);
    }

    @Override
    public TbWtOldCcnMasterEntity getCcnDetalBtCcnNum(String csCcn,Long locId) {
        // TODO Auto-generated method stub
        try {
            final StringBuilder queryString = new StringBuilder(
                    "select a  from TbWtOldCcnMasterEntity a where a.oldCcnNumber=:csCcn and a.oldCcnLocation in (select a.locId from LocationMasEntity a where (a.autN2 in(select b.locId from LocationMasEntity b where (b.autN2=:locId or b.locId=:locId)) or a.locId in\r\n"
                            +
                    "(select c.locId from LocationMasEntity c where (c.autN2=:locId or c.locId=:locId)))\r\n" + 
                    "and upper(a.locNameEng) not like '%Zone%') ");
            final Query query = entityManager.createQuery(queryString.toString());
            query.setParameter("csCcn", csCcn);
            query.setParameter("locId", locId);

            return (TbWtOldCcnMasterEntity) query.getSingleResult();
        } catch (NoResultException e) {
            // TODO: handle exception
            return null;
        }
    }

    @Override
    public void save2001OldbillDetail(TbWtPriorbill billEntity) {
        // TODO Auto-generated method stub
        entityManager.persist(billEntity);
    }

    @Override
    public TbKLinkCcn fetchLinkCcn(long lcId) {
        final Query query = entityManager
                .createQuery("SELECT c FROM TbKLinkCcn c WHERE c.lcId=?");
        query.setParameter(1, lcId);
        return (TbKLinkCcn) query.getSingleResult();
    }

    @Override
    public void saveNeftReconcill(NeftReconcillationEntity entity) {
        // TODO Auto-generated method stub
        entityManager.persist(entity);

    }

    @Override
    public void savePaymentGatewayReconcill(PaymentGateWayReconcillationCsvEntity entity) {
        // TODO Auto-generated method stub
        entityManager.persist(entity);

    }
    @Override
    public TbWtCsmrInfoDTO getcsmrInfoByCcnNUm(String ccnNUm) {
        // TODO Auto-generated method stub
        final Query query = entityManager
                .createQuery("SELECT c FROM TbWtCsmrInfoEntity c WHERE c.csCcn=?");
        query.setParameter(1, ccnNUm);
        try {
            return (TbWtCsmrInfoDTO) query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    @Override
    @Transactional
    public void updatePaymentGatewayRecCsvData(String flag,String txnId,String status) {
        // TODO Auto-generated method stub
        final Query query = entityManager.createQuery(
                "update PaymentGateWayReconcillationCsvEntity ar SET ar.abmPgrcsvIsdone=:flag,ar.status=:status  where  ar.prnNo=:txnId");
        query.setParameter("flag", flag);
        query.setParameter("txnId", txnId);
        query.setParameter("status", status);
       
        query.executeUpdate();
    }

    
    @Override
    @Transactional
    public void updatePaymentGatewayRecSuccessCsvData(String flag,String txnId,String status,String paymentGatewayFileName) {
        // TODO Auto-generated method stub
        final Query query = entityManager.createQuery(
                "update PaymentGateWayReconcillationCsvEntity ar SET ar.abmPgrcsvIsdone=:flag,ar.status=:status where  ar.prnNo=:txnId and ar.paymentGatewayFileName=:fileName");
        query.setParameter("flag", flag);
        query.setParameter("txnId", txnId);
        query.setParameter("status", status);
        query.setParameter("fileName", paymentGatewayFileName);
       
        query.executeUpdate();
    }
    @Override
    public void updateNeftCollection(String flag, String recptNo, String csCcn,String rcptId) {
        // TODO Auto-generated method stub
        final Query query = entityManager.createQuery(
                "update NeftReconcillationEntity ar SET ar.abmtranId =:recptNo,ar.abmNeftIsDone=:flag ,ar.additionalField10=:rcptId  where  ar.abmNeftCcnNum=:csCcn");
        query.setParameter("flag", flag);
        query.setParameter("recptNo", recptNo);
        query.setParameter("csCcn", csCcn);     
        query.setParameter("rcptId", rcptId);
        query.executeUpdate();
    }
    @Override
    public List<Object[]> getPgbankDetails() {
        // TODO Auto-generated method stub
        final StringBuilder queryString = new StringBuilder(
                "select pgId,pgName from PGBankDetail where pgName!='SBI' ");
        final Query query = entityManager.createQuery(queryString.toString());
        return query.getResultList();
    }

    @Override
    public PaymentTransactionMas getOnlineTransactionDet(Long txnId) {
        // TODO Auto-generated method stub
        try {
            final StringBuilder queryString = new StringBuilder(
                    "select pt from PaymentTransactionMas pt where pt.tranCmId =:txnId");
            final Query query = entityManager.createQuery(queryString.toString());
            query.setParameter("txnId", txnId);
            return (PaymentTransactionMas) query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    @Override
    public TbCfcApplicationMstEntity getApplicantDetailsByAppID(String AppId) {
        // TODO Auto-generated method stub
        final Query query = entityManager
                .createQuery("SELECT c FROM TbCfcApplicationMstEntity c WHERE c.apmApplicationId=?");
        query.setParameter(1, Long.valueOf(AppId));
        try {
            return (TbCfcApplicationMstEntity) query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    @Override
    public void updateTransactionData(String status, String BankRefNum, Long txnId,String pgSource,String description) {
        // TODO Auto-generated method stub
        final Query query = entityManager.createQuery(
                "update PaymentTransactionMas ar SET ar.recvStatus =:status,ar.recvBankRefNum=:BankRefNum,ar.pgSource=:pgSource,ar.tDesc=:description where  ar.tranCmId=:txnId");
        query.setParameter("status", status);
        query.setParameter("BankRefNum", BankRefNum.toString());
        query.setParameter("txnId", txnId);
        query.setParameter("pgSource", pgSource);
        query.setParameter("description", description);
        query.executeUpdate();
    }
    
    @Override
    public void updateTransactionDataManual(String status, String BankRefNum, Long txnId,String pgSource) {
        // TODO Auto-generated method stub
        final Query query = entityManager.createQuery(
                "update PaymentTransactionMas ar SET ar.recvStatus =:status,ar.recvBankRefNum=:BankRefNum,ar.pgSource=:pgSource where  ar.tranCmId=:txnId");
        query.setParameter("status", status);
        query.setParameter("BankRefNum", BankRefNum.toString());
        query.setParameter("txnId", txnId);
        query.setParameter("pgSource", pgSource);
      
        query.executeUpdate();
    }

    @Override
    public TbWtCsmrInfoEntity getccnDataFromCsmrInfoBNyCcn(String csCcn,Long locId) {
        // TODO Auto-generated method stub
        try {
            final StringBuilder queryString = new StringBuilder(
                    "select a  from TbWtCsmrInfoEntity a where a.csCcn=:csCcn and a.locId in (select a.locId from LocationMasEntity a where (a.autN2 in(select b.locId from LocationMasEntity b where (b.autN2=:locId or b.locId=:locId)) or a.locId in\r\n"
                            +
                    "(select c.locId from LocationMasEntity c where (c.autN2=:locId or c.locId=:locId)))\r\n" + 
                    "and upper(a.locNameEng) not like '%Zone%')");
            final Query query = entityManager.createQuery(queryString.toString());
            query.setParameter("csCcn", csCcn);
            query.setParameter("locId", locId);

            return (TbWtCsmrInfoEntity) query.getSingleResult();
        } catch (NoResultException e) {
            // TODO: handle exception
            return null;
        }
    }

    @Override
    public boolean findCcnFromOldCcnMaster(String csCcn) {
        // TODO Auto-generated method stub
        final StringBuilder queryString = new StringBuilder(
                "select count(1)  from TbWtOldCcnMasterEntity a where a.oldCcnNumber=:csCcn ");
        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("csCcn", csCcn);
        query.getSingleResult();
        Long ccnResult = (Long) query.getSingleResult();
        if (ccnResult > 0) {
            return true;
        } else
            return false;
    }

    @Override
    public List<String> getBillPeriodByCcnNum(String ccnNum) {
        // TODO Auto-generated method stub

        final StringBuilder queryString = new StringBuilder(
                "select tb.period from TbWtPriorbill tb where tb.ccnNumber=:ccnNum");
        final Query query = entityManager.createQuery(queryString.toString());
        query.setParameter("ccnNum", ccnNum);
        return query.getResultList();
    }

    /*
     * @Override public List<WtMeterReadingMasEntity> findWaterRecordsForMeterReading(WtMeterReadingDTO entityDTO, Long
     * meteredtype, Date endDate) { // TODO Auto-generated method stub return null; }
     */
    @Override
    public Object[] fetchMeterDetailsForSupplementryBill(String connectionNo) {
        try {
            final Query query = entityManager
                    .createNativeQuery(
                            "select e.mm_meter_size_id,e.MM_OWNERSHIP from tb_wt_csmr_info d,tb_wt_meter_mas e where d.cs_ccn=:ccnNO and d.CS_METER_ID=e.METER_ID limit 1");
            query.setParameter("ccnNO", connectionNo);
            return (Object[]) query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }

    }

    @SuppressWarnings("unchecked")
    @Override
    public List<Object[]> getLocationOrderbyCityEasternWestern() {
        final Query query = entityManager
                .createNativeQuery(
                        "select distinct a.LOC_ID,a.LOC_NAME_ENG,a.LOC_NAME_REG,b.zone from tb_location_mas a, tb_wt_map_ward_city_zone_act b "
                                +
                                "where a.LOC_ID = b.LOC_ID order by b.zone,a.LOC_NAME_ENG");
        return query.getResultList();
    }

    @Override
    public List<TbWtPriorbill> getPriorBillDetailsByBillids(List<Long> billids, Long orgId) {
        try {
            final Query query = entityManager
                    .createQuery("select p from TbWtPriorbill p where p.orgid=:orgId and priorbillId in :billids");
            query.setParameter("orgId", orgId);
            query.setParameter("billids", billids);
            return query.getResultList();
        } catch (NoResultException e) {
            return null;
        }
    }

    @Override
    public void update2001OldbillDetail(TbWtPriorbill billEntity) {
        entityManager.merge(billEntity);
    }

    // Added For Fetching CCN Details for Refund and Deposit
//loc-id change -manish chaurasiya
    @Override
    public TbWtCsmrInfoEntity fetchCCNDetailByLocIdandCCN(final String csCcn, final Long locId) {
        final Query query = createQuery(
                "SELECT c FROM TbWtCsmrInfoEntity c WHERE c.csCcn=:csCcn and c.isDeleted='N' and c.locId in (select a.locId from LocationMasEntity a where (a.autN2 in(select b.locId from LocationMasEntity b where (b.autN2=:locId or b.locId=:locId)) or a.locId in\r\n"
                        +
                		"(select c.locId from LocationMasEntity c where (c.autN2=:locId or c.locId=:locId)))\r\n" + 
                		"and upper(a.locNameEng) not like '%Zone%')");
        query.setParameter("csCcn", csCcn);
        query.setParameter("locId", locId);
        try {
            return (TbWtCsmrInfoEntity) query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    // Fetching Receipt Details for PriorTo2001 Receipt
    @Override
    public List<Object[]> getBillDetailsFromPrior2001BillMaster(final Long orgId, final String ReceiptNo,
            final String receiptDate,final Long locId) {
        final Query query = entityManager.createNativeQuery(
                "SELECT c.PRIORBILL_ID,c.CCN_NUMBER,c.CREATED_DATE,c.TOTAL_AMOUNT,c.PAIDAMOUNT,c.PERIOD Bill_no,A.RECEIPT_CODE,A.RECEIPT_DATE,A.RECEIPT_AMOUNT,D.CPD_FEEMODE,A.RECEIPT_ID,D.RD_CHEQUEDDNO,D.RD_CHEQUEDDDATE,D.RD_N1,D.RD_AMOUNT  \r\n"
                        +
                        "                        FROM TB_WT_OLDBILL_RECEIPT A,TB_WT_OLD_RECEIPT_DET B,TB_WT_PRIORBILL C ,tb_wt_oldbill_receipt_mode  D \r\n"
                        +
                        "                        where A.RECEIPT_ID=B.OLD_RCPT_ID AND C.PRIORBILL_ID=B.OLD_BILL_ID AND A.RECEIPT_ID=D.RECEIPT_ID AND A.RECEIPT_CODE=:receiptNo \r\n"
                        +
                "                        and A.CREATEDAT=:locId and date_format(A.RECEIPT_DATE,'%Y-%m-%d')=:receiptDate and c.ORGID=:orgid and (A.ISDELETED<>'Y' OR A.ISDELETED is null) ORDER BY  A.RECEIPT_DATE DESC");
        query.setParameter("orgid", orgId);
        query.setParameter("receiptNo", ReceiptNo);
        query.setParameter("receiptDate", receiptDate);
        query.setParameter("locId", locId);
        try {
            final List<Object[]> result = query.getResultList();
            return result;
        } catch (NoResultException e) {
            return null;
        }
    }

    // update PriorTo2001 deleteFlag and remark
    @Override
    public void updateOldBillReceiptDeleteFlag(String status, Long receiptId, String deleteRemark, Long userId, Date date) {
        final Query query = entityManager.createQuery(
                "update TbWtOldBillReceiptEntity u set u.isdeleted =:status, u.receiptRemarks =:receiptDelRemark, u.updatedBy=:userId, u.updatedDate=:deleteDate where u.receiptId =:rmRcptid");
        query.setParameter("status", status);
        query.setParameter("rmRcptid", receiptId);
        query.setParameter("receiptDelRemark", deleteRemark);
        query.setParameter("userId", userId);
        query.setParameter("deleteDate", date);
        query.executeUpdate();
    }

    @Override
    public TbMeterMasEntity getMeterMasterByMeterId(Long meterId) {
        // TODO Auto-generated method stub

        Query query = entityManager.createQuery(
                "select e from TbMeterMasEntity e where e.mmMtnid=:meterId");
        query.setParameter("meterId", meterId);
        try {
            return (TbMeterMasEntity) query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    @Override
    public Long findListOfFoliosInABinder(Long locId,Long folio) {
        Long count=0L;
        try {
        Query query = entityManager.createQuery(
                "select count(distinct e.oldCcnFolio) from  TbWtOldCcnMasterEntity e where e.oldCcnLocation=:locId and e.oldCcnFolio=:folio");
        query.setParameter("locId", locId);
        query.setParameter("folio", folio);
       return (Long) query.getSingleResult();
        }catch(NoResultException e) {
        	return count;
        }
         
    }

	 @Override
	    public TbWtOldCcnMasterEntity getCcnDetalBtCcnNumWithouLocId(String csCcn) {
	        // TODO Auto-generated method stub
	        try {
	            final StringBuilder queryString = new StringBuilder(
	                    "select a  from TbWtOldCcnMasterEntity a where a.oldCcnNumber=:csCcn and a.isDeleted=:isDeletedFlag");
	            final Query query = entityManager.createQuery(queryString.toString());
	            query.setParameter("csCcn", csCcn);
	            query.setParameter("isDeletedFlag", "N");//Performance Fix Bind Results

	            return (TbWtOldCcnMasterEntity) query.getSingleResult();
	        } catch (NoResultException e) {
	            // TODO: handle exception
	            return null;
	        }
	    }

	 	@Override
	    public TbWtCsmrInfoEntity getccnDataFromCsmrInfoByCcnWithouLocId(String csCcn) {
	        // TODO Auto-generated method stub
	        try {
	            final StringBuilder queryString = new StringBuilder(
	                    "select a  from TbWtCsmrInfoEntity a where a.csCcn=:csCcn and a.isDeleted=:isDeletedFlag ");
	            final Query query = entityManager.createQuery(queryString.toString());
	            query.setParameter("csCcn", csCcn);
	            query.setParameter("isDeletedFlag", "N");//Performance Fix Bind Results

	            return (TbWtCsmrInfoEntity) query.getSingleResult();
	        } catch (NoResultException e) {
	            // TODO: handle exception
	            return null;
	        }
	    }

    @Override
    public TbServiceReceiptMasEntity getreceiptDataByReceiptNumAndLocId(Long locId, String rcptNum) {
        // TODO Auto-generated method stub
        try {
            final StringBuilder queryString = new StringBuilder(
                    "select r from TbServiceReceiptMasEntity r  where r.fieldId=:locId and r.rmRcptno=:rcptNum");
            final Query query = entityManager.createQuery(queryString.toString());
            query.setParameter("locId", locId);
            query.setParameter("rcptNum", rcptNum);
            return (TbServiceReceiptMasEntity) query.getSingleResult();
        } catch (NoResultException e) {
            // TODO: handle exception
            return null;
        }
    }
    
    @Override
    public TbWtOldCcnMasterEntity getPriorCcnDetailsByCsId(Long csId, Long orgId) {
        try {
            final StringBuilder queryString = new StringBuilder("select a  from TbWtOldCcnMasterEntity a where a.oldCcnId=:csId and a.orgId=:orgId ");
            final Query query = entityManager.createQuery(queryString.toString());
            query.setParameter("csId", csId);
            query.setParameter("orgId", orgId);
            return (TbWtOldCcnMasterEntity) query.getSingleResult();
        } catch (NoResultException e) {  
            // TODO: handle exception
            return null;
        }
    }

    @Override
    public TbWtCsmrInfoEntity getCcnDetailsByCsId(Long csId, Long orgId) {
        try {
            final StringBuilder queryString = new StringBuilder("select a  from TbWtCsmrInfoEntity a where a.csIdn=:csId and a.orgId=:orgId ");
            final Query query = entityManager.createQuery(queryString.toString());
            query.setParameter("csId", csId);
            query.setParameter("orgId", orgId);
            return (TbWtCsmrInfoEntity) query.getSingleResult();
        } catch (NoResultException e) {  
            // TODO: handle exception
            return null;
        }
    }

	@Override
	public List<TbWtCsmrInfoEntity> fetchConnectionDetailsForMultipleCcnNums(List<String> ccnNum) {
		// TODO Auto-generated method stub
		 final Query query = entityManager
                 .createQuery("select p from TbWtCsmrInfoEntity p where csCcn in :ccnNum");
         query.setParameter("ccnNum", ccnNum);
         
         return query.getResultList();
	}
	@Override
	public List<Employee>  getEmployeeDataByEmpLoginName(String empLogName) {
		 final Query query = entityManager
                 .createQuery("select p from Employee p where p.emploginname=:empLogName");
         query.setParameter("empLogName", empLogName);
         
         return query.getResultList();
		
	}
	/*@Override
	 public Long getCsIdnByMobileNo(Long orgid, Long mobNo){
		 Long data=0l;
		final Query query = entityManager.createNativeQuery("select p.cs_id from tb_wt_csmr_add p where p.CS_PHONE_NO=:csPhoneNo and p.orgId=:orgId");
         query.setParameter("orgId", orgid);
         query.setParameter("csPhoneNo", mobNo);
         if(!query.getResultList().isEmpty()) {
    		//BigInteger csId=(BigInteger) query.getResultList().get(0);
        	 data =Long.valueOf(((BigInteger) query.getResultList().get(0)).toString());
    		//data=csId.longValue();
    	 }
         return data;
	 }*/

	@Override
	public List<Object[]> fetchAllConnections() {
		List<Object[]> result = null;
		final Query query = createNativeQuery("select cs_ccn,cs_phone_no,cs_emailid from tb_wt_csmr_info a,tb_wt_csmr_add b\r\n" + 
				"where a.cs_id=b.CS_ID and a.isdeleted='N'\r\n" + 
				"and a.CS_CCNSTATUS not like '%CX%' and (cs_phone_no is not null or cs_emailid is not null)");
		try {
			return	result = query.getResultList();
		} catch (final Exception e) {
			return null;
		}
	}

	@Override
	public Long checkNeftCsvUpload(String csvName) {
		 Long count=0L;
	        try {
	        Query query = entityManager.createQuery(
	                "select count(1) from  NeftReconcillationEntity e where e.abmNeftFileName=:csvName ");
	        query.setParameter("csvName", csvName);
	       return (Long) query.getSingleResult();
	        }catch(NoResultException e) {
	        	return count;
	        }
	}
	
	@Override
        public Long checkNeftCsvUploadByUTRNoAndCsvFileName(String csvFileName,String utrNo,String csCcn) {
                 Long count=0L;
                try {
                Query query = entityManager.createQuery(
                        "select count(1) from  NeftReconcillationEntity e where e.abmNeftFileName=:csvName and e.abmNeftUtrNo=:abmNeftUtrNo and e.abmNeftCcnNum=:abmNeftCcnNum and e.abmNeftIsDone='Y'");
                query.setParameter("csvName", csvFileName);
                query.setParameter("abmNeftUtrNo", utrNo);
                query.setParameter("abmNeftCcnNum", csCcn);
               return (Long) query.getSingleResult();
                }catch(NoResultException e) {
                        return count;
                }
        }
	
	@Override
	public Long checkPaymentGatewayCsvUpload(String csvName) {
		 Long count=0L;
	        try {
	        Query query = entityManager.createQuery(
	                "select count(1) from  PaymentGateWayReconcillationCsvEntity e where e.paymentGatewayFileName=:csvName ");
	        query.setParameter("csvName", csvName);
	       return (Long) query.getSingleResult();
	        }catch(NoResultException e) {
	        	return count;
	        }
	}
	
	
	@Override
	public Long checkPaymentGatewayCsvDuplicateData(String prnNo) {
		 Long count=0L;
	        try {
	        Query query = entityManager.createQuery(
	                "select count(1) from  PaymentGateWayReconcillationCsvEntity e where e.prnNo=:prnNo ");
	        query.setParameter("prnNo", prnNo);
	       return (Long) query.getSingleResult();
	        }catch(NoResultException e) {
	        	return count;
	        }
	}
	
	@Override
	public void saveCcnLinkDLinkDetails(TbWtCcnLinkInfo entity) {
		try {
			entityManager.persist(entity);
		} catch (final Exception e) {
			throw new FrameworkException("Error Occured During Save Of CCN Link-DLink Details", e);
		}

	}

	@Override
	public TbWtCcnLinkInfo getCcnLinkDLinkDetailsById(Long conLinkDlinkId) {
		try {
			final StringBuilder queryString = new StringBuilder(
					"select r from TbWtCcnLinkInfo r  where r.ccnLinkDlinkId=:conLinkDlinkId ");
			final Query query = entityManager.createQuery(queryString.toString());
			query.setParameter("conLinkDlinkId", conLinkDlinkId);
			return (TbWtCcnLinkInfo) query.getSingleResult();
		} catch (NoResultException e) {
			// TODO: handle exception
			return null;
		}
	}

	@Override
	public boolean updateCsmrInfoFromConnLinkDLink(TbWtCcnLinkInfoDTO tbWtCcnLinkInfoDTO) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			final Query query = createQuery(
					"Update TbWtCsmrInfoEntity t set t.csLink=?,t.csParentId=? " + "WHERE t.csCcn=? AND t.orgId=?");
			query.setParameter(1, null);
			query.setParameter(2, null);
			query.setParameter(3, tbWtCcnLinkInfoDTO.getCcnNumber());
			query.setParameter(4, tbWtCcnLinkInfoDTO.getOrgId());
			updateValue = query.executeUpdate();
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			throw new FrameworkException("Exception In Updating CsmrInfo For CCN Link-DLink", e);
		}
		return upadateFlag;
	}

	@Override
	public boolean updateConnLinkDLinkApprovalDetails(TbWtCcnLinkInfoDTO tbWtCcnLinkInfoDTO) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			final Query query = createQuery(
					"Update TbWtCcnLinkInfo t set t.aprvFlag=?,t.aprvBy=?,t.aprvDt=? " + "WHERE t.ccnLinkDlinkId=? ");
			query.setParameter(1, tbWtCcnLinkInfoDTO.getAprvFlag());
			query.setParameter(2, tbWtCcnLinkInfoDTO.getAprvBy());
			query.setParameter(3, tbWtCcnLinkInfoDTO.getAprvDt());
			query.setParameter(4, tbWtCcnLinkInfoDTO.getCcnLinkDlinkId());
			updateValue = query.executeUpdate();
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			throw new FrameworkException("Exception In Updating TbWtCcnLinkInfo For CCN Link-DLink--Approval", e);
		}
		return upadateFlag;
	}

	@Override
	public boolean updateConnLinkDLinkRejectionDetails(TbWtCcnLinkInfoDTO tbWtCcnLinkInfoDTO) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			final Query query = createQuery(
					"Update TbWtCcnLinkInfo t set t.aprvFlag=? " + "WHERE t.ccnLinkDlinkId=? ");
			query.setParameter(1, tbWtCcnLinkInfoDTO.getAprvFlag());
			query.setParameter(2, tbWtCcnLinkInfoDTO.getCcnLinkDlinkId());
			updateValue = query.executeUpdate();
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			throw new FrameworkException("Exception In Updating TbWtCcnLinkInfo For CCN Link-DLink--Rejection", e);
		}
		return upadateFlag;
	}

	@Override
	public boolean updateCsmrLink(String csCcn) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			final Query query = createQuery(
					"update tb_wt_Csmr_info set cs_link=null, cs_link_cs_id=null where cs_ccn=?");
			query.setParameter(1,csCcn);
			updateValue = query.executeUpdate();
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			throw new FrameworkException("Exception In Updating tb_wt_Csmr_info For CCN Link-DLink", e);
		}
		return upadateFlag;
	}
	@Override
	public List<TbWtCustomSmsEmailSendEntity> fetchCustomDetailsForSendingSmsAndEmail() {
		Query query = entityManager.createQuery(
				"select m from TbWtCustomSmsEmailSendEntity m where m.status='A'");
		return query.getResultList();
	}
	
	@Override
	public TbCfcApplicationMstEntity getApplicantDetailsByIdnNumber(String idnNumber, Long locId) {
		// TODO Auto-generated method stub
		final Query query = entityManager
				.createQuery("SELECT c FROM TbCfcApplicationMstEntity c WHERE c.refNo=? and c.locId=? order by c.apmApplicationId desc ");
		query.setParameter(1, idnNumber);
		query.setParameter(2, locId);
		query.setMaxResults(1);
		List<TbCfcApplicationMstEntity> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		} else {
			return null;
		}
	}

	@Override
	public Object fetchConnectionByIdnNumber(String idnNumber) {
		try {
			final Query query = entityManager
					.createNativeQuery("SELECT CS_CCN FROM TB_WT_CSMR_INFO WHERE CS_CCN_IDN_ID IN (SELECT  APM_APPLICATION_ID FROM TB_CFC_APPLICATION_MST WHERE REF_NO=:idnNumber)");
			query.setParameter("idnNumber", idnNumber);
			return (Object) query.getSingleResult();
		} catch (NoResultException e) {
			return null;
		}
	}

	@Override
	public boolean updateCcnIdnNumberInCsmrInfo(String csCcn, Long idnNumber) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			final Query query = createQuery("Update TbWtCsmrInfoEntity t set t.csCcnIdnId=? WHERE t.csCcn=? ");
			query.setParameter(1, idnNumber);
			query.setParameter(2, csCcn);
			updateValue = query.executeUpdate();
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			throw new FrameworkException("Exception In Updating CCN-IDN Number", e);
		}
		return upadateFlag;
	}
	@Override
	public void saveCcnStatusQuataDetails(TbWtCcnStatusQuotaInfo entity) {
		try {
			entityManager.persist(entity);
		} catch (final Exception e) {
			throw new FrameworkException("Error Occured During Save Of Save Ccn Status Quata Details", e);
		}

	}

	@Override
	public TbWtCcnStatusQuotaInfo getCcnStatusQuotaDetailsById(Long csStatusQuotaId) {
		try {
			final StringBuilder queryString = new StringBuilder(
					"select r from TbWtCcnStatusQuotaInfo r  where r.ccnStatusQuotaId=:csStatusQuotaId ");
			final Query query = entityManager.createQuery(queryString.toString());
			query.setParameter("csStatusQuotaId", csStatusQuotaId);
			return (TbWtCcnStatusQuotaInfo) query.getSingleResult();
		} catch (NoResultException e) {
			return null;
		}
	}

	@Override
	public boolean updateEditCcnQuotaDetails(TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			final Query query = createQuery("Update TbWtCcnStatusQuotaInfo t set t.aprvFlag=?,t.aprvBy=?,t.aprvDt=? "
					+ "WHERE t.ccnStatusQuotaId=? ");
			query.setParameter(1, tbWtCcnStatusQuotaDTO.getAprvFlag());
			query.setParameter(2, tbWtCcnStatusQuotaDTO.getAprvBy());
			query.setParameter(3, tbWtCcnStatusQuotaDTO.getAprvDt());
			query.setParameter(4, tbWtCcnStatusQuotaDTO.getCcnStatusQuotaId());
			updateValue = query.executeUpdate();
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			throw new FrameworkException(
					"Exception In Updating TbWtCcnStatusQuotaInfo For Edit CCN - Approval-Rejection", e);
		}
		return upadateFlag;
	}

	@Override
	public boolean updateCcnStatusInCsmrInfo(TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			final Query query = createQuery("Update TbWtCsmrInfoEntity t set t.csCcnStatus=?" + "WHERE t.csIdn=? ");
			query.setParameter(1, tbWtCcnStatusQuotaDTO.getCsCcnStatus());
			query.setParameter(2, tbWtCcnStatusQuotaDTO.getCsId());
			updateValue = query.executeUpdate();
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			throw new FrameworkException("Exception In Updating TbWtCsmrInfoEntity For Edit CCN Status", e);
		}
		return upadateFlag;
	}

	@Override
	public Object getEditCcnStatusQuotaAprv(String csCcn, String aprvFlag,String flag) {
		Object results = null;
		String sqlString = "select aprv_flag from TB_WT_CCN_STATUS_QUOTA_INFO where cs_ccn=:csCcn and aprv_flag=:aprvFlag and STATUS_QUOTA_FLAG=:flag order by 1 desc limit 1";
		final Query query = createNativeQuery(sqlString);
		query.setParameter("csCcn", csCcn);
		query.setParameter("aprvFlag", aprvFlag);
		query.setParameter("flag", flag);
		try {
			results = query.getSingleResult();
		} catch (final Exception e) {
		}
		return results;
	}
	
	@Override
	public boolean updateCcnC10ValueInCsmrInfo(TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			final Query query = createQuery("Update TbWtCsmrInfoEntity t set t.csQuotaKl=?" + "WHERE t.csIdn=? ");
			query.setParameter(1, tbWtCcnStatusQuotaDTO.getCsQuotaKl());
			query.setParameter(2, tbWtCcnStatusQuotaDTO.getCsId());
			updateValue = query.executeUpdate();
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			throw new FrameworkException("Exception In Updating TbWtCsmrInfoEntity For Edit CCN C10 Value", e);
		}
		return upadateFlag;
	}

	@Override
	public Object getCcnIdnApprovalStatus(String idnNumber, String aprvFlag, String flag) {
	
			Object results = null;
			String sqlString = "select aprv_flag from TB_WT_CCN_STATUS_QUOTA_INFO where CS_CCN_IDN_ID=:idnNumber and aprv_flag=:aprvFlag and STATUS_QUOTA_FLAG=:flag order by 1 desc limit 1";
			final Query query = createNativeQuery(sqlString);
			query.setParameter("idnNumber", idnNumber);
			query.setParameter("aprvFlag", aprvFlag);
			query.setParameter("flag", flag);
			try {
				results = query.getSingleResult();
			} catch (final Exception e) {
			}
			return results;
		
	}

	@Override
	public TbWTCsmrInfoEditEntity getccnDetailsforPendingApproval(String csCcn, Long locId) {
		// TODO Auto-generated method stub
		final Query query = entityManager
				.createQuery("SELECT c FROM TbWTCsmrInfoEditEntity c WHERE c.csCcn=? and c.locId=? and c.approvalStatus='P'and c.isDeleted='N' order by c.editCsIdn desc ");
		query.setParameter(1, csCcn);
		query.setParameter(2, locId);
		query.setMaxResults(1);
		List<TbWTCsmrInfoEditEntity> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		} else {
			return null;
		}
	}
	@Override
	public void saveConsumerEditDetails(TbWtCsmrAddEditEntity entity) {
		try {
			entityManager.persist(entity);
		} catch (final Exception e) {
			throw new FrameworkException("Error Occured During Save Of Consumer Edit Detail", e);
		}	
	}

	@Override
	public TbWtCsmrAddEditEntity getEditConsumerDetailsById(Long csAddId) {
		try {
			final StringBuilder queryString = new StringBuilder(
					"select r from TbWtCsmrAddEditEntity r  where r.csAddEditId=:csAddId ");
			final Query query = entityManager.createQuery(queryString.toString());
			query.setParameter("csAddId", csAddId);
			return (TbWtCsmrAddEditEntity) query.getSingleResult();
		} catch (NoResultException e) {
			return null;
		}
	}

	@Override
	public boolean updateEditConsumerDetails(TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			final Query query = createQuery("Update TbWtCsmrAddEditEntity t set t.aprvFlag=?,t.aprvBy=?,t.aprvDt=? "
					+ "WHERE t.csAddEditId=? ");
			query.setParameter(1, tbWtCcnStatusQuotaDTO.getAprvFlag());
			query.setParameter(2, tbWtCcnStatusQuotaDTO.getAprvBy());
			query.setParameter(3, tbWtCcnStatusQuotaDTO.getAprvDt());
			query.setParameter(4, tbWtCcnStatusQuotaDTO.getCcnStatusQuotaId());
			updateValue = query.executeUpdate();
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			throw new FrameworkException(
					"Exception In Updating TbWtCsmrAddEditEntity For Edit Consumer Details - Approval-Rejection", e);
		}
		return upadateFlag;
	}

	@Override
	public Object checkEditConsumerAprvDetails(Long csIdn, String aprvFlag) {
		Object results = null;
		String sqlString = "select APRV_FLAG from TB_WT_CSMR_ADD_EDIT where CS_ID=:csIdn and APRV_FLAG=:aprvFlag order by 1 desc limit 1";
		final Query query = createNativeQuery(sqlString);
		query.setParameter("csIdn", csIdn);
		query.setParameter("aprvFlag", aprvFlag);
		try {
			results = query.getSingleResult();
		} catch (final Exception e) {
		}
		return results;
	}
	
    @Override
    public void updateApplicationMaster(String idnNumber) {
        final Query query = createNativeQuery(
                "update TB_CFC_APPLICATION_MST ar SET ar.IDN_ISAPPROVED ='Y' where  ar.REF_NO=:idnNumber");
        query.setParameter("idnNumber", idnNumber);
        query.executeUpdate();
    }
    
    @Override
    public List<TbWtCsmrInfoEntity> getApplicantInformationByRefNo(String refNo, long orgId){
        try {
            final Query query = entityManager
                    .createQuery("SELECT c FROM TbWtCsmrInfoEntity c WHERE c.remark=? and c.orgId=?");
            query.setParameter(1, refNo);
            query.setParameter(2, orgId);            
            return query.getResultList();
        } catch (Exception e) {
            return null;
        }

    }

    @Override
    public List<TbWtCsmrInfoEntity> getccnDataFromCsmrInfoByLocId(Date fromDate,Date toDate) {
        // TODO Auto-generated method stub
        try {
            final StringBuilder queryString = new StringBuilder(
                    "select a  from TbWtCsmrInfoEntity a where  a.isDeleted=:isDeletedFlag and  a.createdDate BETWEEN :fromDate AND :toDate ");
            final Query query = entityManager.createQuery(queryString.toString());
            //query.setParameter("LocID", LocID);
            query.setParameter("isDeletedFlag", "N");//Performance Fix Bind Results
            query.setParameter("fromDate", fromDate);
            query.setParameter("toDate", toDate);
            /*if( limit>0)
            query.setMaxResults( limit);*/
            //query.setFirstResult(pageIndex);
            return  query.getResultList();
        } catch (NoResultException e) {
            // TODO: handle exception
            return null;
        }
    }
    
    //ENH 102063 BBPS implementation for Aqua
    @Override
    public TbKCsmrInfoMH getConnectionDetailsById(Long csIdn) {
        TbKCsmrInfoMH master = null;
        final Query query = entityManager.createQuery("SELECT c FROM TbKCsmrInfoMH c WHERE c.csIdn=?");
        query.setParameter(1, csIdn);
        master = (TbKCsmrInfoMH) query.getSingleResult();
        return master;
    }
    
    @Override
    public List<Object[]> getGeneratedCcnList(Long locId) {
        List<Object[]> results = null;
            String sqlString = "select CS_CCN,CS_COD_DWZID1,CS_COD_DWZID2,CS_COD_DWZID3,APRVL_DATE from tb_wt_csmr_info where APRVL_DATE BETWEEN DATE_SUB(APRVL_DATE,INTERVAL 1 DAY) and date_add(APRVL_DATE, INTERVAL 30 DAY) and LOC_ID\r\n" + 
                    "in (select distinct p.LOC_ID from TB_LOCATION_MAS p  where (p.LOC_UNDER_LOCATION in(select q.LOC_ID from TB_LOCATION_MAS q where (q.LOC_UNDER_LOCATION=:locId or q.LOC_ID=:locId)) or p.LOC_ID in \r\n" + 
                    "            (select r.LOC_ID from TB_LOCATION_MAS r where (r.LOC_UNDER_LOCATION=:locId or r.LOC_ID=:locId))) and upper(p.loc_name_reg) not like '%Zone%')";
            final Query query = createNativeQuery(sqlString);
            query.setParameter("locId", locId);
            try {
                    results = query.getResultList();
            } catch (final Exception e) {
            }
            return results;
    }

    @Override
    public TbWtCsmrInfoEntity getCcnDetailsByAppId(long applicationId, long orgId) {

        try {
            final Query query = entityManager
                    .createQuery("SELECT c FROM TbWtCsmrInfoEntity c WHERE c.apmApplicationId=? and c.orgId=? and csCcn is not null");
            query.setParameter(1, applicationId);
            query.setParameter(2, orgId);
            final TbWtCsmrInfoEntity master = (TbWtCsmrInfoEntity) query.getSingleResult();            
            return master;
        } catch (Exception e) {
            return null;
        }

    
    }

    @Override
    public TbWtCsmrInfoEntity getCcnDetailsByCsCcnIdnId(long csCcnIdnId, long orgId) {
        try {
            final Query query = entityManager
                    .createQuery("SELECT c FROM TbWtCsmrInfoEntity c WHERE c.csCcnIdnId=? and c.orgId=? and csCcn is not null");
            query.setParameter(1, csCcnIdnId);
            query.setParameter(2, orgId);
            final TbWtCsmrInfoEntity master = (TbWtCsmrInfoEntity) query.getSingleResult();            
            return master;
        } catch (Exception e) {
            return null;
        }
    }
    
    
    @SuppressWarnings("unchecked")
    @Override
    public List<TbWtCsmrInfoEntity> getccnList() {

        List<TbWtCsmrInfoEntity> ccnList = null;
        final Query query = entityManager
                .createQuery("SELECT r FROM TbWtCsmrInfoEntity r");


        ccnList = query.getResultList();

        return ccnList;
    }

    @Override
    public List<Object[]> getUpdatedCcnList(String fromDate, String toDate) {
        List<Object[]> results = null;
        String sqlString = "-- csmr info part\r\n" + 
                "\r\n" + 
                "select a.*,b.CMR_CPD_MTRSTATUS,c.CPD_value Latest_Meter_Status,b.CREATED_DATE reading_CREATED_DATE,b.UPDATED_DATE reading_UPDATED_DATE from\r\n" + 
                "(select x.*,max(CMR_ID) CMR_ID from\r\n" + 
                "(select a.CS_ID,CCN_Number,CCN_Holder_name,CCN_Status,DATE_OF_INSTALATION,SLUM_NSLUM,METER_NMETER,NO_OF_FLATS,CCNSIZE,GROUP_CATEGORY,CCN_Category,\r\n" + 
                "SAC_NO,csmr_CREATED_DATE,csmr_UPDATED_DATE,b.ADDRESS,address_CREATED_DATE,address_UPDATED_DATE,c.METER_SIZE,c.METER_MAKE,meter_CREATED_DATE,\r\n" + 
                "meter_UPDATED_DATE\r\n" + 
                "-- ,Latest_Meter_Status,reading_CREATED_DATE,reading_UPDATED_DATE\r\n" + 
                "from\r\n" + 
                "\r\n" + 
                "(select CS_ID,cs_ccn CCN_Number,\r\n" + 
                "CONCAT(IF(CS_NAME IS NULL,'',CS_NAME),',',IF(CS_MNAME IS NULL,'',CS_MNAME),',',IF(CS_LNAME IS NULL,'',CS_LNAME)) CCN_Holder_name,\r\n" + 
                "CS_CCNSTATUS CCN_Status,CS_DATE DATE_OF_INSTALATION,\r\n" + 
                "(SELECT CPD_DESC FROM TB_COMPARAM_DET WHERE CPD_ID=SLUM_N_NSLUM) SLUM_NSLUM,\r\n" + 
                "(SELECT CPD_DESC FROM TB_COMPARAM_DET WHERE CPD_ID=CS_METEREDCCN) METER_NMETER,NO_OF_FLATS NO_OF_FLATS,\r\n" + 
                "(SELECT CPD_DESC FROM TB_COMPARAM_DET WHERE CPD_ID=CS_CCNSIZE) CCNSIZE,\r\n" + 
                "(SELECT CPD_DESC FROM TB_COMPARAM_DET WHERE CPD_ID=GROUP_CATEGORY) GROUP_CATEGORY,\r\n" + 
                "(SELECT COD_DESC FROM TB_COMPARENT_DET WHERE COD_ID=CS_TRM_GROUP1) CCN_Category,\r\n" + 
                "PM_PROP_NO SAC_NO,CS_METER_ID,CREATED_DATE csmr_CREATED_DATE,UPDATED_DATE csmr_UPDATED_DATE\r\n" + 
                "from tb_wt_csmr_info\r\n" + 
                "where UPDATED_DATE between :fromDate and :toDate\r\n" + 
                "-- and cs_ccn='LXR3602000'\r\n" + 
                ") a\r\n" + 
                "\r\n" + 
                "left join\r\n" + 
                "\r\n" + 
                "(select CS_ID,CONCAT(IF(CS_ADDRESS_LINE1 IS NULL,'',CS_ADDRESS_LINE1),',',IF(CS_ADDRESS_LINE2 IS NULL,'',CS_ADDRESS_LINE2),',',\r\n" + 
                "IF(CS_ADDRESS_LINE3 IS NULL,'',CS_ADDRESS_LINE3),',',IF(CS_ADDRESS_LINE4 IS NULL,'',CS_ADDRESS_LINE4)) ADDRESS,\r\n" + 
                "CREATED_DATE address_CREATED_DATE,UPDATED_DATE address_UPDATED_DATE\r\n" + 
                "from TB_WT_CSMR_ADD\r\n" + 
                "where CS_ID in (select CS_ID from tb_wt_csmr_info where UPDATED_DATE between :fromDate and :toDate)\r\n" + 
                "-- where CS_ID = 182629\r\n" + 
                ") b on a.CS_ID = b.CS_ID\r\n" + 
                "\r\n" + 
                "left join\r\n" + 
                "\r\n" + 
                "(select d.cs_id,METER_ID,b.CPD_DESC METER_SIZE,c.CPD_DESC METER_MAKE,a.CREATED_DATE meter_CREATED_DATE,a.UPDATED_DATE meter_UPDATED_DATE\r\n" + 
                "from TB_WT_METER_MAS a,TB_COMPARAM_DET b,TB_COMPARAM_DET c,tb_wt_csmr_info d\r\n" + 
                "where a.MM_METER_SIZE_ID=b.CPD_ID\r\n" + 
                "and a.MM_MTRMAKE=c.CPD_ID\r\n" + 
                "and a.METER_ID = d.CS_METER_ID\r\n" + 
                "and d.cs_id in (select CS_ID from tb_wt_csmr_info where UPDATED_DATE between :fromDate and :toDate)\r\n" + 
                "-- and cs_id = 1320733\r\n" + 
                ") c on a.cs_id = c.cs_id\r\n" + 
                ") x\r\n" + 
                "left join TB_WT_METER_READING y on x.cs_id = y.CMR_CCN_ID\r\n" + 
                "left join TB_FINANCIALYEAR z on CMR_FY_ID=FA_YEARID \r\n" + 
                "left join ABM_CYCLE_MASTER v on CMR_CYCLE_ID=CYCLE_ID\r\n" + 
                "group by x.CS_ID,CCN_Number,CCN_Holder_name,CCN_Status,DATE_OF_INSTALATION,SLUM_NSLUM,METER_NMETER,NO_OF_FLATS,CCNSIZE,GROUP_CATEGORY,CCN_Category,\r\n" + 
                "SAC_NO,csmr_CREATED_DATE,csmr_UPDATED_DATE,x.ADDRESS,address_CREATED_DATE,address_UPDATED_DATE,x.METER_SIZE,x.METER_MAKE,meter_CREATED_DATE,\r\n" + 
                "meter_UPDATED_DATE \r\n" + 
                ") a\r\n" + 
                "left join TB_WT_METER_READING b on a.CS_ID = b.CMR_CCN_ID and a.CMR_ID = b.CMR_ID\r\n" + 
                "left join TB_COMPARAM_DET c on b.CMR_CPD_MTRSTATUS = c.CPD_ID\r\n" + 
                "\r\n" + 
                "UNION\r\n" + 
                "\r\n" + 
                "-- address part\r\n" + 
                "\r\n" + 
                "select a.*,b.CMR_CPD_MTRSTATUS,c.CPD_value Latest_Meter_Status,b.CREATED_DATE reading_CREATED_DATE,b.UPDATED_DATE reading_UPDATED_DATE from\r\n" + 
                "(select x.*,max(CMR_ID) CMR_ID from\r\n" + 
                "(select a.CS_ID,CCN_Number,CCN_Holder_name,CCN_Status,DATE_OF_INSTALATION,SLUM_NSLUM,METER_NMETER,NO_OF_FLATS,CCNSIZE,GROUP_CATEGORY,CCN_Category,\r\n" + 
                "SAC_NO,csmr_CREATED_DATE,csmr_UPDATED_DATE,a.ADDRESS,address_CREATED_DATE,address_UPDATED_DATE,c.METER_SIZE,c.METER_MAKE,meter_CREATED_DATE,\r\n" + 
                "meter_UPDATED_DATE\r\n" + 
                "from\r\n" + 
                "\r\n" + 
                "(select CS_ID,CONCAT(IF(CS_ADDRESS_LINE1 IS NULL,'',CS_ADDRESS_LINE1),',',IF(CS_ADDRESS_LINE2 IS NULL,'',CS_ADDRESS_LINE2),',',\r\n" + 
                "IF(CS_ADDRESS_LINE3 IS NULL,'',CS_ADDRESS_LINE3),',',IF(CS_ADDRESS_LINE4 IS NULL,'',CS_ADDRESS_LINE4)) ADDRESS,\r\n" + 
                "CREATED_DATE address_CREATED_DATE,UPDATED_DATE address_UPDATED_DATE\r\n" + 
                "from TB_WT_CSMR_ADD\r\n" + 
                "where UPDATED_DATE between :fromDate and :toDate\r\n" + 
                ") a\r\n" + 
                "\r\n" + 
                "left join\r\n" + 
                "\r\n" + 
                "(select CS_ID,cs_ccn CCN_Number,\r\n" + 
                "CONCAT(IF(CS_NAME IS NULL,'',CS_NAME),',',IF(CS_MNAME IS NULL,'',CS_MNAME),',',IF(CS_LNAME IS NULL,'',CS_LNAME)) CCN_Holder_name,\r\n" + 
                "CS_CCNSTATUS CCN_Status,CS_DATE DATE_OF_INSTALATION,\r\n" + 
                "(SELECT CPD_DESC FROM TB_COMPARAM_DET WHERE CPD_ID=SLUM_N_NSLUM) SLUM_NSLUM,\r\n" + 
                "(SELECT CPD_DESC FROM TB_COMPARAM_DET WHERE CPD_ID=CS_METEREDCCN) METER_NMETER,NO_OF_FLATS NO_OF_FLATS,\r\n" + 
                "(SELECT CPD_DESC FROM TB_COMPARAM_DET WHERE CPD_ID=CS_CCNSIZE) CCNSIZE,\r\n" + 
                "(SELECT CPD_DESC FROM TB_COMPARAM_DET WHERE CPD_ID=GROUP_CATEGORY) GROUP_CATEGORY,\r\n" + 
                "(SELECT COD_DESC FROM TB_COMPARENT_DET WHERE COD_ID=CS_TRM_GROUP1) CCN_Category,\r\n" + 
                "PM_PROP_NO SAC_NO,CS_METER_ID,CREATED_DATE csmr_CREATED_DATE,UPDATED_DATE csmr_UPDATED_DATE\r\n" + 
                "from tb_wt_csmr_info\r\n" + 
                "where CS_ID in (select CS_ID from TB_WT_CSMR_ADD where UPDATED_DATE between :fromDate and :toDate)\r\n" + 
                ") b on a.CS_ID = b.CS_ID\r\n" + 
                "\r\n" + 
                "left join\r\n" + 
                "\r\n" + 
                "(select d.cs_id,METER_ID,b.CPD_DESC METER_SIZE,c.CPD_DESC METER_MAKE,a.CREATED_DATE meter_CREATED_DATE,a.UPDATED_DATE meter_UPDATED_DATE\r\n" + 
                "from TB_WT_METER_MAS a,TB_COMPARAM_DET b,TB_COMPARAM_DET c,tb_wt_csmr_info d\r\n" + 
                "where a.MM_METER_SIZE_ID=b.CPD_ID\r\n" + 
                "and a.MM_MTRMAKE=c.CPD_ID\r\n" + 
                "and a.METER_ID = d.CS_METER_ID\r\n" + 
                "and d.cs_id in (select CS_ID from TB_WT_CSMR_ADD where UPDATED_DATE between :fromDate and :toDate)\r\n" + 
                ") c on a.cs_id = c.cs_id\r\n" + 
                ") x\r\n" + 
                "left join TB_WT_METER_READING y on x.cs_id = y.CMR_CCN_ID\r\n" + 
                "left join TB_FINANCIALYEAR z on CMR_FY_ID=FA_YEARID \r\n" + 
                "left join ABM_CYCLE_MASTER v on CMR_CYCLE_ID=CYCLE_ID\r\n" + 
                "group by x.CS_ID,CCN_Number,CCN_Holder_name,CCN_Status,DATE_OF_INSTALATION,SLUM_NSLUM,METER_NMETER,NO_OF_FLATS,CCNSIZE,GROUP_CATEGORY,CCN_Category,\r\n" + 
                "SAC_NO,csmr_CREATED_DATE,csmr_UPDATED_DATE,x.ADDRESS,address_CREATED_DATE,address_UPDATED_DATE,x.METER_SIZE,x.METER_MAKE,meter_CREATED_DATE,\r\n" + 
                "meter_UPDATED_DATE \r\n" + 
                ") a\r\n" + 
                "left join TB_WT_METER_READING b on a.CS_ID = b.CMR_CCN_ID and a.CMR_ID = b.CMR_ID\r\n" + 
                "left join TB_COMPARAM_DET c on b.CMR_CPD_MTRSTATUS = c.CPD_ID\r\n" + 
                "\r\n" + 
                "\r\n" + 
                "UNION\r\n" + 
                "\r\n" + 
                "-- meter master part\r\n" + 
                "\r\n" + 
                "select a.*,b.CMR_CPD_MTRSTATUS,c.CPD_value Latest_Meter_Status,b.CREATED_DATE reading_CREATED_DATE,b.UPDATED_DATE reading_UPDATED_DATE from\r\n" + 
                "(select x.*,max(CMR_ID) CMR_ID from\r\n" + 
                "(select a.CS_ID,CCN_Number,CCN_Holder_name,CCN_Status,DATE_OF_INSTALATION,SLUM_NSLUM,METER_NMETER,NO_OF_FLATS,CCNSIZE,GROUP_CATEGORY,CCN_Category,\r\n" + 
                "SAC_NO,csmr_CREATED_DATE,csmr_UPDATED_DATE,c.ADDRESS,address_CREATED_DATE,address_UPDATED_DATE,a.METER_SIZE,a.METER_MAKE,meter_CREATED_DATE,\r\n" + 
                "meter_UPDATED_DATE\r\n" + 
                "from\r\n" + 
                "\r\n" + 
                "(select d.cs_id,METER_ID,b.CPD_DESC METER_SIZE,c.CPD_DESC METER_MAKE,a.CREATED_DATE meter_CREATED_DATE,a.UPDATED_DATE meter_UPDATED_DATE\r\n" + 
                "from TB_WT_METER_MAS a,TB_COMPARAM_DET b,TB_COMPARAM_DET c,tb_wt_csmr_info d\r\n" + 
                "where a.MM_METER_SIZE_ID=b.CPD_ID\r\n" + 
                "and a.MM_MTRMAKE=c.CPD_ID\r\n" + 
                "and a.METER_ID = d.CS_METER_ID\r\n" + 
                "and a.UPDATED_DATE between :fromDate and :toDate\r\n" + 
                ") a\r\n" + 
                "\r\n" + 
                "left join\r\n" + 
                "\r\n" + 
                "(select CS_ID,cs_ccn CCN_Number,\r\n" + 
                "CONCAT(IF(CS_NAME IS NULL,'',CS_NAME),',',IF(CS_MNAME IS NULL,'',CS_MNAME),',',IF(CS_LNAME IS NULL,'',CS_LNAME)) CCN_Holder_name,\r\n" + 
                "CS_CCNSTATUS CCN_Status,CS_DATE DATE_OF_INSTALATION,\r\n" + 
                "(SELECT CPD_DESC FROM TB_COMPARAM_DET WHERE CPD_ID=SLUM_N_NSLUM) SLUM_NSLUM,\r\n" + 
                "(SELECT CPD_DESC FROM TB_COMPARAM_DET WHERE CPD_ID=CS_METEREDCCN) METER_NMETER,NO_OF_FLATS NO_OF_FLATS,\r\n" + 
                "(SELECT CPD_DESC FROM TB_COMPARAM_DET WHERE CPD_ID=CS_CCNSIZE) CCNSIZE,\r\n" + 
                "(SELECT CPD_DESC FROM TB_COMPARAM_DET WHERE CPD_ID=GROUP_CATEGORY) GROUP_CATEGORY,\r\n" + 
                "(SELECT COD_DESC FROM TB_COMPARENT_DET WHERE COD_ID=CS_TRM_GROUP1) CCN_Category,\r\n" + 
                "PM_PROP_NO SAC_NO,CS_METER_ID,CREATED_DATE csmr_CREATED_DATE,UPDATED_DATE csmr_UPDATED_DATE\r\n" + 
                "from tb_wt_csmr_info\r\n" + 
                "where CS_ID in (select d.cs_id from TB_WT_METER_MAS a,TB_COMPARAM_DET b,TB_COMPARAM_DET c,tb_wt_csmr_info d\r\n" + 
                "where a.MM_METER_SIZE_ID=b.CPD_ID\r\n" + 
                "and a.MM_MTRMAKE=c.CPD_ID\r\n" + 
                "and a.METER_ID = d.CS_METER_ID\r\n" + 
                "and a.UPDATED_DATE between :fromDate and :toDate)\r\n" + 
                ") b on a.CS_ID = b.CS_ID\r\n" + 
                "\r\n" + 
                "left join\r\n" + 
                "\r\n" + 
                "(select CS_ID,CONCAT(IF(CS_ADDRESS_LINE1 IS NULL,'',CS_ADDRESS_LINE1),',',IF(CS_ADDRESS_LINE2 IS NULL,'',CS_ADDRESS_LINE2),',',\r\n" + 
                "IF(CS_ADDRESS_LINE3 IS NULL,'',CS_ADDRESS_LINE3),',',IF(CS_ADDRESS_LINE4 IS NULL,'',CS_ADDRESS_LINE4)) ADDRESS,\r\n" + 
                "CREATED_DATE address_CREATED_DATE,UPDATED_DATE address_UPDATED_DATE\r\n" + 
                "from TB_WT_CSMR_ADD\r\n" + 
                "where CS_ID in (select d.cs_id from TB_WT_METER_MAS a,TB_COMPARAM_DET b,TB_COMPARAM_DET c,tb_wt_csmr_info d\r\n" + 
                "where a.MM_METER_SIZE_ID=b.CPD_ID\r\n" + 
                "and a.MM_MTRMAKE=c.CPD_ID\r\n" + 
                "and a.METER_ID = d.CS_METER_ID\r\n" + 
                "and a.UPDATED_DATE between :fromDate and :toDate)\r\n" + 
                ") c on a.cs_id = c.cs_id\r\n" + 
                ") x\r\n" + 
                "left join TB_WT_METER_READING y on x.cs_id = y.CMR_CCN_ID\r\n" + 
                "left join TB_FINANCIALYEAR z on CMR_FY_ID=FA_YEARID \r\n" + 
                "left join ABM_CYCLE_MASTER v on CMR_CYCLE_ID=CYCLE_ID\r\n" + 
                "group by x.CS_ID,CCN_Number,CCN_Holder_name,CCN_Status,DATE_OF_INSTALATION,SLUM_NSLUM,METER_NMETER,NO_OF_FLATS,CCNSIZE,GROUP_CATEGORY,CCN_Category,\r\n" + 
                "SAC_NO,csmr_CREATED_DATE,csmr_UPDATED_DATE,x.ADDRESS,address_CREATED_DATE,address_UPDATED_DATE,x.METER_SIZE,x.METER_MAKE,meter_CREATED_DATE,\r\n" + 
                "meter_UPDATED_DATE \r\n" + 
                ") a\r\n" + 
                "left join TB_WT_METER_READING b on a.CS_ID = b.CMR_CCN_ID and a.CMR_ID = b.CMR_ID\r\n" + 
                "left join TB_COMPARAM_DET c on b.CMR_CPD_MTRSTATUS = c.CPD_ID\r\n" + 
                "\r\n" + 
                "\r\n" + 
                "UNION\r\n" + 
                "\r\n" + 
                "-- Meter reading part\r\n" + 
                "\r\n" + 
                "select a.CS_ID,CCN_Number,CCN_Holder_name,CCN_Status,DATE_OF_INSTALATION,SLUM_NSLUM,METER_NMETER,NO_OF_FLATS,CCNSIZE,GROUP_CATEGORY,CCN_Category,\r\n" + 
                "SAC_NO,csmr_CREATED_DATE,csmr_UPDATED_DATE,c.ADDRESS,address_CREATED_DATE,address_UPDATED_DATE,d.METER_SIZE,d.METER_MAKE,meter_CREATED_DATE,\r\n" + 
                "meter_UPDATED_DATE,CMR_ID,CMR_CPD_MTRSTATUS,Latest_Meter_Status,reading_CREATED_DATE,reading_UPDATED_DATE\r\n" + 
                "from\r\n" + 
                "\r\n" + 
                "(select a.*,b.CMR_CPD_MTRSTATUS,c.CPD_value Latest_Meter_Status,b.CREATED_DATE reading_CREATED_DATE,b.UPDATED_DATE reading_UPDATED_DATE from\r\n" + 
                "(SELECT CMR_CCN_ID CS_ID,max(CMR_ID) CMR_ID\r\n" + 
                "FROM TB_WT_METER_READING A,TB_FINANCIALYEAR B,ABM_CYCLE_MASTER C\r\n" + 
                "WHERE CMR_FY_ID=FA_YEARID \r\n" + 
                "AND CMR_CYCLE_ID=CYCLE_ID \r\n" + 
                "AND A.ISDELETED='N'\r\n" + 
                "and A.CREATED_DATE between :fromDate and :toDate\r\n" + 
                "-- and CMR_CCN_ID = 182629\r\n" + 
                "group by CMR_CCN_ID\r\n" + 
                ") a,TB_WT_METER_READING b,TB_COMPARAM_DET c\r\n" + 
                "where a.CMR_ID = b.CMR_ID\r\n" + 
                "and a.CS_ID = b.CMR_CCN_ID\r\n" + 
                "and b.CMR_CPD_MTRSTATUS = c.CPD_ID\r\n" + 
                ") a\r\n" + 
                "\r\n" + 
                "left join\r\n" + 
                "\r\n" + 
                "(select CS_ID,cs_ccn CCN_Number,\r\n" + 
                "CONCAT(IF(CS_NAME IS NULL,'',CS_NAME),',',IF(CS_MNAME IS NULL,'',CS_MNAME),',',IF(CS_LNAME IS NULL,'',CS_LNAME)) CCN_Holder_name,\r\n" + 
                "CS_CCNSTATUS CCN_Status,CS_DATE DATE_OF_INSTALATION,\r\n" + 
                "(SELECT CPD_DESC FROM TB_COMPARAM_DET WHERE CPD_ID=SLUM_N_NSLUM) SLUM_NSLUM,\r\n" + 
                "(SELECT CPD_DESC FROM TB_COMPARAM_DET WHERE CPD_ID=CS_METEREDCCN) METER_NMETER,NO_OF_FLATS NO_OF_FLATS,\r\n" + 
                "(SELECT CPD_DESC FROM TB_COMPARAM_DET WHERE CPD_ID=CS_CCNSIZE) CCNSIZE,\r\n" + 
                "(SELECT CPD_DESC FROM TB_COMPARAM_DET WHERE CPD_ID=GROUP_CATEGORY) GROUP_CATEGORY,\r\n" + 
                "(SELECT COD_DESC FROM TB_COMPARENT_DET WHERE COD_ID=CS_TRM_GROUP1) CCN_Category,\r\n" + 
                "PM_PROP_NO SAC_NO,CS_METER_ID,CREATED_DATE csmr_CREATED_DATE,UPDATED_DATE csmr_UPDATED_DATE\r\n" + 
                "from tb_wt_csmr_info\r\n" + 
                "where CS_ID in (select CS_ID from\r\n" + 
                "(SELECT CMR_CCN_ID CS_ID,max(CMR_ID) CMR_ID\r\n" + 
                "FROM TB_WT_METER_READING A,TB_FINANCIALYEAR B,ABM_CYCLE_MASTER C\r\n" + 
                "WHERE CMR_FY_ID=FA_YEARID \r\n" + 
                "AND CMR_CYCLE_ID=CYCLE_ID \r\n" + 
                "AND A.ISDELETED='N'\r\n" + 
                "and A.CREATED_DATE between :fromDate and :toDate\r\n" + 
                "group by CMR_CCN_ID\r\n" + 
                ") a,TB_WT_METER_READING b,TB_COMPARAM_DET c\r\n" + 
                "where a.CMR_ID = b.CMR_ID\r\n" + 
                "and a.CS_ID = b.CMR_CCN_ID\r\n" + 
                "and b.CMR_CPD_MTRSTATUS = c.CPD_ID)\r\n" + 
                ") b on a.CS_ID = b.CS_ID\r\n" + 
                "\r\n" + 
                "left join\r\n" + 
                "\r\n" + 
                "(select CS_ID,CONCAT(IF(CS_ADDRESS_LINE1 IS NULL,'',CS_ADDRESS_LINE1),',',IF(CS_ADDRESS_LINE2 IS NULL,'',CS_ADDRESS_LINE2),',',\r\n" + 
                "IF(CS_ADDRESS_LINE3 IS NULL,'',CS_ADDRESS_LINE3),',',IF(CS_ADDRESS_LINE4 IS NULL,'',CS_ADDRESS_LINE4)) ADDRESS,\r\n" + 
                "CREATED_DATE address_CREATED_DATE,UPDATED_DATE address_UPDATED_DATE\r\n" + 
                "from TB_WT_CSMR_ADD\r\n" + 
                "where CS_ID in (select CS_ID from\r\n" + 
                "(SELECT CMR_CCN_ID CS_ID,max(CMR_ID) CMR_ID\r\n" + 
                "FROM TB_WT_METER_READING A,TB_FINANCIALYEAR B,ABM_CYCLE_MASTER C\r\n" + 
                "WHERE CMR_FY_ID=FA_YEARID \r\n" + 
                "AND CMR_CYCLE_ID=CYCLE_ID \r\n" + 
                "AND A.ISDELETED='N'\r\n" + 
                "and A.CREATED_DATE between :fromDate and :toDate\r\n" + 
                "group by CMR_CCN_ID\r\n" + 
                ") a,TB_WT_METER_READING b,TB_COMPARAM_DET c\r\n" + 
                "where a.CMR_ID = b.CMR_ID\r\n" + 
                "and a.CS_ID = b.CMR_CCN_ID\r\n" + 
                "and b.CMR_CPD_MTRSTATUS = c.CPD_ID)\r\n" + 
                ") c on a.cs_id = c.cs_id\r\n" + 
                "\r\n" + 
                "left join\r\n" + 
                "\r\n" + 
                "(select d.cs_id,METER_ID,b.CPD_DESC METER_SIZE,c.CPD_DESC METER_MAKE,a.CREATED_DATE meter_CREATED_DATE,a.UPDATED_DATE meter_UPDATED_DATE\r\n" + 
                "from TB_WT_METER_MAS a,TB_COMPARAM_DET b,TB_COMPARAM_DET c,tb_wt_csmr_info d\r\n" + 
                "where a.MM_METER_SIZE_ID=b.CPD_ID\r\n" + 
                "and a.MM_MTRMAKE=c.CPD_ID\r\n" + 
                "and a.METER_ID = d.CS_METER_ID\r\n" + 
                "and d.cs_id in (select CS_ID from\r\n" + 
                "(SELECT CMR_CCN_ID CS_ID,max(CMR_ID) CMR_ID\r\n" + 
                "FROM TB_WT_METER_READING A,TB_FINANCIALYEAR B,ABM_CYCLE_MASTER C\r\n" + 
                "WHERE CMR_FY_ID=FA_YEARID \r\n" + 
                "AND CMR_CYCLE_ID=CYCLE_ID \r\n" + 
                "AND A.ISDELETED='N'\r\n" + 
                "and A.CREATED_DATE between :fromDate and :toDate\r\n" + 
                "group by CMR_CCN_ID\r\n" + 
                ") a,TB_WT_METER_READING b,TB_COMPARAM_DET c\r\n" + 
                "where a.CMR_ID = b.CMR_ID\r\n" + 
                "and a.CS_ID = b.CMR_CCN_ID\r\n" + 
                "and b.CMR_CPD_MTRSTATUS = c.CPD_ID)\r\n" + 
                ") d on a.cs_id = d.cs_id";
        final Query query = createNativeQuery(sqlString);
        query.setParameter("fromDate", fromDate);
        query.setParameter("toDate", toDate);
        try {
                results = query.getResultList();
        } catch (final Exception e) {
        }
        return results;
    }
}