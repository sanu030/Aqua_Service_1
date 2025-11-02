package com.abm.mainet.water.dao;

import java.util.List;

import javax.persistence.NoResultException;
import javax.persistence.Query;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import com.abm.mainet.common.dao.AbstractDAO;
import com.abm.mainet.water.domain.CycleMasterEntity;
import com.abm.mainet.water.domain.MblMtrReadingEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;

@Primary
@Repository
public class MblMtrReadingRepositoryImpl extends AbstractDAO<MblMtrReadingEntity> implements MblMtrReadingRepository {

	private static final Logger log = Logger.getLogger(MblMtrReadingRepositoryImpl.class);

	@Override
	public TbWtCsmrInfoEntity getCsmrInfoByCcnId(String csCcn, Long orgId) {
		try {
			final StringBuilder queryString = new StringBuilder(
					" select c  from TbWtCsmrInfoEntity c where c.csCcn=:csCcn and c.orgId=:orgId ");
			final Query query = entityManager.createQuery(queryString.toString());
			query.setParameter("csCcn", csCcn);
			query.setParameter("orgId", orgId);

			return (TbWtCsmrInfoEntity) query.getSingleResult();
		} catch (NoResultException e) {
			log.error("Exception in getCsmrInfoByCcnId while getting info of Connection No:" + csCcn, e);
			return null;
		}
	}

	@Override
	public List<CycleMasterEntity> getMasCycleId(Long cycleQuarter) {
		try {
			final StringBuilder queryString = new StringBuilder(
					" select cme from CycleMasterEntity cme where cme.cycleQuarter=:cycleQuarter ");
			final Query query = entityManager.createQuery(queryString.toString());
			query.setParameter("cycleQuarter", cycleQuarter);

			return query.getResultList();
		} catch (NoResultException e) {
			log.error("Exception in getCycleId while getting the cycle id of CycleQuarter " + cycleQuarter, e);
			return null;
		}
	}

	@Override
	public Object[] fetchMeterReadingDetailsByCsIdn(Long csId, Long orgId) {
		List<Object[]> result = null;
		Object[] rs = null;
		final Query query = createNativeQuery(
				"SELECT mr.cmr_lst_rdg, mr.cmr_lst_rdg_date, mr.cmr_cpd_mtrstatus, mr.cmr_cpd_gap "
						+ "FROM tb_wt_meter_reading mr "
						+ "WHERE mr.cmr_ccn_id = :csId AND mr.orgid = :orgId AND mr.isdeleted = :isDeleted "
						+ "ORDER BY mr.cmr_lst_rdg_date DESC ");
		query.setParameter("csId", csId);
		query.setParameter("orgId", orgId);
		query.setParameter("isDeleted", "N");
		query.setMaxResults(1);

		try {
			result = query.getResultList();
			if ((result != null) && !result.isEmpty()) {
				rs = result.get(0);
			}
		} catch (NoResultException e) {
			log.error("Exception in fetchMeterReadingDetailsByCsIdn while getting info of Connection No:" + csId, e);
		}
		return rs;
	}

	@Override
	public MblMtrReadingEntity fetchMobileMeterReadingDtls(String csCcn, Long cmrCycleId, Long financialYearId,
			Long orgId) {
		try {
			final StringBuilder queryString = new StringBuilder(
					" select c  from MblMtrReadingEntity c where c.csCcn=:csCcn and c.orgId=:orgId and c.cmrCycleId = :cmrCycleId"
							+ " and c.financialYearId = :financialYearId and c.isDeleted = :isDeleted");
			final Query query = entityManager.createQuery(queryString.toString());
			query.setParameter("csCcn", csCcn);
			query.setParameter("orgId", orgId);
			query.setParameter("cmrCycleId", cmrCycleId);
			query.setParameter("financialYearId", financialYearId);
			query.setParameter("isDeleted", "N");
			query.setMaxResults(1);

			return (MblMtrReadingEntity) query.getSingleResult();
		} catch (NoResultException e) {
			log.error("Exception in fetchMobileMeterReadingDtls while getting info of Connection No:" + csCcn);
			return null;
		}
	}

	// This method is used in Meter Reading Controller
	@Override
	public MblMtrReadingEntity fetchMobileMeterReadingDtls(Long csId, Long cmrCycleId, Long financialYearId) {
		try {
			final StringBuilder queryString = new StringBuilder(
					" select c  from MblMtrReadingEntity c where c.csId=:csId and c.cmrCycleId = :cmrCycleId"
							+ " and c.financialYearId = :financialYearId and c.isDeleted = :isDeleted");
			final Query query = entityManager.createQuery(queryString.toString());
			query.setParameter("csId", csId);
			query.setParameter("cmrCycleId", cmrCycleId);
			query.setParameter("financialYearId", financialYearId);
			query.setParameter("isDeleted", "N");
			query.setMaxResults(1);

			return (MblMtrReadingEntity) query.getSingleResult();
		} catch (NoResultException e) {
			log.error("Exception in fetchMobileMeterReadingDtls while getting info of Connection No:" + csId);
			return null;
		}
	}

	@Override
	public MblMtrReadingEntity findMobileMeterReadingById(final Long cmrMobileId) {

		try {
			final Query query = entityManager.createQuery("Select mb from MblMtrReadingEntity mb where mb.cmrMobileId = ?1");
			query.setParameter(1, cmrMobileId);
			return (MblMtrReadingEntity) query.getSingleResult();
		} catch (NoResultException e) {
			log.error("Exception in fetchMobileMeterReadingDtls while getting info of Connection No:" + cmrMobileId);
			return null;
		}
	}

	@Override
	public void saveMobileMeterReadingDtls(final MblMtrReadingEntity entity) {
		entityManager.persist(entity);
	}

    @Override
    public int checkMeterReadingExist(Long csId, Long cmrCycleId, Long financialYearId) {
        try {
            final StringBuilder queryString = new StringBuilder(
                    " select count(*) from tb_wt_meter_reading where CMR_CCN_ID=:csId and CMR_FY_ID=:financialYearId and CMR_CYCLE_ID=:cmrCycleId and ISDELETED=:isDeleted");
            final Query query = entityManager.createNativeQuery(queryString.toString());
            query.setParameter("csId", csId);
            query.setParameter("cmrCycleId", cmrCycleId);
            query.setParameter("financialYearId", financialYearId);
            query.setParameter("isDeleted", "N");
            query.setMaxResults(1);
            return query.getFirstResult();
        } catch (NoResultException e) {
            log.error("Exception in fetchMobileMeterReadingDtls while getting info of Connection No:" + csId);
            return 1;
        }

    }
}