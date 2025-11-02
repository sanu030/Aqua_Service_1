package com.abm.mainet.water.dao;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.NoResultException;
import javax.persistence.Query;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dao.AbstractDAO;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.constant.QueryConstants;
import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.domain.TbWaterCutOffEntity;
import com.abm.mainet.water.domain.TbWaterCutOffEntityApprove;
import com.abm.mainet.water.domain.TbWaterCutRestoration;
import com.abm.mainet.water.domain.TbWaterRestorationApproveEntity;
import com.abm.mainet.water.domain.TbWaterRestorationEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;

/**
 * @author Arun.Chavda
 *
 */
@Primary @Repository
public class MeterCutOffRestorationRepositoryImpl extends AbstractDAO<TbWaterCutOffEntity>
		implements MeterCutOffRestorationRepository {

	private static final Logger LOGGER = Logger.getLogger(MeterCutOffRestorationRepositoryImpl.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.abm.mainet.water.dao.MeterCutOffRestorationRepository#getMeterDetails(
	 * java.lang.Long, java.lang.Long)
	 */
	@Override
	public TbMeterMasEntity getMeterDetails(final Long meterId, final Long orgId) {

		final Query query = createQuery("SELECT m FROM TbMeterMasEntity m WHERE m.mmMtnid =?1 AND m.orgid=?2");
		query.setParameter(1, meterId);
		query.setParameter(2, orgId);
		TbMeterMasEntity entity = null;
		try {
			entity = (TbMeterMasEntity) query.getSingleResult();
		} catch (final NoResultException e) {
			LOGGER.error("Error Occured during get Meter details", e);
			/*throw new FrameworkException("Error Occured during get Meter details", e);*/
		}
		return entity;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.abm.mainet.water.dao.MeterCutOffRestorationRepository#
	 * saveCutOffRestorationDetails(com.abm.mainet.water.domain.
	 * TbWaterCutRestoration)
	 */
	@Override
	public void saveCutOffRestorationDetails(final TbWaterCutOffEntity tbWaterCutRestoration) {
		try {
			entityManager.persist(tbWaterCutRestoration);
		} catch (final Exception e) {
			LOGGER.error("Exception Occured During save Cut-Off Restoration Details", e);
			throw new FrameworkException("Exception Occured During save Cut-Off Restoration Details", e);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.abm.mainet.water.dao.MeterCutOffRestorationRepository#
	 * getPreviousCutOffDetails(java.lang.String, java.lang.Long)
	 */
	@Override
	public List<MeterCutOffRestorationDTO> getPreviousMeterCutOffDetails(final Long meterId, final Long consumerId,
			final Long orgId, final String cutOffResFlag) {

		final Query query = createQuery("select c.mmCutResDate,c.mmCutResRead,c.mmCutResRemark,"
				+ " d.mmMtrno,d.mmOwnership from "
				+ " TbWaterCutRestoration c ,TbMeterMasEntity d WHERE c.mmMtnid=d.mmMtnid and c.mmMtnid=?1 and c.csIdn=?2 and c.orgId=?3 and c.mmCutResFlag=?4 ");

		query.setParameter(1, meterId);
		query.setParameter(2, consumerId);
		query.setParameter(3, orgId);
		query.setParameter(4, cutOffResFlag);
		@SuppressWarnings("unchecked")
		final List<Object> result = query.getResultList();
		final int listSize = result.size();
		final List<MeterCutOffRestorationDTO> waterReconnectionResponseDTOs = new ArrayList<>(0);
		MeterCutOffRestorationDTO responseDTO = null;
		final SimpleDateFormat simpleDateFormat = new SimpleDateFormat(MainetConstants.DATE_FRMAT);

		for (int iCounter = 0; iCounter < listSize; iCounter++) {

			final Object[] obj = (Object[]) result.get(iCounter);

			responseDTO = new MeterCutOffRestorationDTO();

			if (obj[0] instanceof java.util.Date) {
				final java.util.Date time = (java.util.Date) obj[0];
				responseDTO.setCutOffDate(simpleDateFormat.format(time));
			}

			if (obj[1] != null) {
				responseDTO.setCutResRead(Long.parseLong(obj[1].toString()));
			}

			if (obj[2] != null) {
				responseDTO.setCutResRemark(obj[2].toString());
			}

			if (obj[3] != null) {
				responseDTO.setMeterNo(obj[3].toString());
			}

			if (obj[4] != null) {
				String ownerShip = MainetConstants.BLANK;
				final Organisation organisation = UserSession.getCurrent().getOrganisation();
				final LookUp lookUp = CommonMasterUtility
						.getNonHierarchicalLookUpObject(Long.parseLong(obj[4].toString()), organisation);
				ownerShip = lookUp.getLookUpDesc();
				responseDTO.setOwnership(ownerShip);
			}
			responseDTO.setApprovedBy(UserSession.getCurrent().getEmployee().getEmpname());
			waterReconnectionResponseDTOs.add(responseDTO);

		}

		return waterReconnectionResponseDTOs;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.abm.mainet.water.dao.MeterCutOffRestorationRepository#
	 * getNonMeterPreviousDetails(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<MeterCutOffRestorationDTO> getNonMeterPreviousDetails(final Long consumerId, final Long orgId,
			final String cutOffResFlag) {

		final StringBuilder builder = new StringBuilder();

		builder.append(" select c.mmCutResDate,c.mmCutResRemark" + " from TbWaterCutRestoration c "
				+ " WHERE c.csIdn=?1 and c.orgId=?2 and c.mmCutResFlag=?3 ");

		final Query query = createQuery(builder.toString());

		query.setParameter(1, consumerId);
		query.setParameter(2, orgId);
		query.setParameter(3, cutOffResFlag);
		@SuppressWarnings("unchecked")
		final List<Object> result = query.getResultList();

		final int listSize = result.size();
		final List<MeterCutOffRestorationDTO> waterReconnectionResponseDTOs = new ArrayList<>(0);
		MeterCutOffRestorationDTO responseDTO = null;
		final SimpleDateFormat simpleDateFormat = new SimpleDateFormat(MainetConstants.DATE_FRMAT);

		for (int iCounter = 0; iCounter < listSize; iCounter++) {

			final Object[] obj = (Object[]) result.get(iCounter);

			responseDTO = new MeterCutOffRestorationDTO();

			if (obj[0] instanceof java.util.Date) {
				final java.util.Date time = (java.util.Date) obj[0];

				responseDTO.setCutOffDate(simpleDateFormat.format(time));
			}

			if (obj[1] != null) {

				responseDTO.setCutResRemark(obj[1].toString());
			}

			responseDTO.setApprovedBy(UserSession.getCurrent().getEmployee().getEmpname());

			waterReconnectionResponseDTOs.add(responseDTO);

		}

		return waterReconnectionResponseDTOs;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.abm.mainet.water.dao.MeterCutOffRestorationRepository#
	 * getCutOffReadingAndDate(java.lang.Long, java.lang.Long, long)
	 */
	@Override
	public Object[] getCutOffReadingAndDate(final Long csIdn, final Long mmMtnid, final long orgid, final String flag) {
		final Query query = createQuery("select c.mmCutResDate,c.mmCutResRead from "
				+ " TbWaterCutRestoration c  WHERE  c.mmMtnid=?1 and c.csIdn=?2 and c.orgId=?3 and c.mmCutResFlag=?4 order by c.mcrId desc");

		query.setParameter(1, mmMtnid);
		query.setParameter(2, csIdn);
		query.setParameter(3, orgid);
		query.setParameter(4, flag);
		@SuppressWarnings("unchecked")
		final List<Object[]> result = query.getResultList();
		if ((result != null) && !result.isEmpty()) {
			return result.get(0);
		}
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.abm.mainet.water.dao.MeterCutOffRestorationRepository#
	 * getCutOffReadingDataValues(long, long)
	 */
	@Override
	public List<TbWaterCutRestoration> getCutOffReadingDataValues(final List<Long> csIdn, final long orgId) {
		final Query query = createQuery("select c from "
				+ " TbWaterCutRestoration c  WHERE  c.csIdn in (?1) and c.orgId=?2 order by c.mcrId desc");
		query.setParameter(1, csIdn);
		query.setParameter(2, orgId);
		final List<TbWaterCutRestoration> result = query.getResultList();
		return result;
	}

	@Override
	public boolean updateAppStatusFlag(Long cutId, Long orgId, String aprvFlag) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			final Query query = createQuery("UPDATE TbWaterCutOffEntity t set t.aprvFlag=?" + "WHERE t.cutId = ? ");

			query.setParameter(1, aprvFlag);
			query.setParameter(2, cutId);
			updateValue = query.executeUpdate();
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			// changes in throw exception and return boolean
			throw new FrameworkException("Exception In Updating Cut-OFF Status", e);
		}
		return upadateFlag;
	}

	@Override
	public void saveRestorationDetails(final TbWaterRestorationEntity tbWaterRestoration) {
		try {
			entityManager.persist(tbWaterRestoration);
		} catch (final Exception e) {
			LOGGER.error("", e);
			throw new FrameworkException("Exception Occured During save Restoration Details ", e);
		}
	}

	@Override
	public TbWaterCutOffEntity getcutOffDetails(Long cutCcnId) {
		final Query query = entityManager
				.createQuery("SELECT m FROM TbWaterCutOffEntity m WHERE m.cutCcnId =?1 and m.IsDeleted='N'  order by m.cutId DESC");
		query.setParameter(1, cutCcnId);
		query.setMaxResults(1);
		@SuppressWarnings("unchecked")
		List<TbWaterCutOffEntity> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		} else {
			return null;
		}

		/*
		 * TbWaterCutOffEntity entity = null; try { entity = (TbWaterCutOffEntity)
		 * query.getSingleResult(); } catch (final NoResultException e) {
		 * LOGGER.error("Error Occured during get Meter details", e); return null; }
		 * return entity; }
		 */
	}

	@Override
	public boolean updateCutOffStatus(Long cutId, String updatedCutStatus) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			final Query query = createQuery("UPDATE TbWaterCutOffEntity t set t.cutStatus=?" + "WHERE t.cutId = ? ");
			query.setParameter(1, updatedCutStatus);
			query.setParameter(2, cutId);
			updateValue = query.executeUpdate();
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			throw new FrameworkException("Exception In Updating Cut-Restore Status In CsmrInfo", e);
		}
		return upadateFlag;
	}

	@Override
	public TbWaterCutOffEntity getCutOffDetailByCutOffId(Long cutOffId, Long orgId) {
		final Query query = entityManager.createQuery("SELECT m FROM TbWaterCutOffEntity m WHERE m.cutId =?1 and m.IsDeleted='N' ");
		query.setParameter(1, cutOffId);
		@SuppressWarnings("unchecked")
		List<TbWaterCutOffEntity> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		} else {
			return null;
		}
	}

	@Override
	public TbWaterRestorationEntity getRestoreDetails(Long restCutId) {
		final Query query = entityManager
				.createQuery("SELECT m FROM TbWaterRestorationEntity m WHERE m.restCutId =?1  order by m.restId DESC");
		query.setParameter(1, restCutId);
		query.setMaxResults(1);
		@SuppressWarnings("unchecked")
		List<TbWaterRestorationEntity> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		} else {
			return null;
		}
	}

	@Override
	public TbWaterRestorationEntity getRestoreDetailByRestId(Long restId) {
		final Query query = entityManager.createQuery("SELECT m FROM TbWaterRestorationEntity m WHERE m.restId =?1");
		query.setParameter(1, restId);
		@SuppressWarnings("unchecked")
		List<TbWaterRestorationEntity> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		} else {
			return null;
		}
	}

	@Override
	public void updateRestoreAprvFlag(Long restId, String appovalStatus) {
		try {
			final Query query = entityManager.createQuery(QueryConstants.UPDATE_RESTORE_APRV_FLAG);
			query.setParameter("aprvFlag", appovalStatus);
			query.setParameter("restId", restId);
			query.executeUpdate();
		} catch (final Exception e) {
			LOGGER.error("Exception Occured During Update Restore Aprv Flag",e);
			throw new FrameworkException("Exception Occured During Update Restore Aprv Flag ", e);
		}
	}

	@Override
	public Integer getMeterConnectionStatus(Long csidn) {

		final StringBuilder queryString = new StringBuilder(
				" select CMR_CPD_MTRSTATUS from tb_wt_meter_reading where\r\n"
						+ " CMR_CCN_ID=:csidn order by cmr_lst_rdg_date limit 1");
		final Query query = entityManager.createNativeQuery(queryString.toString());
		query.setParameter("csidn", csidn);
		String resultList = query.getSingleResult().toString();
		return Integer.parseInt(resultList);
	}

	@Override
	public boolean updateCutoffRestoreStatusInCsmrInfo(Long csId, Long orgid, String aprvFlag) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			final Query query = createQuery(
					"Update TbWtCsmrInfoEntity t set t.cutStatus=? " + "WHERE t.csIdn=? AND t.orgId=?");
			query.setParameter(1, aprvFlag);
			query.setParameter(2, csId);
			query.setParameter(3, orgid);
			updateValue = query.executeUpdate();
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			// changes in throw exception and return boolean
			throw new FrameworkException("Exception In Updating Cut-Restore Status In CsmrInfo", e);
		}
		return upadateFlag;
	}

	@Override
	public boolean getMeterDetailStatus(Long meterOwnership, String meterMake, Long meterSize, String meterNumber) {
		boolean status = false;
		final Query query = createQuery(
				"SELECT m FROM TbMeterMasEntity m WHERE m.mmOwnership =?1 AND m.mmMtrmake=?2 and m.mmMeterSizeId=?3 and m.mmMtrno=?4");
		query.setParameter(1, meterOwnership);
		query.setParameter(2, meterMake);
		query.setParameter(3, meterSize);
		query.setParameter(4, meterNumber);
		List<TbMeterMasEntity> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return status;
		} else {
			status = true;
			return status;
		}
	}

	@Override
	public TbWtCsmrInfoEntity getConnectionDetailsByConnNumber(String csCcn, Long orgId,Long locId) {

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

	/*
	 * Query Changed Because Aprv_flag column can null or have some
	 * value--:-Defect-11935
	 */
	/* Manish Chaurasiya 16-05-2019 */
	/* Start */
	@Override
	public List<Object[]> fetchConnectionCutOffDetails(Long csIdn) {
		List<Object[]> result = null;
		final Query query = createNativeQuery(
				"select CUT_ID , CUT_REASON_AQ8_ID , CUT_CUTOFF_DATE ,CUT_SANCTION_N from TB_WT_CCN_CUTOFF where ISDELETED='N' and CUT_CCN_ID=:csIdn and (APRV_FLAG='A' or APRV_FLAG is null) ORDER BY CUT_ID DESC");
		query.setParameter("csIdn", csIdn.toString());
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			LOGGER.error("Exception in Serching  Connection Cut-Off Details In csIdn:" + csIdn, e);
			throw new FrameworkException("Exception in Serching  Connection Cut-Off Details In csIdn", e);
		}
		return result;
	}
	/* End */

	@Override
	public List<Object[]> fetchBeforeAndAfterRestoreDate(Long csIdn, String cutOffDate) {
		List<Object[]> result = null;
		final Query query = createNativeQuery("select * from ( select CUT_CUTOFF_DATE,sts,'After' dt from (\r\n" + 
				"select CUT_CUTOFF_DATE,'C' sts from tb_wt_ccn_cutoff where CUT_CCN_ID=:csIdn and (APRV_FLAG='A'  or aprv_flag is null)\r\n" + 
				"union select REST_RESTORE_DATE,'R' from tb_wt_ccn_restoration where REST_CUT_ID in\r\n" + 
				"( select CUT_ID  from tb_wt_ccn_cutoff where CUT_CCN_ID=:csIdn and (APRV_FLAG='A' or aprv_flag is null))\r\n" + 
				") z where date_format(z.CUT_CUTOFF_DATE,'%Y-%m-%d')>=:cutOffDate and sts='R' limit 1 ) x   \r\n" + 
				"union  \r\n" + 
				"select * from ( select CUT_CUTOFF_DATE,sts,'Before' dt from (\r\n" + 
				"select CUT_CUTOFF_DATE,'C' sts from tb_wt_ccn_cutoff where CUT_CCN_ID=:csIdn and (APRV_FLAG='A' or  aprv_flag is null)\r\n" + 
				"union select REST_RESTORE_DATE,'R' from tb_wt_ccn_restoration where REST_CUT_ID in \r\n" + 
				"( select CUT_ID  from tb_wt_ccn_cutoff where CUT_CCN_ID=:csIdn and (APRV_FLAG='A' or  aprv_flag is null))) z \r\n" + 
				"where date_format(z.CUT_CUTOFF_DATE,'%Y-%m-%d')<:cutOffDate and sts='R'\r\n" + 
				"order by z.CUT_CUTOFF_DATE desc  limit 1 ) x ");

		query.setParameter("csIdn", csIdn.toString());
		query.setParameter("cutOffDate", cutOffDate);
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			LOGGER.error("Exception in Serching Restore Date In CutOff And Restoration :" + csIdn, e);
			throw new FrameworkException("Exception in Serching Restore Date In CutOff And Restoration", e);
		}

		return result;

	}

	@Override
	public TbWtCsmrInfoEntity getConnectionDetailsByCsId(Long csId, Long orgId) {
		final Query query = createQuery("SELECT m FROM TbWtCsmrInfoEntity m WHERE m.csIdn =?1 AND m.orgId=?2");
		query.setParameter(1, csId);
		query.setParameter(2, orgId);
		TbWtCsmrInfoEntity entity = null;
		try {
			entity = (TbWtCsmrInfoEntity) query.getSingleResult();
		} catch (final NoResultException e) {
			LOGGER.error("Error Occured during get Connection Details", e);
			/*throw new FrameworkException("Error Occured during get Connection Details", e);*/
		}
		return entity;
	}

	@Override
	public TbWaterCutOffEntityApprove getCutOffEditDetails(Long cutId,String cutType) {
		final Query query = createQuery(
				"SELECT m FROM TbWaterCutOffEntityApprove m WHERE m.cutId =?1 and m.cutType=?2  order by m.cutAprvId DESC");
		query.setParameter(1, cutId);
		query.setParameter(2, cutType);
		query.setMaxResults(1);
		@SuppressWarnings("unchecked")
		List<TbWaterCutOffEntityApprove> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		} else {
			return null;
		}
	}

	@Override
	public void saveCutOffEditDetails(TbWaterCutOffEntityApprove tbWaterCutOffEntityApprove) {
		try {
			entityManager.persist(tbWaterCutOffEntityApprove);
		} catch (final Exception e) {
			LOGGER.error("Error Occured During Save Of Cut-Off Edit Details", e);
			throw new FrameworkException("Error Occured During Save Of Cut-Off Edit Details", e);
		}
	}

	@Override
	public TbWaterCutOffEntityApprove fetchCutOffEditDetailsByCutAprvId(Long aprvId) {
		final Query query = createQuery("SELECT m FROM TbWaterCutOffEntityApprove m WHERE m.cutAprvId =?1");
		query.setParameter(1, aprvId);
		@SuppressWarnings("unchecked")
		List<TbWaterCutOffEntityApprove> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		} else {
			return null;
		}
	}

	@Override
	public Integer updateCutOffEditDetails(Long aprvId, String appovalStatus, Integer aprBy, Date aprDate) {

		int updateVal = 0;
		try {
			final Query query = createQuery(
					"UPDATE TbWaterCutOffEntityApprove t set t.aprvFlag=? , t.aprvDt=? ,t.aprvBy=? "
							+ "WHERE t.cutAprvId = ? ");
			query.setParameter(1, appovalStatus);
			query.setParameter(2, aprDate);
			query.setParameter(3, aprBy);
			query.setParameter(4, aprvId);
			updateVal = query.executeUpdate();
		} catch (final Exception e) {
			LOGGER.error("Error In Updating Cut-Off Edit Details", e);
			throw new FrameworkException("Error In Updating Cut-Off Edit Details", e);
		}
		return updateVal;

	}

	@Override
	public Integer updateCutOffDetails(MeterCutOffRestorationDTO meterCutOffRestorationDTO) {
		int updateVal = 0;
		try {
			final Query query = createQuery(
					"UPDATE TbWaterCutOffEntity t set t.cutReasonAqId=? , t.cutCutOffRdg=? ,t.cutCutoffDate=? ,cutSanctionN=?,lastUpdatedBy=?,lastUpdatedAt=?,lastUpdateDateTime=?,cutUpdatedAtIp=?"
							+ "WHERE t.cutId = ? ");
			query.setParameter(1, meterCutOffRestorationDTO.getCutReasonAqId());
			query.setParameter(2, meterCutOffRestorationDTO.getMeterCutOffReading());
			query.setParameter(3, meterCutOffRestorationDTO.getMeterCutOffDate());
			query.setParameter(4, meterCutOffRestorationDTO.getSanctionNumber());
			/* field added to update in tb_Wt_ccn_cutoff--start */
			query.setParameter(5, meterCutOffRestorationDTO.getUpdateBy());
			query.setParameter(6, meterCutOffRestorationDTO.getUpdatedAt());
			query.setParameter(7, meterCutOffRestorationDTO.getUpdatedDate());
			query.setParameter(8, meterCutOffRestorationDTO.getCutUpdatedIp());
			/* field added to update in tb_Wt_ccn_cutoff--start */
			query.setParameter(9, meterCutOffRestorationDTO.getMeterCutId());
			updateVal = query.executeUpdate();
		} catch (final Exception e) {
			throw new FrameworkException("Error In Updating Cut-Off  Details", e);
		}
		return updateVal;

	}

	/*
	 * Query Changed Because Aprv_flag column can null or have some
	 * value--:-Defect-11936
	 */
	/* Manish Chaurasiya 16-05-2019 */
	/* Start */
	@Override
	public List<Object[]> fetchConnectionRestorationDetails(Long csIdn) {
		List<Object[]> result = null;
		final Query query = createNativeQuery(
				"select REST_ID,REST_CUT_ID,REST_REASON_AQ8_ID,REST_RESTORE_DATE,REST_SANCTION_N,A.APRV_FLAG,A.REST_METER_ID,A.REST_RESTORE_RDG FROM \r\n"
						+ "tb_wt_ccn_restoration A,tb_wt_ccn_cutoff B \r\n"
						+ "WHERE A.REST_CUT_ID=B.CUT_ID  AND B.CUT_CCN_ID=:csIdn \r\n"
						+ "AND (A.APRV_FLAG ='A' or A.APRV_FLAG is null) AND A.ISDELETED ='N' ORDER BY REST_ID DESC");
		query.setParameter("csIdn", csIdn.toString());
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			LOGGER.error("Exception in Serching Restoration Details:" + csIdn, e);
			throw new FrameworkException("Exception in Serching Restoration Details", e);
		}
		return result;

	}
	/* End */

	@Override
	public List<Object[]> fetchBeforeAndAfterCutOffDate(Long csIdn, String restore) {
		List<Object[]> result = null;
		final Query query = createNativeQuery("select * from (select B.CUT_CUTOFF_DATE ,'After' sts\r\n"
				+ "FROM  tb_wt_ccn_restoration A,tb_wt_ccn_cutoff B \r\n" + "WHERE B.CUT_CCN_ID=:csIdn\r\n"
				+ "AND A.REST_CUT_ID=B.CUT_ID \r\n" + "AND (A.APRV_FLAG ='A' OR A.APRV_FLAG IS NULL)\r\n"
				+ "AND A.ISDELETED ='N'\r\n" + "AND B.CUT_CUTOFF_DATE>:restore\r\n"
				+ "ORDER BY B.CUT_CUTOFF_DATE asc  LIMIT 1) a\r\n" + "UNION\r\n" + "select* from (\r\n"
				+ "select B.CUT_CUTOFF_DATE ,'Before'\r\n" + "FROM  tb_wt_ccn_restoration A,tb_wt_ccn_cutoff B \r\n"
				+ "WHERE B.CUT_CCN_ID=:csIdn\r\n" + "AND A.REST_CUT_ID=B.CUT_ID   \r\n"
				+ "AND (A.APRV_FLAG ='A' OR A.APRV_FLAG IS NULL) \r\n" + "AND A.ISDELETED ='N'\r\n"
				+ "AND B.CUT_CUTOFF_DATE<=:restore\r\n" + "ORDER BY B.CUT_CUTOFF_DATE DESC  LIMIT 1) b");
		query.setParameter("csIdn", csIdn.toString());
		query.setParameter("restore", restore);
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			LOGGER.error("Exception in Serching Restore Date In CutOff And Restoration :" + csIdn, e);
			throw new FrameworkException("Exception in Serching Restore Date In CutOff And Restoration", e);
		}

		return result;
	}

	@Override
	public void saveRestoreEditDetails(TbWaterRestorationApproveEntity restorationApproveEntity) {
		try {
			entityManager.persist(restorationApproveEntity);
		} catch (final Exception e) {
			LOGGER.error("Error Occured During Save Of Restore Edit Details", e);
			throw new FrameworkException("Error Occured During Save Of Restore Edit Details", e);
		}
	}

	@Override
	public TbWaterRestorationApproveEntity fetchRestoreEditDetailsByrestAprvId(Long restAprvId) {
		final Query query = createQuery("SELECT m FROM TbWaterRestorationApproveEntity m WHERE m.restAprvId =?1");
		query.setParameter(1, restAprvId);
		@SuppressWarnings("unchecked")
		List<TbWaterRestorationApproveEntity> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		} else {
			return null;
		}
	}

	@Override
	public Integer updateRestoreEditDetails(Long restAprvId, String appovalStatus, Integer aprBy, Date aprDate) {
		int updateVal = 0;
		try {
			final Query query = createQuery(
					"UPDATE TbWaterRestorationApproveEntity t set t.aprvFlag=? , t.aprvDt=? ,t.aprvBy=? "
							+ "WHERE t.restAprvId = ? ");
			query.setParameter(1, appovalStatus);
			query.setParameter(2, aprDate);
			query.setParameter(3, aprBy);
			query.setParameter(4, restAprvId);
			updateVal = query.executeUpdate();
		} catch (final Exception e) {
			LOGGER.error("Error In Updating Restore Edit Details", e);
			throw new FrameworkException("Error Occured During Save Of Restore Edit Details", e);
		}
		return updateVal;

	}

	@Override
	public Integer updateRestoreDetails(MeterCutOffRestorationDTO meterCutOffRestorationDTO) {
		int updateVal = 0;
		try {
			final Query query = createQuery(
					"UPDATE TbWaterRestorationEntity t set t.restReasonAq8Id=? , t.restRestoreRdg=? ,t.restRestoreDate=? ,restSanctionN=? "
							+ "WHERE t.restId = ? ");
			query.setParameter(1, meterCutOffRestorationDTO.getMeterRestoreReason());
			query.setParameter(2, meterCutOffRestorationDTO.getCutResRead());
			query.setParameter(3, meterCutOffRestorationDTO.getMeterRestoreDate());
			query.setParameter(4, meterCutOffRestorationDTO.getSanctionNumber());
			query.setParameter(5, meterCutOffRestorationDTO.getRestId());
			updateVal = query.executeUpdate();
		} catch (final Exception e) {
			LOGGER.error("Error In Updating Restoration Details", e);
			throw new FrameworkException("Error In Updating Restoration Details", e);
		}
		return updateVal;
	}
	
	@Override
	@Transactional
	public void updateMeterMasAfterRestEdit(MeterCutOffRestorationDTO meterCutOffRestorationDTO) {
	    try {  
	        TbMeterMasEntity meterEntity = entityManager.find(TbMeterMasEntity.class, meterCutOffRestorationDTO.getMeterId());
	        if (meterEntity != null) {
	            meterEntity.setMmInstallDate(meterCutOffRestorationDTO.getMeterRestoreDate());
	        }
	    } catch (final Exception e) {
	        LOGGER.error("Error In Updating Meter Master Details after Restoration Edit", e);
	        throw new FrameworkException("Error In Updating Meter Master Details after Restoration Edit", e);
	    }
	}

	@Override
	public TbWaterRestorationApproveEntity getRestoreEditDetails(Long restId, String restoreEditFlag) {
		final Query query = createQuery(
				"SELECT m FROM TbWaterRestorationApproveEntity m WHERE m.restAprvId =?1 and m.mmEditFlag=?2 order by m.restAprvId DESC");
		query.setParameter(1, restId);
		query.setParameter(2, restoreEditFlag);
		query.setMaxResults(1);
		@SuppressWarnings("unchecked")
		List<TbWaterRestorationApproveEntity> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		} else {
			return null;
		}
	}

	/* <!-- fetching cut date --> */
	@Override
	public Object getCutOffDateByCsId(Long csId) {
		Object results = null;
		final Query query = createNativeQuery(
				"SELECT CUT_CUTOFF_DATE FROM TB_WT_CCN_CUTOFF WHERE CUT_CCN_ID =:csid AND (APRV_FLAG = \"A\" OR APRV_FLAG IS NULL) AND ISDELETED='N' ORDER BY CUT_ID DESC LIMIT 1\r\n"
						+ "");
		query.setParameter("csid", csId);
		try {
			results = query.getSingleResult();
		} catch (final Exception e) {
			LOGGER.error("Exception in Serching  Cut_Off Date In Connection:");
			/*throw new FrameworkException("Exception in Serching  Cut_Off Date In Connection", e);*/
		}
		return results;

	}

	/* <!-- fetching approval status in tb_wt_ccn_cutoff_aprv --> */
	@Override
	public List<Object> getCutOffAprvStatusInCutOffAprv(Long csId, String aprvFlag,String cutType) {
		List<Object> results = null;
		String sqlString = "select APRV_FLAG from tb_wt_ccn_cutoff_aprv where APRV_FLAG=:aprvFlag and CUT_CCN_ID =:csId and CUT_TYPE=:cutType";
		final Query query = createNativeQuery(sqlString);
		query.setParameter("aprvFlag", aprvFlag);
		query.setParameter("csId", csId);
		query.setParameter("cutType", cutType);
		try {
			results = query.getResultList();
		} catch (final Exception e) {
			throw new FrameworkException("Exception In Searching  Cut-OFF Approval  Status ", e);
		}
		return results;
	}

	/* <!-- fetching pending status --> */
	@Override
	public Object getRestorationEditPendingStatusByCsId(Long csId, String aprvFlag,String restoreType) {
		Object rs = null;
		List<Object[]> result = null;
		String sqlString = "SELECT B.APRV_FLAG FROM TB_WT_CCN_CUTOFF A,TB_WT_CCN_RESTORATION_APRV B WHERE  A.CUT_ID = B.REST_CUT_ID AND A.CUT_CCN_ID =:csId  AND B.APRV_FLAG = :aprvFlag AND (B.MM_EDITFLG=:restoreType OR B.MM_EDITFLG IS NULL) LIMIT 1";
		final Query query = createNativeQuery(sqlString);
		query.setParameter("csId", csId);
		query.setParameter("aprvFlag", aprvFlag);
		query.setParameter("restoreType", restoreType);
		try {
			result = query.getResultList();
			if ((result != null) && !result.isEmpty()) {
				rs = result.get(0);
			}
		} catch (final Exception e) {
			LOGGER.error("Exception In Searching  Restoration-Edit Approval Status", e);
			throw new FrameworkException("Exception In Searching  Restoration-Edit Approval Status", e);
		}
		return rs;
	}

	@Override
	public List<Object[]> getAllCommentsFromWorkFlowByRefNo(String refNo) {
		List<Object[]> result = null;
		final Query query = createNativeQuery(
				"Select DECISION,COMMENTS,DATE_OF_ACTION,EMPID from tb_workflow_action where REFERENCE_ID =:refNo and COMMENTS is not null order by TASK_ID asc\r\n"
						+ "");
		query.setParameter("refNo", refNo);
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			LOGGER.error("Exception in fetch Workflow Comment Details In Refference Number:" + refNo, e);
			throw new FrameworkException("Exception in fetch Workflow Comment Details In Refference Number:", e);
		}
		return result;

	}

	@Override
	public boolean updateCutOffEntity(MeterCutOffRestorationDTO dto) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			final Query query = createQuery(
					"UPDATE TbWaterCutOffEntity t set t.cutCutOffRdg=?,t.cutCutoffDate=?,t.cutSanctionN=?,t.cutReasonAqId=?"
							+ "WHERE t.cutId = ? ");

			query.setParameter(1, dto.getMeterCutOffReading());
			query.setParameter(2, dto.getMeterCutOffDate());
			query.setParameter(3, dto.getSanctionNumber());
			query.setParameter(4, dto.getMeterCutOffReason());
			query.setParameter(5, dto.getMeterCutId());
			updateValue = query.executeUpdate();
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			// changes in throw exception and return boolean
			throw new FrameworkException("Exception In Updating Cut-OFF Table", e);
		}
		return upadateFlag;
	}

	@Override
	public boolean updateRestoreAprvEntity(MeterCutOffRestorationDTO dto) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			final Query query = createQuery(
					"UPDATE TbWaterRestorationApproveEntity t set t.restReasonAq8Id=?,t.restRestoreRdg=?,t.restRestoreDate=?,t.restSanctionN=?,t.meterId=?,t.mmMtrNo=?,t.mmMeterSizeId=?,t.mmMtrMake=?,t.mmOwnership=?,t.mmMtrCost=?,t.mmMaxReading=?"
							+ "WHERE t.restAprvId = ? ");
			query.setParameter(1, dto.getMeterRestoreReason());
			query.setParameter(2, dto.getCutResRead());
			query.setParameter(3, dto.getMeterRestoreDate());
			query.setParameter(4, dto.getSanctionNumber());
			query.setParameter(5, dto.getMmMtnid());
			query.setParameter(6, dto.getMmMtrNo());
			query.setParameter(7, dto.getMmMeterSizeId());
			query.setParameter(8, dto.getMmMtrMake());
			query.setParameter(9, dto.getMmOwnership());
			query.setParameter(10, dto.getMmMtrCost());
			query.setParameter(11, dto.getMmMaxReading());
			query.setParameter(12, dto.getRestAprvId());
			updateValue = query.executeUpdate();
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			throw new FrameworkException("Exception In Updating TB_WT_CCN_RESTORATION_APRV Table", e);
		}
		return upadateFlag;
	}

	@Override
	public Object getRestorationAprvDetails(String editFlag, Long csIdn) {

		Object rs = null;
		List<Object[]> result = null;
		final Query query = createNativeQuery(
				"select b.APRV_FLAG from tb_wt_ccn_cutoff a,tb_wt_ccn_restoration_aprv b where a.cut_id=b.REST_CUT_ID and b.MM_EDITFLG=:editFlag and b.APRV_FLAG =\"P\" and a.CUT_CCN_ID=:csIdn order by b.rest_aprv_id desc limit 1");
		query.setParameter("editFlag", editFlag);
		query.setParameter("csIdn", csIdn);
		try {
			result = query.getResultList();
			if ((result != null) && !result.isEmpty()) {
				rs = result.get(0);
			}
		} catch (final Exception e) {
			LOGGER.error("Exception In Searching  Restoration-Edit Approval Status", e);
			throw new FrameworkException("Exception In Searching  Restoration-Edit Approval Status", e);
		}
		return rs;
	}

	@Override
	public boolean updateRestoreAprvDetails(Long restAprvId, String appovalStatus, Integer aprBy, Date aprDate,
			Long restMeterId, Long mmMeterId) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			final Query query = createQuery(
					"UPDATE TbWaterRestorationApproveEntity t set t.aprvFlag=? , t.aprvDt=? ,t.aprvBy=?,t.restMeterId=?,t.meterId=? "
							+ "WHERE t.restAprvId = ? ");
			query.setParameter(1, appovalStatus);
			query.setParameter(2, aprDate);
			query.setParameter(3, aprBy);
			query.setParameter(4, restMeterId);
			query.setParameter(5, mmMeterId);
			query.setParameter(6, restAprvId);
			updateValue = query.executeUpdate();
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			LOGGER.error("Error In Updating Restore Edit Details", e);
			throw new FrameworkException("Error In Updating Restore Aprv Table Details", e);
		}
		return upadateFlag;
	}

	@Override
	public List<Object[]> fetchAllMeterList(Long meterOwnership, String meterMake, Long meterSize, String meterNumber, Long meterYearId) {
		List<Object[]> result = null;

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("SELECT ")
				.append("B.METER_ID, B.MM_METER_SIZE_ID, B.MM_OWNERSHIP, B.MM_MTRMAKE, ")
				.append("B.MM_MAX_READING, B.MM_INITIAL_READING, A.CS_CCNSTATUS, ")
				.append("A.CS_CCN, A.CS_ID, B.MM_MANUFACTURING_YEAR_ID ")
				.append("FROM tb_wt_csmr_info A ")
				.append("RIGHT JOIN tb_wt_meter_mas B ON B.METER_ID = A.CS_METER_ID ")
				.append("WHERE B.MM_MTRNO = :meterNumber AND B.MM_METER_SIZE_ID = :meterSize ")
				.append("AND B.MM_OWNERSHIP = :meterOwnership AND B.MM_MTRMAKE = :meterMake ");

		if (meterYearId != null) {
			queryBuilder.append("AND B.MM_MANUFACTURING_YEAR_ID = :meterYearId ");
		}

		queryBuilder.append("UNION ")
		.append("SELECT b.METER_ID, b.MM_METER_SIZE_ID, b.MM_OWNERSHIP, b.MM_MTRMAKE, ")
				.append("b.MM_MAX_READING, b.MM_INITIAL_READING, a.CS_CCNSTATUS, ")
				.append("A.CS_CCN, A.CS_ID, b.MM_MANUFACTURING_YEAR_ID ")
				.append("FROM tb_wt_csmr_info a ")
				.append("RIGHT JOIN tb_wt_meter_mas b ON b.METER_ID = a.CS_METER_ID ")
				.append("WHERE a.CS_METER_ID IS NULL AND B.MM_MTRNO = :meterNumber ")
				.append("AND B.MM_METER_SIZE_ID = :meterSize AND B.MM_OWNERSHIP = :meterOwnership ")
				.append("AND B.MM_MTRMAKE = :meterMake ");

		if (meterYearId != null) {
			queryBuilder.append("AND B.MM_MANUFACTURING_YEAR_ID = :meterYearId ");
		}

		final Query query = createNativeQuery(queryBuilder.toString());
		query.setParameter("meterNumber", meterNumber);
		query.setParameter("meterSize", meterSize);
		query.setParameter("meterMake", meterMake);
		query.setParameter("meterOwnership", meterOwnership);

		if (meterYearId != null) {
			query.setParameter("meterYearId", meterYearId);
		}

		try {
			result = query.getResultList();
		} catch (final Exception e) {
			LOGGER.error("Exception In Fetching Meter Master List", e);
			throw new FrameworkException("Exception In Fetching Meter Master List", e);
		}
		return result;
	}
	
	
	@Override
	public boolean deleteCutOff(MeterCutOffRestorationDTO dto) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			final Query query = createQuery("UPDATE TbWaterCutOffEntity t set t.IsDeleted=?" + "WHERE t.cutId = ? ");
			query.setParameter(1, dto.getIsDeleted());
			query.setParameter(2, dto.getMeterCutId());
			updateValue = query.executeUpdate();
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			throw new FrameworkException("Exception In Deleting Cut-Off", e);
		}
		return upadateFlag;
	}
	
	@Override
	public boolean deleteRestore(MeterCutOffRestorationDTO dto) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			final Query query = createQuery("UPDATE TbWaterRestorationEntity t set t.IsDeleted=?" + "WHERE t.restId = ? ");
			query.setParameter(1, dto.getIsDeleted());
			query.setParameter(2, dto.getRestId());
			updateValue = query.executeUpdate();
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			throw new FrameworkException("Exception In Deleting Restore", e);
		}
		return upadateFlag;
	}

	@Override
	public boolean updateCsmrInfoCutAndMeterId(MeterCutOffRestorationDTO dto) {
	
			Integer updateValue = 0;
			boolean upadateFlag = false;
			try {
				final Query query = createQuery(
						"Update TbWtCsmrInfoEntity t set t.cutStatus=?,t.csMeterId=? " + "WHERE t.csIdn=? AND t.orgId=?");
				query.setParameter(1, dto.getCutRestoreStatus());
				query.setParameter(2, dto.getMeterId());
				query.setParameter(3, dto.getCsIdn());
				query.setParameter(4, dto.getOrgId());
				updateValue = query.executeUpdate();
				if (updateValue > 0) {
					upadateFlag = true;
				}
			} catch (final Exception e) {
				throw new FrameworkException("Exception In Updating In CsmrInfo", e);
			}
			return upadateFlag;
		
	}

    @Override
    public List<Object[]> getMeterCutRestoreDetails(String csCcn) {
        Object rs = null;
        List<Object[]> result = null;
        final Query query = createNativeQuery("select CS_CCN,BINDER,FOLIO,CUT_ID,CUT_CUTOFF_DATE,CUT_REASON,CUT_CUTOFF_RDG,CUT_SANCTION_N,cutoff_CUT_STATUS, \r\n" + 
                "                cutoff_mm_mtrno,cutoff_METER_MAKE,cutoff_METER_SIZE,cutoff_METER_OWNERSHIP, \r\n" + 
                "                REST_RESTORE_DATE,Restore_REASON,REST_RESTORE_RDG,REST_SANCTION_N,restore_mm_mtrno,restore_METER_MAKE, \r\n" + 
                "                restore_METER_SIZE,restore_METER_OWNERSHIP , (select EMPLOGINNAME from employee where empid=cut_createdBY), (select EMPLOGINNAME from employee where empid=cut_APRVBY), (select EMPLOGINNAME from employee where empid=res_createdBY), (select EMPLOGINNAME from employee where empid=res_APRVBY) from \r\n" + 
                "                 \r\n" + 
                "                 \r\n" + 
                "                (select b.CUT_ID,a.CS_CCN,a.BINDER,a.FOLIO,b.CUT_CUTOFF_DATE,b.CUT_REASON,b.CUT_CUTOFF_RDG,b.CUT_SANCTION_N,b.CUT_STATUS cutoff_CUT_STATUS, \r\n" + 
                "                b.mm_mtrno cutoff_mm_mtrno,b.METER_MAKE cutoff_METER_MAKE, \r\n" + 
                "                b.METER_SIZE cutoff_METER_SIZE,b.METER_OWNERSHIP cutoff_METER_OWNERSHIP,c.REST_RESTORE_DATE,c.Restore_REASON,c.REST_RESTORE_RDG,c.REST_SANCTION_N, \r\n" + 
                "                c.mm_mtrno restore_mm_mtrno,c.METER_MAKE restore_METER_MAKE, \r\n" + 
                "                c.METER_SIZE restore_METER_SIZE,c.METER_OWNERSHIP restore_METER_OWNERSHIP, b.CREATEDBY cut_createdBY, b.APRVBY cut_APRVBY,c.CREATEDBY res_createdBY, c.APRVBY res_APRVBY from \r\n" + 
                "                (select CS_ID,CS_CCN,CS_COD_DWZID2 BINDER,CS_COD_DWZID3 FOLIO \r\n" + 
                "                from TB_WT_CSMR_INFO x \r\n" + 
                "                where ISDELETED='N' \r\n" + 
                "                AND CS_CCN IS NOT NULL \r\n" + 
                "                and CS_CCN =:csCcn \r\n" + 
                "                ) a \r\n" + 
                "                 \r\n" + 
                "                join \r\n" + 
                "                 \r\n" + 
                "                (select x.CUT_ID,x.CUT_CCN_ID,x.CUT_METER_ID,x.CUT_REASON_AQ8_ID,c.CPD_DESC CUT_REASON,x.CUT_CUTOFF_DATE,x.CUT_STATUS,x.CUT_CUTOFF_RDG,x.CUT_SANCTION_N, \r\n" + 
                "                (select mm_mtrno from tb_wt_meter_mas where meter_id=x.CUT_METER_ID) mm_mtrno, \r\n" + 
                "                (SELECT CPD_DESC FROM TB_WT_METER_MAS A,TB_COMPARAM_DET B WHERE METER_ID = x.CUT_METER_ID AND MM_MTRMAKE=CPD_ID) METER_MAKE, \r\n" + 
                "                (SELECT CPD_DESC FROM TB_WT_METER_MAS A,TB_COMPARAM_DET B WHERE METER_ID = x.CUT_METER_ID AND MM_METER_SIZE_ID=CPD_ID) METER_SIZE, \r\n" + 
                "                (SELECT CPD_DESC FROM TB_WT_METER_MAS A,TB_COMPARAM_DET B WHERE METER_ID = x.CUT_METER_ID AND MM_OWNERSHIP=CPD_ID) METER_OWNERSHIP \r\n" + 
                "                ,y.EMPID CREATEDBY , coalesce(z.EMPID ,x.CREATEDBY) APRVBY\r\n" + 
                "                from (select concat(:csCcn ,'/CTO/' , a.CUT_ID) ref_no,  a.* from tb_wt_ccn_cutoff a\r\n" + 
                "                                where a.CUT_CCN_ID = (select cs_id from tb_wt_csmr_info where cs_ccn=:csCcn) and a.ISDELETED='N'  and (a.APRV_FLAG = 'A' OR a.APRV_FLAG IS NULL)) x\r\n" + 
                "                                left join\r\n" + 
                "                                (select EMPID,REFERENCE_ID from tb_workflow_action where DECISION = 'SUBMITTED') y on x.ref_no = y.REFERENCE_ID\r\n" + 
                "                                left join\r\n" + 
                "                                (select EMPID,REFERENCE_ID from tb_workflow_action where DECISION = 'APPROVED') z on x.ref_no = z.REFERENCE_ID \r\n" + 
                "                left join TB_COMPARAM_DET c on x.CUT_REASON_AQ8_ID=c.CPD_ID                  \r\n" + 
                "                ) b on a.CS_ID = b.CUT_CCN_ID \r\n" + 
                "                 \r\n" + 
                "                left join \r\n" + 
                "                 \r\n" + 
                "                (select x.CUT_ID,x.CUT_CCN_ID,x.CUT_STATUS,y.REST_METER_ID,y.REST_REASON_AQ8_ID,y.REST_RESTORE_RDG,y.REST_RESTORE_DATE,c.CPD_DESC Restore_REASON, \r\n" + 
                "                y.REST_SANCTION_N,(select mm_mtrno from tb_wt_meter_mas where meter_id=y.REST_METER_ID) mm_mtrno, \r\n" + 
                "                (SELECT CPD_DESC FROM TB_WT_METER_MAS A,TB_COMPARAM_DET B WHERE METER_ID = y.REST_METER_ID AND MM_MTRMAKE=CPD_ID) METER_MAKE, \r\n" + 
                "                (SELECT CPD_DESC FROM TB_WT_METER_MAS A,TB_COMPARAM_DET B WHERE METER_ID = y.REST_METER_ID AND MM_METER_SIZE_ID=CPD_ID) METER_SIZE, \r\n" + 
                "                (SELECT CPD_DESC FROM TB_WT_METER_MAS A,TB_COMPARAM_DET B WHERE METER_ID = y.REST_METER_ID AND MM_OWNERSHIP=CPD_ID) METER_OWNERSHIP ,l.CREATEDBY , coalesce(l.APRVBY ,y.CREATEDBY) APRVBY\r\n" + 
                "                from (select CUT_ID,CUT_CCN_ID,CUT_STATUS from tb_wt_ccn_cutoff where CUT_CCN_ID = (select cs_id from tb_wt_csmr_info where cs_ccn=:csCcn) and ISDELETED='N') x,tb_wt_ccn_restoration y \r\n" + 
                "                left join TB_COMPARAM_DET c on y.REST_REASON_AQ8_ID=c.CPD_ID  left join TB_WT_CCN_RESTORATION_APRV l on l.REST_CUT_ID=y.REST_CUT_ID \r\n" + 
                "                where x.CUT_ID = y.REST_CUT_ID and (y.APRV_FLAG = 'A' OR y.APRV_FLAG IS NULL)\r\n" + 
                "                and y.ISDELETED='N' \r\n" + 
                "                ) c on b.CUT_ID = c.CUT_ID \r\n" + 
                "                ) x \r\n" + 
                "                 \r\n" + 
                "                  UNION \r\n" + 
                "                 \r\n" + 
                "                 \r\n" + 
                "                select CS_CCN,BINDER,FOLIO,CUT_ID,CUT_CUTOFF_DATE,CUT_REASON,CUT_CUTOFF_RDG,CUT_SANCTION_N,cutoff_CUT_STATUS, \r\n" + 
                "                cutoff_mm_mtrno,cutoff_METER_MAKE,cutoff_METER_SIZE,cutoff_METER_OWNERSHIP, \r\n" + 
                "                REST_RESTORE_DATE,Restore_REASON,REST_RESTORE_RDG,REST_SANCTION_N,restore_mm_mtrno,restore_METER_MAKE, \r\n" + 
                "                restore_METER_SIZE,restore_METER_OWNERSHIP,cut_createdBY, cut_APRVBY, res_createdBY, res_APRVBY from \r\n" + 
                "                 \r\n" + 
                "                (select a.CS_CCN,a.BINDER,a.FOLIO, \r\n" + 
                "                null AS CUT_ID, null as CUT_CUTOFF_DATE,null as CUT_REASON,null as CUT_CUTOFF_RDG,null as CUT_SANCTION_N,null as cutoff_CUT_STATUS,null as cutoff_mm_mtrno, \r\n" + 
                "                null as cutoff_METER_MAKE,null as cutoff_METER_SIZE,null as cutoff_METER_OWNERSHIP, \r\n" + 
                "                c.REST_RESTORE_DATE,c.Restore_REASON,c.REST_RESTORE_RDG,c.REST_SANCTION_N,c.mm_mtrno restore_mm_mtrno,c.METER_MAKE restore_METER_MAKE, \r\n" + 
                "                c.METER_SIZE restore_METER_SIZE,c.METER_OWNERSHIP restore_METER_OWNERSHIP ,NULL cut_createdBY , NULL cut_APRVBY, CREATEDBY res_createdBY, APRVBY res_APRVBY from \r\n" + 
                "                (select CS_ID,CS_CCN,CS_COD_DWZID2 BINDER,CS_COD_DWZID3 FOLIO,CS_CCN_IDN_ID \r\n" + 
                "                from TB_WT_CSMR_INFO x \r\n" + 
                "                where ISDELETED='N' \r\n" + 
                "                AND CS_CCN IS NOT NULL \r\n" + 
                "                and CS_CCN = :csCcn \r\n" + 
                "                ) a \r\n" + 
                "                 \r\n" + 
                "                join \r\n" + 
                "                 \r\n" + 
                "                (select x.CS_CCN_IDN_ID,y.REST_METER_ID,y.REST_REASON_AQ8_ID,y.REST_RESTORE_RDG,y.REST_RESTORE_DATE,c.CPD_DESC Restore_REASON, \r\n" + 
                "                y.REST_SANCTION_N,(select mm_mtrno from tb_wt_meter_mas where meter_id=y.REST_METER_ID) mm_mtrno, \r\n" + 
                "                (SELECT CPD_DESC FROM TB_WT_METER_MAS A,TB_COMPARAM_DET B WHERE METER_ID = y.REST_METER_ID AND MM_MTRMAKE=CPD_ID) METER_MAKE, \r\n" + 
                "                (SELECT CPD_DESC FROM TB_WT_METER_MAS A,TB_COMPARAM_DET B WHERE METER_ID = y.REST_METER_ID AND MM_METER_SIZE_ID=CPD_ID) METER_SIZE, \r\n" + 
                "                (SELECT CPD_DESC FROM TB_WT_METER_MAS A,TB_COMPARAM_DET B WHERE METER_ID = y.REST_METER_ID AND MM_OWNERSHIP=CPD_ID) METER_OWNERSHIP ,l.CREATEDBY , coalesce(l.APRVBY ,y.CREATEDBY) APRVBY\r\n" + 
                "                from (select CS_CCN_IDN_ID from TB_WT_CSMR_INFO where CS_CCN = :csCcn and ISDELETED='N') x,tb_wt_ccn_restoration y \r\n" + 
                "                left join TB_COMPARAM_DET c on y.REST_REASON_AQ8_ID=c.CPD_ID left join TB_WT_CCN_RESTORATION_APRV l on l.REST_CUT_ID=y.REST_CUT_ID \r\n" + 
                "                where x.CS_CCN_IDN_ID = y.REST_IDN_ID and (y.APRV_FLAG = 'A' OR y.APRV_FLAG IS NULL)\r\n" + 
                "                and y.ISDELETED='N' \r\n" + 
                "                ) c on a.CS_CCN_IDN_ID = c.CS_CCN_IDN_ID \r\n" + 
                "                ) x ;\r\n" + 
                "                ");
        
        query.setParameter("csCcn",csCcn );
        try {
                result = query.getResultList();
        } catch (final Exception e) {
                LOGGER.error("Exception In Fetching Meter details List", e);
                throw new FrameworkException("Exception In Fetching Meter details List", e);
        }
        return result;
    }
	
}
