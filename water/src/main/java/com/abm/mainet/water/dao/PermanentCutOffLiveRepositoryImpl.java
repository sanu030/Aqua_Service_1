package com.abm.mainet.water.dao;

import java.util.Date;
import java.util.List;

import javax.persistence.NoResultException;
import javax.persistence.Query;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import com.abm.mainet.common.dao.AbstractDAO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.water.domain.TbPermanentlyCutOffEntity;
import com.abm.mainet.water.domain.TbWtBillMasEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;

@Primary @Repository
public class PermanentCutOffLiveRepositoryImpl extends AbstractDAO<TbPermanentlyCutOffEntity>
		implements PermanentCutOffLiveRepository {

	
	private static final Logger LOGGER = Logger.getLogger(PermanentCutOffLiveRepositoryImpl.class);

	/*Changes -connection should cut based on ward specific:locid pass in query */
	/*04-06-2019-Manish Chaurasiya*/
	@Override
	public TbWtCsmrInfoEntity fetchConnectionDetailsByConnNo(String csCcn, Long orgId,Long locId) {
		final StringBuilder queryString = new StringBuilder("select m from TbWtCsmrInfoEntity m where m.csCcn=:csCcn and m.orgId=:orgId and m.locId in (\r\n" + 
				"select a.locId from LocationMasEntity a where (a.autN2 in\r\n" + 
				" (select b.locId from LocationMasEntity b where (b.autN2=:locId or b.locId=:locId)) or a.locId in\r\n" + 
				" (select c.locId from LocationMasEntity c where (c.autN2=:locId or c.locId=:locId)))\r\n" + 
				"and upper(a.locNameEng) not like '%ZONE%') ");
		final Query query = createQuery(queryString.toString());
		query.setParameter("csCcn", csCcn);
		query.setParameter("orgId", orgId);
		query.setParameter("locId", locId);
		List<TbWtCsmrInfoEntity> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		} else {
			return null;
		}
		
		
	}
	//Changes in query:for isDeleted =N 
	//04-06-2019
	//Manish Chaurasiya-Defect: #8652
	@Override
	public Object[] fetchBillAndMeterDetailsByCsIdn(Long csIdn, Long orgid) {
		Object[] result=null;
		try {
			final Query query = createNativeQuery(
					"select a.BM_NO,a.BM_BILLDT,a.BM_TOTAL_AMOUNT,BM_BILL_TYPE,(select CMR_CPD_MTRSTATUS from tb_wt_meter_reading where cmr_id=a.BM_CMR_ID) CMR_CPD_MTRSTATUS,\r\n"
							+ "(select CMR_CPD_GAP from tb_wt_meter_reading where cmr_id=a.BM_CMR_ID) CMR_CPD_GAP,\r\n"
							+ "(select CMR_LST_RDG_DATE from tb_wt_meter_reading where cmr_id=a.BM_CMR_ID) CMR_LST_RDG_DATE,\r\n"
							+ "a.BM_DUEDATE,a.BM_BILL_STAT,c.CYCLE_DISPLAYAS,b.FA_TODATE,b.FA_FROMDATE\r\n"
							+ "from TB_WT_BILL_MAS a,TB_FINANCIALYEAR b,ABM_CYCLE_MASTER c where a.CS_ID=:CS_ID and a.orgid=:orgid and a.ISDELETED =\"N\" AND a.BM_YEAR=b.FA_YEARID and a.BM_CYCLE_ID=c.CYCLE_ID\r\n"
							+ "order by b.FA_FROMDATE desc,c.CYCLE_MON_ORDER desc limit 1");
			query.setParameter("CS_ID", csIdn);
			query.setParameter("orgid", orgid);
			result= (Object[]) query.getSingleResult();
		} catch (NoResultException e) {
			LOGGER.error("Exception in Serching  Bill And Meter Reading Details In Connection:" + csIdn, e);
		}
		return result;
	}

	@Override
	public void savePermanentCutOffDetails(TbPermanentlyCutOffEntity tbPermanentlyCutOffEntity) {
		try {
			entityManager.persist(tbPermanentlyCutOffEntity);
		} catch (final Exception e) {
			LOGGER.error("Exception in Saving Permanent Cut-Off Details", e);
			throw new FrameworkException("Exception in Saving Permanent Cut-Off Details", e);
		}

	}

	@Override
	public Integer updateCCNStatusOfCSMRInfo(Long csId, Long orgId, String ccnStatus) {
		Integer count = 0;
		try {

			final Query query = createQuery(
					"UPDATE TbWtCsmrInfoEntity t set t.csCcnStatus=?" + "WHERE t.csIdn = ? AND t.orgId =?");

			query.setParameter(1, ccnStatus);
			query.setParameter(2, csId);
			query.setParameter(3, orgId);
			count = query.executeUpdate();
		} catch (final Exception e) {
			LOGGER.error("Unable To Update Connection Master"+e);
			throw new FrameworkException("Exception in  Update Connection Master", e);
		}
		return count;
	}

	@Override
	public TbPermanentlyCutOffEntity getPermanentCutOffDetails(Long perCcnId) {
		final Query query = createQuery(
				"SELECT m FROM TbPermanentlyCutOffEntity m WHERE m.perCcnId =?1  order by m.perId DESC");
		query.setParameter(1, perCcnId);
		query.setMaxResults(1);
		List<TbPermanentlyCutOffEntity> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		} else {
			return null;
		}

	}

	@Override
	public Integer updatePermanentCutOffLive(Long perId, String perLiveSanctionNumber, String perLiveSanctionAuthority,
			Date perLiveSanctionDate, String perLiveNewStatus, Long lastUpdatedBy, Long lastUpdatedAt,
			Date lastUpdatedDateTime) {
		Integer count = 0;
		try {

			final Query query = createQuery("UPDATE TbPermanentlyCutOffEntity t set " + "t.perLiveSanctionNumber=?,"
					+ "t.perLiveSanctionAuthority=?," + "t.perLiveSanctionDate=?,"
					+ "t.perLiveNewStatus=?,t.lastUpdatedBy=?,t.lastUpdatedAt=?,t.lastUpdatedDateTime=?"
					+ "WHERE t.perId = ?");

			query.setParameter(1, perLiveSanctionNumber);
			query.setParameter(2, perLiveSanctionAuthority);
			query.setParameter(3, perLiveSanctionDate);
			query.setParameter(4, perLiveNewStatus);
			query.setParameter(5, lastUpdatedBy);
			query.setParameter(6, lastUpdatedAt);
			query.setParameter(7, lastUpdatedDateTime);
			query.setParameter(8, perId);
			count = query.executeUpdate();

		} catch (final Exception e) {
			LOGGER.error("Unable To Update Permanent Cut Off Entity" + e);
			throw new FrameworkException("Exception in  Update Permanent Cut Off Entity", e);
		}
		return count;

	}
	@Override
	public TbPermanentlyCutOffEntity getPermanentCutOffDetailsByPerId(Long perId) {
		final Query query = createQuery(
				"SELECT m FROM TbPermanentlyCutOffEntity m WHERE m.perId =?1  order by m.perId DESC");
		query.setParameter(1, perId);
		query.setMaxResults(1);
		List<TbPermanentlyCutOffEntity> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		} else {
			return null;
		}
	}
	@Override
	public boolean updatePermanentCutOffDetails(Long perId, String aprvFlag) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			final Query query = createQuery("Update TbPermanentlyCutOffEntity t set t.perAprvStatus=?"
					+ "WHERE t.perId=? ");
			query.setParameter(1, aprvFlag);
			query.setParameter(2, perId);
			updateValue = query.executeUpdate();
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			throw new FrameworkException(
					"Exception In Updating TbPermanentlyCutOffEntity For Permanent Cut-Off Approval-Rejection", e);
		}
		return upadateFlag;
	}
	@Override
	public List<Object> getPerCutOffAprvStatus(Long csId, String aprvFlag, String cutStatus) {
		List<Object> results = null;
		String sqlString = "select PER_APRV_STATUS from TB_WT_PER_CLOSE where PER_APRV_STATUS=:aprvFlag and PER_CCN_ID =:csId and PER_CUT_STATUS=:cutStatus";
		final Query query = createNativeQuery(sqlString);
		query.setParameter("aprvFlag", aprvFlag);
		query.setParameter("csId", csId);
		query.setParameter("cutStatus", cutStatus);
		try {
			results = query.getResultList();
		} catch (final Exception e) {
			throw new FrameworkException("Exception In Searching Permanent Cut-OFF Approval  Status ", e);
		}
		return results;
	}
	@Override
	public boolean updatePermanentCutOffLiveDetails(Long perId, String aprvFlag) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			final Query query = createQuery("Update TbPermanentlyCutOffEntity t set t.perLiveAprvStatus=?"
					+ "WHERE t.perId=? ");
			query.setParameter(1, aprvFlag);
			query.setParameter(2, perId);
			updateValue = query.executeUpdate();
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			throw new FrameworkException(
					"Exception In Updating TbPermanentlyCutOffEntity For Permanent Cut-Off Live Approval-Rejection", e);
		}
		return upadateFlag;

	}
	@Override
	public List<Object> getPerCutOffLiveAprvStatus(Long csId, String aprvFlag, String cutStatus) {
		List<Object> results = null;
		String sqlString = "select PER_LIVE_APRV_STATUS from TB_WT_PER_CLOSE where PER_LIVE_APRV_STATUS=:aprvFlag and PER_CCN_ID =:csId and PER_LIVE_STATUS=:cutStatus";
		final Query query = createNativeQuery(sqlString);
		query.setParameter("aprvFlag", aprvFlag);
		query.setParameter("csId", csId);
		query.setParameter("cutStatus", cutStatus);
		try {
			results = query.getResultList();
		} catch (final Exception e) {
			throw new FrameworkException("Exception In Searching Permanent Cut-OFF Live Approval  Status ", e);
		}
		return results;
	}
	
	@Override
	public List<TbWtBillMasEntity> getBillMasData(Long csIdn, Long orgid) {
		List<TbWtBillMasEntity> results = null;
		String qlString = "	select m \r\n" + 
				"\r\n" + 
				"FROM TbWtBillMasEntity  m\r\n" + 
				"\r\n" + 
				"WHERE isDeleted = 'N'\r\n" + 
				"\r\n" + 
				"AND bmPaidFlag <> 'Y'\r\n" + 
				"\r\n" + 
				"AND csIdn = :csIdns \r\n" + 
				"\r\n" + 
				"AND orgid = :orgid\r\n" + 
				
				"\r\n" + 
				"ORDER BY bmBilldt DESC, bmIdno DESC";
		final Query query  = createQuery(qlString);
		query.setParameter("csIdns", csIdn);
		query.setParameter("orgid", orgid);
		try {
			results = query.getResultList();
		} catch (final Exception e) {
			throw new FrameworkException("Exception In getBillMasData ", e);
		}
		return results;
	}
	
	@Override
	public TbWtBillMasEntity getBillMasParentData(Long csIdn, Long orgid,Long parentBillId) {
		TbWtBillMasEntity result = null;
		String qlString = "	select m \r\n" + 
				"\r\n" + 
				"FROM TbWtBillMasEntity  m\r\n" + 
				"\r\n" + 
				"WHERE isDeleted = 'N'\r\n" + 
				
				"\r\n" + 
				"AND csIdn = :csIdns \r\n" + 
				"AND parentBillId = :parentBillId \r\n" + 
				"AND orgid = :orgid"; 
				
			
		final Query query = createQuery(qlString);
		
		query.setParameter("csIdns", csIdn);
		query.setParameter("parentBillId", parentBillId);
		query.setParameter("orgid", orgid);
		try {
			List<TbWtBillMasEntity> results =   query.getResultList();
			if (results != null && !results.isEmpty()) {
				return results.get(0);
			} else {
				return null;
			}
		} catch (final Exception e) {
			throw new FrameworkException("Exception In getBillMasParentData ", e);
		}
		
	}

}
