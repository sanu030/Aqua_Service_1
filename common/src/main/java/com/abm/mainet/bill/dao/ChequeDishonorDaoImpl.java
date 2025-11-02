package com.abm.mainet.bill.dao;

import java.util.Date;
import java.util.List;

import javax.persistence.Query;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.abm.mainet.common.dao.AbstractDAO;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.acccount.domain.TbSrcptModesDetEntity;

/**
 * @author Rahul.Yadav
 *
 */
@Primary @Repository
public class ChequeDishonorDaoImpl extends AbstractDAO<Long> implements ChequeDishonorDao {

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.web.cfc.challan.dao.ChequeDishonorDao#fetchChequePaymentData(java.lang.Long, long)
     */
    @SuppressWarnings("unchecked")
    @Override
    public List<TbServiceReceiptMasEntity> fetchChequePaymentData(final List<Long> chequeId,
            final long orgid, final Long deptId, final Date fromDate, final Date toDate, final String receiptNo,
            final Long chequeNo,  final Long locId) {

        final StringBuilder qlString1 = new StringBuilder(
                "select s from  TbServiceReceiptMasEntity s where  s.dpDeptId=:dpDeptId and s.orgId=:orgId and s.fieldId =:locId and  s.receiptDelFlag is null "
                + " and s.rmRcptid in (select mode.rmRcptid.rmRcptid from TbSrcptModesDetEntity mode where mode.orgId=:orgId and  mode.cpdFeemode"
                + " in (:cpdFeemode) and mode.rdSrChkDis is null and mode.rmRcptid.rmRcptid in (select d.rmRcptid.rmRcptid from TbSrcptFeesDetEntity d "
                 + " where d.orgId=:orgId) ");

        if (chequeNo != null) {
            qlString1.append(" and mode.rdChequeddno=:rdChequeddno ");
        }
        qlString1.append(")");

        if ((fromDate != null) && (toDate != null)) {
            qlString1.append(" and s.rmDate between :fromDate and :todate ");
        }

        if (!StringUtils.isEmpty(receiptNo)) {
            qlString1.append(" and s.rmRcptno=:rmRcptno ");
        }
        qlString1.append(" order by s.rmRcptno desc ");

        final Query query = entityManager.createQuery(qlString1.toString());
        query.setParameter("cpdFeemode", chequeId);
        query.setParameter("orgId", orgid);
        query.setParameter("dpDeptId", deptId);
        query.setParameter("locId", locId);
        if ((fromDate != null) && (toDate != null)) {
            query.setParameter("fromDate", fromDate);
            query.setParameter("todate", toDate);
        }
        if (!StringUtils.isEmpty(receiptNo)) {
            query.setParameter("rmRcptno", receiptNo);
        }
        if (chequeNo != null) {
            query.setParameter("rdChequeddno", chequeNo);
        }
        final List<TbServiceReceiptMasEntity> result = query.getResultList();
        return result;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.web.cfc.challan.dao.ChequeDishonorDao#updateFeeDet(com.abm.mainetservice.core.entity.
     * TbSrcptModesDetEntity)
     */
    @Override
    public void updateFeeDet(final TbSrcptModesDetEntity feeDet) {

        entityManager.merge(feeDet);
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.web.cfc.challan.dao.ChequeDishonorDao#fetchReceiptFeeDetails(java.lang.Long)
     */
    @Override
    public TbSrcptModesDetEntity fetchReceiptFeeDetails(final Long rdModesid, final Long orgId) {
        final Query query = entityManager
                .createQuery("select m from TbSrcptModesDetEntity m where m.rdModesid=:rdModesid and m.orgId=:orgId ");
        query.setParameter("rdModesid", rdModesid);
        query.setParameter("orgId", orgId);
        final TbSrcptModesDetEntity result = (TbSrcptModesDetEntity) query.getSingleResult();
        return result;
    }

    @Override
    public void updateLoiNotPaid(final String rmLoiNo, final Long orgid) {
        final Query query = entityManager.createQuery(
                "update TbLoiMasEntity m set m.loiPaid='N' where m.loiNo=:loiNo and m.compositePrimaryKey.orgid=:orgId ");
        query.setParameter("loiNo", rmLoiNo);
        query.setParameter("orgId", orgid);
        query.executeUpdate();
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<TbServiceReceiptMasEntity> fetchChequePaymentDataWithAccount(final List<Long> chequeId, final long orgid,
            final Long deptId, final Date fromDate, final Date toDate, final String receiptNo, final Long chequeNo,
            final Long bankId) {
        final StringBuilder qlString1 = new StringBuilder(
                "select s from  TbServiceReceiptMasEntity s where  s.dpDeptId=:dpDeptId and s.orgId=:orgId"
                        + " and s.rmRcptid in (select mode.rmRcptid.rmRcptid from TbSrcptModesDetEntity mode where mode.orgId=:orgId and  mode.cpdFeemode"
                        + " in (:cpdFeemode) and mode.rdSrChkDis is null and mode.rmRcptid.rmRcptid in (select d.rmRcptid.rmRcptid from TbSrcptFeesDetEntity d "
                        + " where d.orgId=:orgId and d.depositeSlipId is not null and d.depositeSlipId in ( select a.depositeSlipId from "
                        + " AccountBankDepositeSlipMasterEntity a where a.depositeBAAccountId=:cbBankid and a.orgid=:orgId ) ) ");

        if (chequeNo != null) {
            qlString1.append(" and mode.rdChequeddno=:rdChequeddno ");
        }
        qlString1.append(")");

        if ((fromDate != null) && (toDate != null)) {
            qlString1.append(" and s.rmDate between :fromDate and :todate ");
        }

        if (receiptNo != null) {
            qlString1.append(" and s.rmRcptno=:rmRcptno ");
        }
        qlString1.append(" order by s.rmRcptno desc ");

        final Query query = entityManager.createQuery(qlString1.toString());
        query.setParameter("cpdFeemode", chequeId);
        query.setParameter("orgId", orgid);
        query.setParameter("dpDeptId", deptId);
        if ((fromDate != null) && (toDate != null)) {
            query.setParameter("fromDate", fromDate);
            query.setParameter("todate", toDate);
        }
        if (receiptNo != null) {
            query.setParameter("rmRcptno", receiptNo);
        }
        if (chequeNo != null) {
            query.setParameter("rdChequeddno", chequeNo);
        }
        query.setParameter("cbBankid", bankId);
        final List<TbServiceReceiptMasEntity> result = query.getResultList();
        return result;
    }
    
    @Override
    public List<TbServiceReceiptMasEntity> fetchChequePaymentDataForEdit(final List<Long> chequeId,
            final long orgid, final Long deptId, final Date fromDate, final Date toDate, final String receiptNo,
            final Long chequeNo,  final Long locId) {

        final StringBuilder qlString1 = new StringBuilder(
                "select s from  TbServiceReceiptMasEntity s where  s.dpDeptId=:dpDeptId and s.orgId=:orgId and s.fieldId =:locId "
                + " and s.rmRcptid in (select mode.rmRcptid.rmRcptid from TbSrcptModesDetEntity mode where mode.orgId=:orgId and  mode.cpdFeemode"
                + " in (:cpdFeemode) and mode.rdSrChkDis is not null and mode.rmRcptid.rmRcptid in (select d.rmRcptid.rmRcptid from TbSrcptFeesDetEntity d "
                 + " where d.orgId=:orgId) ");

        if (chequeNo != null) {
            qlString1.append(" and mode.rdChequeddno=:rdChequeddno ");
        }
        qlString1.append(")");

        if ((fromDate != null) && (toDate != null)) {
            qlString1.append(" and s.rmDate between :fromDate and :todate ");
        }

        if (!StringUtils.isEmpty(receiptNo)) {
            qlString1.append(" and s.rmRcptno=:rmRcptno ");
        }
        qlString1.append(" order by s.rmRcptno desc ");

        final Query query = entityManager.createQuery(qlString1.toString());
        query.setParameter("cpdFeemode", chequeId);
        query.setParameter("orgId", orgid);
        query.setParameter("dpDeptId", deptId);
        query.setParameter("locId", locId);
        if ((fromDate != null) && (toDate != null)) {
            query.setParameter("fromDate", fromDate);
            query.setParameter("todate", toDate);
        }
        if (!StringUtils.isEmpty(receiptNo)) {
            query.setParameter("rmRcptno", receiptNo);
        }
        if (chequeNo != null) {
            query.setParameter("rdChequeddno", chequeNo);
        }
        final List<TbServiceReceiptMasEntity> result = query.getResultList();
        return result;
    }
    
    @Override
    public void updateReceiptFeeDetails(TbSrcptModesDetEntity tbSrcptModesDetEntity) {
        final Query query = entityManager
                .createQuery("update  TbSrcptModesDetEntity m set m.rdSrChkDate=:rdSrChkDate  where m.rdModesid=:rdModesid and m.orgId=:orgId ");
        query.setParameter("rdSrChkDate", tbSrcptModesDetEntity.getRdSrChkDate());
        query.setParameter("rdModesid", tbSrcptModesDetEntity.getRdModesid());
        query.setParameter("orgId", tbSrcptModesDetEntity.getOrgId());
        
         query.executeUpdate();
        
    }

	@SuppressWarnings("unchecked")
	@Override
	@Transactional(readOnly = true)
	public List<TbSrcptModesDetEntity> fetchReceiptFeeDetailsList(List<Long> modeKeyList, Long orgId) {
		final Query query = entityManager.createQuery(
	            "select m from TbSrcptModesDetEntity m left join fetch m.rmRcptid where m.orgId = :orgId and m.rdModesid IN ( :modeKeyList )");
	    query.setParameter("modeKeyList", modeKeyList);
	    query.setParameter("orgId", orgId);
	    final List<TbSrcptModesDetEntity> results = query.getResultList();
		    return results;
		}

	@Override
	@Transactional
	public void updateReceiptFeeDetailsList(List<TbSrcptModesDetEntity> entityLists) {
		for (TbSrcptModesDetEntity tbSrcptModesDetEntity : entityLists) {
	        final Query query = entityManager.createQuery(
	            "update TbSrcptModesDetEntity m set m.rdSrChkDate = :rdSrChkDate, m.updatedDate = :updatedDate " +
	            "where m.rdModesid = :rdModesid and m.orgId = :orgId"
	        );
	        query.setParameter("rdSrChkDate", tbSrcptModesDetEntity.getRdSrChkDate());
	        query.setParameter("updatedDate", tbSrcptModesDetEntity.getUpdatedDate());
	        query.setParameter("rdModesid", tbSrcptModesDetEntity.getRdModesid());
	        query.setParameter("orgId", tbSrcptModesDetEntity.getOrgId());
	        
	        query.executeUpdate();
	    }
		
	}

}
