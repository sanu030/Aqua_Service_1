/**
 *
 */
package com.abm.mainet.common.integration.payment.dao;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Query;

import org.apache.commons.collections.CollectionUtils;
import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.TransactionException;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dao.RestDaoImpl;
import com.abm.mainet.common.integration.payment.entity.PGBankDetail;
import com.abm.mainet.common.integration.payment.entity.PGBankParameter;
import com.abm.mainet.common.integration.payment.entity.PaymentTransactionMas;

/**
 * @author umashanker.kanaujiya
 *
 */
@Primary @Repository
public class PaymentDAOImpl extends RestDaoImpl<PaymentTransactionMas> implements PaymentDAO {

    private static Logger LOG = Logger.getLogger(PaymentDAOImpl.class);

    /*
     * (non-Javadoc)
     * @see com.abm.mainetsource.payment.dao.PaymentDAO#invokeSequence()
     */
    @Override
    public Long genrateTrackId() {

        final Query query = entityManager.createNativeQuery("select TransId.nextval from dual");
        final BigDecimal result = (BigDecimal) query.getSingleResult();
        return result.longValue();
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetsource.payment.dao.PaymentDAO#savePaymentTransaction(com.abm.mainetsource.payment.entity.
     * PaymentTransactionMas)
     */
    @Override
    public void savePaymentTransaction(final PaymentTransactionMas paymentTransactionMas) {
        LOG.info("Start The savePaymentTransaction()");
        try {

            // PaymentTransactionMas entity =entityManager.merge(paymentTransactionMas) ;
            entityManager.persist(paymentTransactionMas);

        } catch (final Exception e) {

            LOG.error("Exception occur in savePaymentTransaction()", e);
            throw new FrameworkException(e.getMessage());
        }
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetsource.payment.dao.PaymentDAO#getMerchantMasterParamByBankId(long, long)
     */
    @Override
    public List<PGBankParameter> getMerchantMasterParamByBankId(final Long cbBankid, final long orgId) {

        final Query query = entityManager.createQuery("Select pg  from PGBankParameter pg where pg.pgId = ?1");
        query.setParameter(1, cbBankid);
        final List<PGBankParameter> bankParamDets = query.getResultList();
        return bankParamDets;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetsource.payment.dao.PaymentDAO#getBankDetailByBankId(long, long)
     */
    @Override
    public PGBankDetail getBankDetailByBankId(final Long cbBankid, final Long orgId) {
        final Query query = entityManager.createQuery("select p from PGBankDetail p where p.pgId =?1 and p.orgId =?2");
        query.setParameter(1, cbBankid);
        query.setParameter(2, orgId);
        final PGBankDetail bankMaster = (PGBankDetail) query.getSingleResult();

        return bankMaster;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetsource.payment.dao.PaymentDAO#getOnlineTransactionMasByTrackId(java.lang.Long)
     */
    @Override
    public PaymentTransactionMas getOnlineTransactionMasByTrackId(final Long txnid) {

        final Query query = entityManager.createQuery("Select o from PaymentTransactionMas o where o.tranCmId = ?1 ");
        query.setParameter(1, txnid);
        final PaymentTransactionMas onlineTransactionMas = (PaymentTransactionMas) query.getSingleResult();
        return onlineTransactionMas;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetsource.payment.dao.PaymentDAO#updateOnlineTransactionMas(com.abm.mainetsource.payment.entity.
     * PaymentTransactionMas)
     */
    @Override
    public PaymentTransactionMas updateOnlineTransactionMas(final PaymentTransactionMas paymentTransactionMas) {

        LOG.info("Start The updateOnlineTransactionMas()");
        PaymentTransactionMas applicationMaster = null;
        try {
            applicationMaster = entityManager.merge(paymentTransactionMas);
            entityManager.persist(applicationMaster);

        } catch (final Exception e) {

            LOG.error("Exception occur in updateOnlineTransactionMas()", e);
            throw new FrameworkException(e.getMessage());
        }
        return applicationMaster;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetsource.payment.dao.PaymentDAO#getAllPgBank(long)
     */
    @Override
    public Map<Long, String> getAllPgBank(final Long orgid) {

        final Query query = entityManager
                .createQuery("select bd from PGBankDetail  bd  where bd.orgId = ?1 and bd.pgStatus='A' ");
        query.setParameter(1, orgid);
        final List<PGBankDetail> bankDetails = query.getResultList();

        final Map<Long, String> bankMap = new LinkedHashMap<>(0);
        for (final PGBankDetail pgBankDetail : bankDetails) {

            bankMap.put(pgBankDetail.getPgId(), pgBankDetail.getPgName());
        }

        return bankMap;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetsource.payment.dao.PaymentDAO#getServiceShortName(java.lang.Long, java.lang.Long)
     */
    @Override
    public String getServiceShortName(final Long smServiceId, final Long orgid) {

        final Query query = entityManager
                .createNamedQuery("select sm from ServiceMaster sm where sm.smServiceId =:smServiceId and sm.orgid =:orgId");
        query.setParameter("smServiceId", smServiceId);
        query.setParameter("orgId", orgid);
        return (String) query.getSingleResult();
    }

    @Override
    public ServiceMaster getServiceName(final String serviceShortName, final Long orgId) {

        LOG.info("Start the getServiceName()");
        ServiceMaster service = null;
        try {

            final Query query = entityManager
                    .createQuery("select sm from ServiceMaster sm where sm.smShortdesc =:shortName and sm.orgid =:orgId ");
            query.setParameter("shortName", serviceShortName);
            query.setParameter("orgId", orgId);
            service = (ServiceMaster) query.getSingleResult();
        } catch (final Exception e) {
            LOG.error("Exception occur in getServiceName() ", e);
            return service;
        }
        return service;
    }

    /**
     * @param cbBankName
     * @param orgId
     * @return List<PGBankParameter>
     */
    /*
     * (non-Javadoc)
     * @see com.abm.mainetsource.payment.dao.PaymentDAO#getBankDetailByBankId(long, long)
     */
    @Override
    public PGBankDetail getBankDetailByBankName(final String cbBankName, final Long orgId) {
        final Query query = entityManager.createQuery("select p from PGBankDetail p where p.pgName =?1 and p.orgId =?2");
        query.setParameter(1, cbBankName);
        query.setParameter(2, orgId);
        final PGBankDetail bankMaster = (PGBankDetail) query.getSingleResult();

        return bankMaster;
    }

	@Override
	public List<PaymentTransactionMas> getPaymentMasterListById(Long tranCmId) {
		 final Query query = entityManager.createQuery("Select o from PaymentTransactionMas o where o.tranCmId = ?1 and o.recvStatus in ('Aborted','failure','success','Cancel')");
	     query.setParameter(1, tranCmId);
	     final List<PaymentTransactionMas> masterList = query.getResultList();
		return masterList;
	}

    @Override
    public PaymentTransactionMas getTransactionBGyTxnId(Long txnId) {

        final Query query = entityManager.createQuery("select b from PaymentTransactionMas b where b.tranCmId=:txnId");
        query.setParameter("txnId", txnId);
        final PaymentTransactionMas taranMas = (PaymentTransactionMas) query.getSingleResult();
        return taranMas;
    }
    
    //ENH 102063 BBPS implementation for Aqua
    @Override
	public PGBankDetail getBankDetailByMerchantId(String merchantId, Long orgId) {
		final Query query = createQuery("Select pg from PGBankDetail pg where pg.merchantId =:merchantId and pg.orgId =:orgId");
	    query.setParameter("merchantId", merchantId);
	    query.setParameter("orgId", orgId);
	    
	    List<PGBankDetail> pgList = new ArrayList<>();
	    pgList = query.getResultList();
	    if(CollectionUtils.isNotEmpty(pgList)){
	    	return pgList.get(0);
	    }
	    	return null;
	}

    //ENH 102063 BBPS implementation for Aqua
	@Override
	public long getCountByTransactionId(String recvMihpayid, Long orgId) {
		final Query query = createQuery(
                "select count(*) from PaymentTransactionMas tr where tr.orgId=:orgId and tr.recvMihpayid=:recvMihpayid");
        query.setParameter("recvMihpayid", recvMihpayid);
        query.setParameter("orgId", orgId);
        Long result = (Long) query.getSingleResult();
        return result;
	}

    //ENH 102063 BBPS implementation for Aqua
	@Override
	public void saveTranscationBeforeResponse(PaymentTransactionMas paymentTransactionMas) {
		Session sess=(Session)entityManager.getDelegate();
		Session newSession = sess.sessionWithOptions().openSession();
		try {

			Transaction tx = newSession.beginTransaction();
		newSession.saveOrUpdate(paymentTransactionMas);
		tx.commit();
		}
		catch(TransactionException ex){			
			System.out.println("Error in trsacation using update/insert in hibernate" + ex);			
		}
		finally {
			newSession.close();
		}
	}

    //ENH 102063 BBPS implementation for Aqua	
	@Override
	public PaymentTransactionMas getTransMasByMihpayId(String recvMihpayid) {
		final Query query = createQuery("Select tr from PaymentTransactionMas tr where tr.recvMihpayid =:recvMihpayid");
	    query.setParameter("recvMihpayid", recvMihpayid);
	    
	    List<PaymentTransactionMas> paymentTransList = new ArrayList<>();
	    paymentTransList=query.getResultList();
	    if(CollectionUtils.isNotEmpty(paymentTransList)){
	    	return paymentTransList.get(0);
	    }
	    	return null;
	}

    /*
     * @Query("select pg.pgId,pg.pgName,pg.pgUrl from PGBankDetail pg where pg.pgName=:bankName") Object[]
     * getPgBankList(@Param("bankName") String bankName);
     */

    /*
     * // Fetching pg bank details SBI from pgbank table
     * @Override public Object[] getPgBankList(String bankName) { Object[] data = null; final Query query = entityManager
     * .createQuery("select pg.pgId,pg.pgName,pg.pgUrl from PGBankDetail pg where pg.pgName=:bankName");
     * query.setParameter("bankName", bankName); List<Object[]> retList = query.getResultList(); if (retList != null &&
     * !retList.isEmpty()) { Object[] result = (Object[]) retList.get(0); return result; } else return data; }
     * @Override public List<Object[]> getpgBankParamList(Long pgId) { final Query query = entityManager
     * .createQuery("select pm.parValue,pm.parName from PGBankParameter pm where pm.pgId=:pgId"); query.setParameter("pgId",
     * pgId); return query.getResultList(); }
     */

    /*
     * @Query("select pm.parValue,pm.parName from PGBankParameter pm where pm.pgId=:pgId") List<Object[]>
     * getpgBankParamList(@Param("pgId") Long pgId);
     */
	
	
	
	@Override
	public String getCsmrInfoByCsId(Long csId) {
		final Query query = createQuery("select e.csCcn from TbWtCsmrInfoEntity e where e.csIdn=:csIdn");
	    query.setParameter("csIdn", csId);
	    
	   
	    List<String> ccn=query.getResultList();
	    if(CollectionUtils.isNotEmpty(ccn)){
	    	return ccn.get(0);
	    }
	    	return null;
	}
	
	@Override
	public List<Object[]> getcreditNoteCsvDataBytxnId(Long txnId){
	    final Query query = createNativeQuery("SELECT :txnId AS txn_id, zz.fl_id a, DATE_FORMAT((SELECT DISTINCT rm_date FROM tb_receipt_mas WHERE txn_id = :txnId), '%d.%m.%Y') b, DATE_FORMAT((SELECT DISTINCT rm_date FROM tb_receipt_mas WHERE txn_id = :txnId), '%d.%m.%Y') c, '' d, des e, zz.a f, '' g, zz.acc_head h, '' i, zz.amt j, CASE WHEN zz.acc_head = 140709903 THEN 11 ELSE zz.b END k, CASE WHEN zz.acc_head = 270300604 THEN CONCAT(zz.BUSINESS_AREA, 490000) WHEN zz.acc_head = 450100111 THEN 1000130000 ELSE CONCAT(zz.BUSINESS_AREA, SUBSTR(fund_centre, - 6)) END l, CASE WHEN zz.acc_head = 450100111 THEN '00301000000' ELSE zz.ACC_HEAD2 END m, zz.BUSINESS_AREA n, CASE WHEN zz.acc_head IN (140100100 , 140110700, 140402600, 140709903, 140802000, 180809906, 240700200, 270300604, 280101400, 280101500, 280101600, 280101700, 280200200, 280200301, 280200302, 280200304) THEN (CASE WHEN zz.acc_head = 270300604 THEN CONCAT(zz.BUSINESS_AREA, 490000) ELSE CONCAT(zz.BUSINESS_AREA, SUBSTR(fund_centre, - 6)) END) WHEN zz.acc_head IN (180809906 , 140802000, 140709903, 140402600) THEN CONCAT(zz.BUSINESS_AREA, SUBSTR(fund_centre, - 6)) WHEN zz.acc_head IN (140100100 , 140110700, 140402600, 140709903, 140802000, 180809906, 240700200, 280101400, 280101500, 280101600, 280101700, 280200200, 280200301, 280200302, 280200304) THEN CONCAT(zz.BUSINESS_AREA, SUBSTR(fund_centre, - 6)) END o, '' o2, zz.des p FROM (SELECT FL_ID, '2022-06-01' dt1, '2022-06-01' dt2, 40 a, ACC_HEAD, SUM(RD_AMOUNT) amt, 40 b, fund_centre, ACC_HEAD2, BUSINESS_AREA, 'Upload from AQUA SUPER system' des FROM (SELECT (SELECT FL_ID FROM ABM_FICO_LOCATION WHERE fl_location_id = x.FIELD_ID) FL_ID, CASE WHEN (SELECT cpd_desc FROM tb_comparam_det WHERE cpd_id = y.cpd_feemode) = 'Rebate' THEN 50 ELSE (SELECT CASE WHEN (b.CPD_ID_DRCR = 4168) THEN 50 END FROM TB_AC_VOUCHERTEMPLATE_MAS a, TB_AC_VOUCHERTEMPLATE_DET b WHERE a.TEMPLATE_ID = b.TEMPLATE_ID AND a.CPD_ID_TEMPLATE_FOR = 4164 AND b.CPD_ID_PAY_MODE = y.cpd_feemode) END cr_DR, CASE WHEN (SELECT cpd_desc FROM tb_comparam_det WHERE cpd_id = y.cpd_feemode) = 'Rebate' THEN 270300604 ELSE (SELECT CASE WHEN y.cpd_feemode = 3469 THEN SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) ELSE SUBSTR(REPLACE('5510-7000000-450-10-0111-', '-', ''), 12, 9) END FROM TB_AC_VOUCHERTEMPLATE_MAS a, TB_AC_VOUCHERTEMPLATE_DET b, tb_ac_secondaryhead_master c WHERE a.TEMPLATE_ID = b.TEMPLATE_ID AND a.CPD_ID_TEMPLATE_FOR = 4164 AND b.CPD_ID_PAY_MODE = y.cpd_feemode AND b.SAC_HEAD_ID = c.SAC_HEAD_ID) END ACC_HEAD, RD_AMOUNT RD_AMOUNT, (SELECT FL_FUND_CENTER FROM ABM_FICO_LOCATION WHERE fl_location_id = x.FIELD_ID) fund_centre, CASE WHEN (SELECT cpd_desc FROM tb_comparam_det WHERE cpd_id = y.cpd_feemode) = 'Rebate' THEN 55102000000 ELSE (SELECT REPLACE(SUBSTR(ac_head_code, 1, 12), '-', '') FROM TB_AC_VOUCHERTEMPLATE_MAS a, TB_AC_VOUCHERTEMPLATE_DET b, tb_ac_secondaryhead_master c WHERE a.TEMPLATE_ID = b.TEMPLATE_ID AND a.CPD_ID_TEMPLATE_FOR = 4164 AND b.CPD_ID_PAY_MODE = y.cpd_feemode AND b.SAC_HEAD_ID = c.SAC_HEAD_ID) END ACC_HEAD2, CASE WHEN LENGTH(COALESCE(x.APM_APPLICATION_ID, 0)) > 1 THEN (SELECT (SELECT FL_BUSINESS_AREA FROM ABM_FICO_LOCATION WHERE fl_location_id = IDN_LOC_ID) FROM tb_cfc_application_mst WHERE APM_APPLICATION_ID = x.APM_APPLICATION_ID) WHEN LENGTH(COALESCE(x.APM_APPLICATION_ID, 0)) <= 1 THEN (SELECT (SELECT FL_BUSINESS_AREA FROM ABM_FICO_LOCATION WHERE fl_location_id = LOC_ID) FROM tb_wt_csmr_info WHERE cs_id = x.ADDITIONAL_REF_NO) END BUSINESS_AREA FROM tb_receipt_mas x, tb_receipt_mode y WHERE x.rm_rcptid = y.rm_rcptid AND COALESCE(RECEIPT_DEL_FLAG, 'N') = 'N' AND COALESCE(y.ISDELETED, 'N') = 'N' AND txn_id = :txnId) x WHERE FL_ID IS NOT NULL AND acc_head = 270300604 GROUP BY FL_ID , cr_DR , ACC_HEAD , fund_centre , ACC_HEAD2 , BUSINESS_AREA UNION SELECT FL_ID, '2022-06-01' dt1, '2022-06-01' dt2, 40 a, ACC_HEAD, SUM(RD_AMOUNT) amt, 40 b, fund_centre, ACC_HEAD2, BUSINESS_AREA, 'Upload from AQUA SUPER system' des FROM (SELECT (SELECT FL_ID FROM ABM_FICO_LOCATION WHERE fl_location_id = x.FIELD_ID) FL_ID, CASE WHEN (SELECT cpd_desc FROM tb_comparam_det WHERE cpd_id = y.cpd_feemode) = 'Rebate' THEN 50 ELSE (SELECT CASE WHEN (b.CPD_ID_DRCR = 4168) THEN 50 END FROM TB_AC_VOUCHERTEMPLATE_MAS a, TB_AC_VOUCHERTEMPLATE_DET b WHERE a.TEMPLATE_ID = b.TEMPLATE_ID AND a.CPD_ID_TEMPLATE_FOR = 4164 AND b.CPD_ID_PAY_MODE = y.cpd_feemode) END cr_DR, CASE WHEN (SELECT cpd_desc FROM tb_comparam_det WHERE cpd_id = y.cpd_feemode) = 'Rebate' THEN 270300604 ELSE (SELECT CASE WHEN y.cpd_feemode = 3469 THEN SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) ELSE SUBSTR(REPLACE('5510-7000000-450-10-0111-', '-', ''), 12, 9) END FROM TB_AC_VOUCHERTEMPLATE_MAS a, TB_AC_VOUCHERTEMPLATE_DET b, tb_ac_secondaryhead_master c WHERE a.TEMPLATE_ID = b.TEMPLATE_ID AND a.CPD_ID_TEMPLATE_FOR = 4164 AND b.CPD_ID_PAY_MODE = y.cpd_feemode AND b.SAC_HEAD_ID = c.SAC_HEAD_ID) END ACC_HEAD, RD_AMOUNT RD_AMOUNT, (SELECT FL_FUND_CENTER FROM ABM_FICO_LOCATION WHERE fl_location_id = x.FIELD_ID) fund_centre, CASE WHEN (SELECT cpd_desc FROM tb_comparam_det WHERE cpd_id = y.cpd_feemode) = 'Rebate' THEN 55102000000 ELSE (SELECT REPLACE(SUBSTR(ac_head_code, 1, 12), '-', '') FROM TB_AC_VOUCHERTEMPLATE_MAS a, TB_AC_VOUCHERTEMPLATE_DET b, tb_ac_secondaryhead_master c WHERE a.TEMPLATE_ID = b.TEMPLATE_ID AND a.CPD_ID_TEMPLATE_FOR = 4164 AND b.CPD_ID_PAY_MODE = y.cpd_feemode AND b.SAC_HEAD_ID = c.SAC_HEAD_ID) END ACC_HEAD2, (SELECT FL_BUSINESS_AREA FROM ABM_FICO_LOCATION WHERE fl_location_id = x.FIELD_ID) BUSINESS_AREA FROM tb_receipt_mas x, tb_receipt_mode y WHERE x.rm_rcptid = y.rm_rcptid AND COALESCE(RECEIPT_DEL_FLAG, 'N') = 'N' AND COALESCE(y.ISDELETED, 'N') = 'N' AND txn_id = :txnId) x WHERE FL_ID IS NOT NULL AND acc_head <> 270300604 GROUP BY FL_ID , cr_DR , ACC_HEAD , fund_centre , ACC_HEAD2 , BUSINESS_AREA UNION SELECT FL_ID, '2022-06-01' dt1, '2022-06-01' dt2, cr_DR, ACC_HEAD, SUM(RF_FEEAMOUNT) RF_FEEAMOUNT, 40, CASE WHEN acc_head IN (140110700 , 340800904, 140809953, 140409917, 140100100) THEN CONCAT(1000, SUBSTR(fund_centre, - 6)) ELSE fund_centre END fund_centre, ACC_HEAD2, CASE WHEN acc_head IN (140110700 , 340800904, 140809953, 140409917, 140100100) THEN 1000 ELSE BUSINESS_AREA END BUSINESS_AREA, 'Upload from AQUA SUPER system' des FROM (SELECT z.FL_ID, z.cr_DR, z.ACC_HEAD, z.RF_FEEAMOUNT, z.fund_centre, z.ACC_HEAD2, CASE WHEN (SELECT FL_BUSINESS_AREA FROM ABM_FICO_LOCATION WHERE fl_location_id = z.loc_id) IS NOT NULL THEN (SELECT FL_BUSINESS_AREA FROM ABM_FICO_LOCATION WHERE fl_location_id = z.loc_id) ELSE BUSINESS_AREA END BUSINESS_AREA FROM (SELECT (SELECT FL_ID FROM ABM_FICO_LOCATION WHERE fl_location_id = x.FIELD_ID) FL_ID, 50 cr_DR, (CASE WHEN y.TAX_ID = 30 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 87) WHEN y.TAX_ID = 8 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 14) WHEN y.TAX_ID = 9 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 15) WHEN y.TAX_ID = 10 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 16) WHEN y.TAX_ID = 11 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 17) WHEN y.TAX_ID = 12 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 18) WHEN y.TAX_ID = 13 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 19) WHEN y.TAX_ID = 14 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 20) WHEN y.TAX_ID = 15 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 21) WHEN y.TAX_ID = 16 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 22) WHEN y.TAX_ID = 17 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 23) WHEN y.TAX_ID = 18 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 24) WHEN y.TAX_ID = 19 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 25) WHEN y.TAX_ID = 20 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 26) WHEN y.TAX_ID = 21 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 27) WHEN y.TAX_ID = 22 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 28) WHEN y.TAX_ID = 23 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 29) WHEN y.TAX_ID = 24 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 30) WHEN y.TAX_ID = 25 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 31) WHEN y.TAX_ID = 26 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 32) WHEN y.TAX_ID = 27 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 33) WHEN y.TAX_ID = 28 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 34) WHEN y.TAX_ID = 29 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 35) WHEN y.TAX_ID = 31 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 37) WHEN y.TAX_ID = 33 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 38) WHEN y.TAX_ID = 34 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 42) WHEN y.TAX_ID = 37 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 43) WHEN y.TAX_ID = 38 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 44) WHEN y.TAX_ID = 39 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 45) WHEN y.TAX_ID = 40 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 46) WHEN y.TAX_ID = 41 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 47) WHEN y.TAX_ID = 42 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 48) WHEN y.TAX_ID = 43 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 49) WHEN y.TAX_ID = 44 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 50) WHEN y.TAX_ID = 45 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 51) WHEN y.TAX_ID = 46 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 52) WHEN y.TAX_ID = 47 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 53) WHEN y.TAX_ID = 48 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 54) WHEN y.TAX_ID = 49 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 55) WHEN y.TAX_ID = 50 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 56) WHEN y.TAX_ID = 51 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 57) WHEN y.TAX_ID = 52 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 58) WHEN y.TAX_ID = 53 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 59) WHEN y.TAX_ID = 54 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 60) WHEN y.TAX_ID = 55 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 61) WHEN y.TAX_ID = 36 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 67) WHEN y.TAX_ID = 60 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 68) WHEN y.TAX_ID = 61 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 69) WHEN y.TAX_ID = 62 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 70) WHEN y.TAX_ID = 63 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 71) WHEN y.TAX_ID = 64 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 72) WHEN y.TAX_ID = 65 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 73) WHEN y.TAX_ID = 66 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 74) WHEN y.TAX_ID = 67 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 75) WHEN y.TAX_ID = 68 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 76) WHEN y.TAX_ID = 69 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 77) WHEN y.TAX_ID = 70 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 78) WHEN y.TAX_ID = 71 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 79) WHEN y.TAX_ID = 72 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 39) WHEN y.TAX_ID = 73 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 40) WHEN y.TAX_ID = 97 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 91) WHEN y.TAX_ID = 35 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 62) WHEN y.TAX_ID = 87 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 62) WHEN y.TAX_ID IN (83 , 86) THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 90) WHEN y.TAX_ID = 75 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 10) WHEN y.TAX_ID = 5 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 11) WHEN y.TAX_ID = 95 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 92) WHEN y.TAX_ID = 90 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 92) WHEN y.TAX_ID = 97 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 91) WHEN y.TAX_ID = 6 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 12) WHEN y.TAX_ID = 32 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 41) WHEN y.TAX_ID = 85 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 89) WHEN y.TAX_ID = 74 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 9) WHEN y.TAX_ID = 88 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 94) WHEN y.TAX_ID = 89 THEN (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 95) WHEN y.TAX_ID = 94 THEN (140110700) ELSE (SELECT SUBSTR(REPLACE(ac_head_code, '-', ''), 12, 9) FROM tb_ac_secondaryhead_master WHERE sac_head_id = 80) END) ACC_HEAD, SUM(RF_FEEAMOUNT) RF_FEEAMOUNT, (SELECT FL_FUND_CENTER FROM ABM_FICO_LOCATION WHERE fl_location_id = x.FIELD_ID) fund_centre, (SELECT REPLACE(SUBSTR(ac_head_code, 1, 12), '-', '') FROM tb_ac_secondaryhead_master WHERE sac_head_id = 87) ACC_HEAD2, (SELECT FL_BUSINESS_AREA FROM ABM_FICO_LOCATION WHERE fl_location_id = x.FIELD_ID) BUSINESS_AREA, CASE WHEN LENGTH(COALESCE(x.APM_APPLICATION_ID, 0)) > 1 THEN (SELECT IDN_LOC_ID FROM tb_cfc_application_mst WHERE APM_APPLICATION_ID = x.APM_APPLICATION_ID) WHEN LENGTH(COALESCE(x.APM_APPLICATION_ID, 0)) <= 1 THEN (SELECT LOC_ID FROM tb_wt_csmr_info WHERE cs_id = x.ADDITIONAL_REF_NO) END loc_id FROM tb_receipt_mas x, tb_receipt_det y WHERE x.rm_rcptid = y.rm_rcptid AND COALESCE(RECEIPT_DEL_FLAG, 'N') = 'N' AND txn_id = :txnId GROUP BY TAX_ID , FIELD_ID , SUPP_BILL_ID , BILLDET_ID , ADDITIONAL_REF_NO , x.APM_APPLICATION_ID) z WHERE z.FL_ID IS NOT NULL) x GROUP BY FL_ID , cr_DR , ACC_HEAD , fund_centre , ACC_HEAD2 , BUSINESS_AREA) zz ");                      
	    query.setParameter("txnId", txnId);
	    List<Object[]> dtoList=query.getResultList();
            return dtoList;
	}

}
