package com.abm.mainet.common.dao;

import java.util.Date;
import java.util.List;

import javax.persistence.NoResultException;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import com.abm.mainet.common.domain.CFCApplicationAddressEntity;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;

/**
 * @author Rajendra.Bhujbal
 *
 */

@Primary @Repository
public class CFCApplicationMasterDAO extends AbstractDAO<TbCfcApplicationMstEntity> implements ICFCApplicationMasterDAO {

    private static final Logger logger = LoggerFactory.getLogger(CFCApplicationMasterDAO.class);

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.cfc.DAO.ICFCApplicationMasterDAO#getCFCApplicationMasterByApplicationId(long)
     */
    @Override
    public TbCfcApplicationMstEntity getCFCApplicationMasterByApplicationId(final long applicationId, final long orgId) {

        final Query query = entityManager.createQuery(
                "SELECT am FROM TbCfcApplicationMstEntity am WHERE am.apmApplicationId=?1 AND am.tbOrganisation.orgid=?2");
        query.setParameter(1, applicationId);
        query.setParameter(2, orgId);
        return (TbCfcApplicationMstEntity) query.getSingleResult();
    }

    @Override
    public long getServiceIdByApplicationId(final long applicationId, final long orgId) {

        final Query query = entityManager.createQuery(
                "SELECT am.tbServicesMst.smServiceId FROM TbCfcApplicationMstEntity am WHERE am.apmApplicationId=?1 AND am.tbOrganisation.orgid=?2");
        query.setParameter(1, applicationId);
        query.setParameter(2, orgId);

        final Object serviceID = query.getSingleResult();

        return (long) serviceID;
    }

    @Override
    public CFCApplicationAddressEntity getApplicantsDetailsDao(final long apmApplicationId) {
        final Query query = entityManager.createQuery("FROM CFCApplicationAddressEntity aa WHERE aa.apmApplicationId=?1 ");
        query.setParameter(1, apmApplicationId);

        return (CFCApplicationAddressEntity) query.getSingleResult();
    }

    @Override
    public TbCfcApplicationMstEntity getCFCApplicationByApplicationId(final long applicationId, final long orgId) {
        TbCfcApplicationMstEntity entity = null;
        final Query query = entityManager.createQuery(
                "SELECT am FROM TbCfcApplicationMstEntity am WHERE am.apmApplicationId=?1 AND am.tbOrganisation.orgid=?2");
        query.setParameter(1, applicationId);
        query.setParameter(2, orgId);
        try {
            entity = (TbCfcApplicationMstEntity) query.getSingleResult();
        } catch (final NoResultException nre) {
            // Ignore this because as per logic this is ok!
        }
        return entity;
    }

    /**
     *
     */
    @Override
    public boolean updateApprovedBy(final TbCfcApplicationMstEntity entity) {

        final Query query = entityManager.createQuery(
                "UPDATE TbCfcApplicationMstEntity am SET am.apmApprovedBy=:apmApprovedBy, am.apmApprovedDate=:apmApprovedDate,"
                        + "am.updatedBy=:updatedBy, am.updatedDate=:updatedDate, am.lgIpMacUpd=:lgIpMacUpd, am.apmApplClosedFlag=:apmApplClosedFlag WHERE am.apmApplicationId=:apmApplicationId");

        query.setParameter("apmApprovedBy", entity.getApmApprovedBy());
        query.setParameter("apmApprovedDate", entity.getApmApprovedDate());
        query.setParameter("updatedBy", entity.getUpdatedBy());
        query.setParameter("updatedDate", new Date());
        query.setParameter("lgIpMacUpd", entity.getLgIpMacUpd());
        query.setParameter("apmApplClosedFlag", "Y");
        query.setParameter("apmApplicationId", entity.getApmApplicationId());

        return query.executeUpdate() == 1 ? true : false;
    }

    @Override
    public boolean updateCFCApplicationMasterPaymentStatus(final long applicationId, final String paid, final long orgid) {
        TbCfcApplicationMstEntity applicationStatus = null;
        final Query query = entityManager.createQuery(
                "select s from TbCfcApplicationMstEntity s where s.tbOrganisation.orgid=?1 and s.apmApplicationId=?2");
        query.setParameter(1, orgid);
        query.setParameter(2, applicationId);
        try {
            applicationStatus = (TbCfcApplicationMstEntity) query.getSingleResult();
        } catch (final NoResultException nre) {
        }
        if (applicationStatus != null) {
            applicationStatus.setApmPayStatFlag(paid);
            try {
                entityManager.merge(applicationStatus);
                return true;
            } catch (final Exception e) {
                logger.info("Norecord avilable in TbCfcApplicationMstEntity for update:" + applicationId);
                return false;
            }
        }
        return false;
    }

    @Override
    public TbCfcApplicationMstEntity getApplicationMaster(final long applicationId, final Organisation orgnisation) {
        TbCfcApplicationMstEntity master = null;
        final Query query = createQuery(
                "select s from TbCfcApplicationMstEntity s where s.tbOrganisation = ?1 and s.apmApplicationId = ?2 ");
        query.setParameter(1, orgnisation);
        query.setParameter(2, applicationId);
        try {
            master = (TbCfcApplicationMstEntity) query.getSingleResult();
        } catch (final NoResultException nre) {
            logger.info("Norecord avilable in TbCfcApplicationMstEntity for:" + applicationId);
        }
        return master;
    }

    @Override
    public void updateCFCApplicationStatus(final String status, final long applicationId) {
        final String HQL = "UPDATE TbCfcApplicationMstEntity as s set s.apmChklstVrfyFlag = :apmChklstVrfyFlag, s.apmApplSuccessFlag = :apmApplSuccessFlag, s.apmApplClosedFlag = :apmApplClosedFlag   WHERE s.apmApplicationId = :apmApplicationId ";
        final Query query = createQuery(HQL);

        query.setParameter("apmApplicationId", applicationId);

        if (status.equals("A")) {
            query.setParameter("apmChklstVrfyFlag", "Y");
            query.setParameter("apmApplSuccessFlag", "");
            query.setParameter("apmApplClosedFlag", "");
        }

        if (status.equals("R")) {
            query.setParameter("apmChklstVrfyFlag", "N");
            query.setParameter("apmApplSuccessFlag", "N");
            query.setParameter("apmApplClosedFlag", "Y");
        }

        if (status.equals("H")) {
            query.setParameter("apmChklstVrfyFlag", "H");
            query.setParameter("apmApplSuccessFlag", "N");
            query.setParameter("apmApplClosedFlag", "");
        }

        query.executeUpdate();

    }

    @Override
    public TbCfcApplicationMstEntity getCFCApplicationByRefNoOrAppNo(String refNumber, Long applicationId, Long orgid) {
        final Query query = entityManager.createNativeQuery("SELECT * FROM TB_CFC_APPLICATION_MST  WHERE (REF_NO=?1 OR APM_APPLICATION_ID=?2) AND ORGID=?3", TbCfcApplicationMstEntity.class);

        query.setParameter(1, refNumber);
        query.setParameter(2, applicationId);
        query.setParameter(3, orgid);
        return (TbCfcApplicationMstEntity) query.getSingleResult();       
    }

	@Override
	public List<Long> fetchApplicationIdByRefNum(String refNumber, Long orgId) {
		final Query query = createQuery(
                "select s.apmApplicationId from TbCfcApplicationMstEntity s where s.refNo =:refNumber ");
		query.setParameter("refNumber", refNumber);
        return query.getResultList(); 
	}
	
	
		@Override
	    public Long getRenLicNumberByApplicationId(Long applicationId) {
	        // TODO Auto-generated method stub
	        Long data = 0l;
	        final Query query = entityManager.createQuery(
	                "select mas.plumLicNo from PlumberRenewalRegisterMaster ren,PlumberMaster mas where ren.plum_id=mas.plumId and ren.apm_application_id=:appId");
	        query.setParameter("appId", applicationId);
	        try {
	        	String resultList = query.getSingleResult().toString();
				data = Long.parseLong(resultList);
	        } catch (final Exception e) {
	        	logger.error("Exception in Plumber License Authorisation applicationId:" + applicationId, e);
	        }
	        return data;

	    }
		
		@Override
		public Long getDupLicNumberByApplicationId(Long applicationNumber, Long orgId) {
			Long data = 0l;
			final Query query = createQuery(
					"select mas.plumLicNo from TbDuplicatePlumberLicenseEntity dup,PlumberMaster mas where dup.plumId=mas.plumId and  dup.apmApplicationId=?1 and dup.orgId=?2");
			query.setParameter(1, applicationNumber);
			query.setParameter(2, orgId);
			try {
				String resultList = query.getSingleResult().toString();
				data = Long.parseLong(resultList);
			} catch (final Exception e) {
				logger.error("Exception in Serching Duplicate Plumber Detail Application Number:" + applicationNumber, e);
			}
			return data;
		}
		
}
