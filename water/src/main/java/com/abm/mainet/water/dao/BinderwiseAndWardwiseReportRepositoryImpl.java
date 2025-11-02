package com.abm.mainet.water.dao;

import java.util.List;

import javax.persistence.Query;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.apache.log4j.Logger;
import org.springframework.stereotype.Repository;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.dao.AbstractDAO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.water.domain.CycleMasterEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;

@Primary @Repository
public class BinderwiseAndWardwiseReportRepositoryImpl extends AbstractDAO<TbWtCsmrInfoEntity>
		implements BinderwiseAndWardwiseReportRepository {
	private static final Logger LOGGER = Logger.getLogger(BinderwiseAndWardwiseReportRepositoryImpl.class);

	@Override
	public List<Object> fetchDistinctCycleDisplay() {
		List<Object> result = null;
		
		
		String qlString = "SELECT distinct(x.cycleDisplays) FROM CycleMasterEntity x";
		final Query query = createQuery(qlString);
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			LOGGER.error("Exception Fetching Distinct Cycle:", e);
			throw new FrameworkException("Exception Fetching Distinct Cycle", e);
		}
		return result;
	}

	@Override
	public List<Long> fetchCycleId(String cycle) {
		List<Long> result = null;
		CriteriaBuilder criteriaBuilder = this.entityManager.getCriteriaBuilder();
		CriteriaQuery<?> criteriaQuery = criteriaBuilder.createQuery();
		Root<CycleMasterEntity> cycleEntity = criteriaQuery.from(CycleMasterEntity.class);
		criteriaQuery.select(cycleEntity.get("cycleId"));
		criteriaQuery.where(criteriaBuilder.equal(cycleEntity.get("cycleDisplays"), cycle));
		Query query = this.entityManager.createQuery(criteriaQuery);
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			LOGGER.error("Exception Fetching Distinct Cycle:", e);
			throw new FrameworkException("Exception Fetching Distinct Cycle:", e);
		}

		return result;
	}

}
