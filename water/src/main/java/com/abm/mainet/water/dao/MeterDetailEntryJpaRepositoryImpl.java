package com.abm.mainet.water.dao;

import java.math.BigDecimal;
import java.util.List;

import javax.persistence.NoResultException;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dao.AbstractDAO;
import com.abm.mainet.common.domain.TbWorkOrderEntity;
import com.abm.mainet.water.domain.TbKCsmrInfoMH;
import com.abm.mainet.water.domain.TbMeterMasEntity;

/**
 * Repository : TbMeterMasEntity .
 */
@Primary @Repository
public class MeterDetailEntryJpaRepositoryImpl extends AbstractDAO<TbKCsmrInfoMH> implements MeterDetailEntryJpaRepository {

    private static final Logger LOGGER = LoggerFactory
            .getLogger(MeterDetailEntryJpaRepositoryImpl.class);
    private static final String YES = MainetConstants.Common_Constant.YES;

    private static final String SELECT_FROM_CSMR_INFO = "select csmrInfo from TbKCsmrInfoMH csmrInfo  WHERE csmrInfo.orgId=?1 and csmrInfo.applicationNo=?2"
            + " and csmrInfo.pcFlg='Y' and csmrInfo.csMeteredccn=?3";

    private static final String SELECT_FROM_WORK_ORDER = "select workOrd from TbWorkOrderEntity workOrd  WHERE workOrd.orgid=?1 and workOrd.woPrintFlg=?2 order by 1 desc";

    private static final String SELECT_FROM_METER_MAS = "select am from TbMeterMasEntity am  WHERE  am.orgid=?1 and am.tbCsmrInfo.csIdn=?2";

    @Override
    public boolean updateFormData(final TbMeterMasEntity entity) {
        entityManager.merge(entity);
        return true;
    }

    @Override
    public List<TbWorkOrderEntity> queryDataFromWorkOrderTab(final BigDecimal orgId) {
        final Query query = createQuery(SELECT_FROM_WORK_ORDER);

        query.setParameter(1, orgId.longValue());
        query.setParameter(2, YES);

        @SuppressWarnings("unchecked")
        final List<TbWorkOrderEntity> workOrderEntity = query.getResultList();
        return workOrderEntity;
    }

    @Override
    public TbKCsmrInfoMH getConnectionIdFromCsmrInfoUsingAppId(final Long applicationNumber, final Long orgId, final Long meter) {
        final Query query = createQuery(SELECT_FROM_CSMR_INFO);

        query.setParameter(1, orgId);
        query.setParameter(2, applicationNumber);
        query.setParameter(3, meter);

        try {
            final TbKCsmrInfoMH csmrInfo = (TbKCsmrInfoMH) query.getSingleResult();
            return csmrInfo;
        } catch (final NoResultException e) {
            LOGGER.error("No record for application number: " + applicationNumber, e);
            return null;
        }
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.dao.MeterDetailEntryJpaRepository#getMeterMasEntity(java.lang.Long)
     */
    @Override
    public boolean getMeterMasEntity(final Long csIdn, final Long orgId) {

        boolean flag = false;
        final Query query = createQuery(SELECT_FROM_METER_MAS);

        query.setParameter(1, orgId);
        query.setParameter(2, csIdn);

        final List<TbMeterMasEntity> csmrInfo = query.getResultList();
        if ((csmrInfo != null) && !csmrInfo.isEmpty()) {
            flag = true;
        }

        return flag;
    }
}