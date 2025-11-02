package com.abm.mainet.water.dao;

import java.util.Date;
import java.util.List;

import javax.persistence.Query;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import com.abm.mainet.common.dao.AbstractDAO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.acccount.domain.TbSrcptModesDetEntity;
import com.abm.mainet.water.domain.TbWaterCutOffEntity;
import com.abm.mainet.water.domain.TbWtOldBillReceiptEntity;
import com.abm.mainet.water.domain.TbWtOldBillReceiptModeEntity;
import com.abm.mainet.water.domain.TbWtOldCcnMasterEntity;
import com.abm.mainet.water.domain.TbWtPriorBillUpdate;
import com.abm.mainet.water.domain.TbWtPriorbill;

@Primary @Repository
public class PriorTo2001BillEditDetailRepositoryImpl extends AbstractDAO<TbWtOldCcnMasterEntity>
        implements PriorTo2001BillEditDetailRepository {

    private static final Logger log = Logger.getLogger(PriorTo2001BillEditDetailRepositoryImpl.class);

    // Change query for bill is not paid and not deleted
    // search connection based on location-03-06-19-manish chaurasiya
    @Override
    public Object[] getCcnDetailByCcnNumber(String csCcn, Long locId) {
        List<Object[]> result = null;
        Object[] rs = null;
        /* changes in query for finding address of ccn */
        final Query query = createNativeQuery(
                "SELECT A.OLD_CCN_STATUS, A.OLD_CCN_BINDER, A.OLD_CCN_FOLIO,A.OLD_SAC_NO, A.OLD_CCN_NAME,A.OLD_CCN_CUT_DATE,A.OLD_SEC_ID, B.OLDBINDERNO,B.OLDFOLIONO,B.AUDITNUMBER, B.AUDITDATE,C.CS_OLD_ADDRESS_LINE1, C.CS_OLD_ADDRESS_LINE2,C.CS_OLD_ADDRESS_LINE3,C.CS_OLD_ADDRESS_LINE4,A.OLD_CCN_NUMBER\r\n"
                        + "FROM tb_wt_old_ccn_master A, tb_wt_priorbill B, TB_WT_OLD_CSMR_ADD C\r\n"
                        + "WHERE A.OLD_CCN_NUMBER =:csCcn AND A.OLD_CCN_LOCATION in (select p.LOC_ID from TB_LOCATION_MAS p where (p.LOC_UNDER_LOCATION in\r\n"
                        +
                        " (select q.LOC_ID from TB_LOCATION_MAS q where (q.LOC_UNDER_LOCATION=:locId or q.LOC_ID=:locId)) or p.LOC_ID in\r\n"
                        +
                        " (select r.LOC_ID from TB_LOCATION_MAS r where (r.LOC_UNDER_LOCATION=:locId or r.LOC_ID=:locId)))\r\n" +
                        "and upper(p.loc_name_reg) not like '%Zone%') AND A.OLD_CCN_NUMBER = B.CCN_NUMBER AND A.OLD_CCN_ID = C.CS_OLD_ID AND B.ISBILLPAID=\"N\" AND B.ISDELETED =\"N\" ORDER BY B.CREATED_DATE DESC LIMIT 1\r\n"
                        + "");
        query.setParameter("csCcn", csCcn);
        query.setParameter("locId", locId);
        try {
            result = query.getResultList();
            if ((result != null) && !result.isEmpty()) {
                rs = result.get(0);
            }
        } catch (final Exception e) {
            log.error("Exception in Old Connection Details:" + csCcn + " " + e);
            throw new FrameworkException("Exception in Old Connection Details:", e);
        }
        return rs;
    }

    // ccnstatus is missing in query so..added
    // Change query for bill is not paid and not deleted
    // search connection based on location-03-06-19-manish chaurasiya
    @Override
    public Object[] getccnDataFromCsmrInfoByCcnNumber(String csCcn, Long locId) {
        List<Object[]> result = null;
        Object[] rs = null;
        final Query query = createNativeQuery(
                "SELECT A.CS_CCNSTATUS, A.CS_COD_DWZID2,A.CS_COD_DWZID3, A.PM_PROP_NO,A.CS_NAME, A.CS_SEC_ID,B.OLDBINDERNO,B.OLDFOLIONO,B.AUDITNUMBER,B.AUDITDATE,C.CS_ADDRESS_LINE1,C.CS_ADDRESS_LINE2,C.CS_ADDRESS_LINE3,C.CS_ADDRESS_LINE4,A.cs_ccn,A.CS_ID\r\n"
                        + "FROM  tb_wt_Csmr_info A,tb_wt_priorbill B,TB_WT_CSMR_ADD C \r\n"
                        + "where A.cs_ccn=:csCcn AND A.LOC_ID in (select p.LOC_ID from TB_LOCATION_MAS p where (p.LOC_UNDER_LOCATION in\r\n"
                        +
                        " (select q.LOC_ID from TB_LOCATION_MAS q where (q.LOC_UNDER_LOCATION=:locId or q.LOC_ID=:locId)) or p.LOC_ID in\r\n"
                        +
                        " (select r.LOC_ID from TB_LOCATION_MAS r where (r.LOC_UNDER_LOCATION=:locId or r.LOC_ID=:locId)))\r\n" +
                        "and upper(p.loc_name_reg) not like '%Zone%')  AND A.cs_ccn=B.CCN_NUMBER AND A.CS_ID=C.CS_ID AND B.ISBILLPAID =\"N\" AND B.ISDELETED =\"N\" ORDER BY B.CREATED_DATE DESC LIMIT 1");
        query.setParameter("csCcn", csCcn);
        query.setParameter("locId", locId);
        try {
            result = query.getResultList();
            if ((result != null) && !result.isEmpty()) {
                rs = result.get(0);
            }
        } catch (final Exception e) {
            throw new FrameworkException("Exception In Searching Csmr Info In:" + csCcn, e);
        }
        return rs;
    }

    @Override
    public List<Object[]> fetchPriorTo2001BillDetailsByCsCcn(String csCcn) {
        List<Object[]> result = null;
        final Query query = createNativeQuery(
                "select period,water_charges,sewerage_charges,meter_rent,additional_charge,demand_register,PRIORBILL_ID from tb_wt_priorbill WHERE ccn_number=:csCcn and ISBILLPAID ='N' and ISDELETED='N' and (PAIDAMOUNT IN ('0') or PAIDAMOUNT is null)  order by period asc");
        query.setParameter("csCcn", csCcn);
        query.setMaxResults(1000);
        try {
            result = query.getResultList();
        } catch (final Exception e) {
            log.error("Exception in Serching  Prior 2001 Bill Details In Connection:" + csCcn, e);
            throw new FrameworkException("Exception in Serching  Prior 2001 Bill Details In Connection:", e);
        }
        return result;
    }

    // groupref is added
    @Override
    public List<Object[]> fetchUpdatedPriorTo2001BillDetailsByCsCcn(String csCcn, Long groupRef) {
        List<Object[]> result = null;
        final Query query = createNativeQuery(
                "select period,water_charges,sewerage_charges,meter_rent,additional_charge,demand_register,PRIORBILL_ID,PRIORBILL_UPDATE_ID,CCN_NUMBER,APROVAL_FLAG,APPROVAL_REMARKS,AC_REMARKS,ISDELETED from tb_wt_priorbill_update WHERE ccn_number=:csCcn and GROUP_REFF=:groupRef and APROVAL_FLAG=\"P\" order by period asc ");
        query.setParameter("csCcn", csCcn);
        query.setParameter("groupRef", groupRef);
        query.setMaxResults(1000);
        try {
            result = query.getResultList();
        } catch (final Exception e) {
            log.error("Exception in Serching  Update Prior 2001 Bill Details In Connection:" + csCcn, e);
            throw new FrameworkException("Exception in Serching  Update Prior 2001 Bill Details In Connection:", e);
        }
        return result;
    }

    @Override
    public void save2001OldbillUpdateDetail(TbWtPriorBillUpdate billEntity) {
        entityManager.persist(billEntity);
    }

    @Override
    public void updatePriorBillUpdateDetail(TbWtPriorbill billEntity) {
        try {
            final Query query = createQuery(
                    "UPDATE TbWtPriorbill t set t.waterCharges=?,t.sewerageCharges=? ,t.meterRent=?,t.additionalCharge=?,t.totalAmount=? WHERE t.priorbillId = ?");
            query.setParameter(1, billEntity.getWaterCharges());
            query.setParameter(2, billEntity.getSewerageCharges());
            query.setParameter(3, billEntity.getMeterRent());
            query.setParameter(4, billEntity.getAdditionalCharge());
            query.setParameter(5, billEntity.getTotalAmount());
            query.setParameter(6, billEntity.getPriorbillId());
            query.executeUpdate();
        } catch (final Exception e) {
            log.error("Error In Updating TbWtPriorbill Details" + e);
            throw new FrameworkException("Error In Updating TbWtPriorbill Details:", e);
        }

    }

    @Override
    public void updatePriorBillEditUpdateDetail(TbWtPriorBillUpdate billEntityEdit) {
        try {
            final Query query = createQuery(
                    "UPDATE TbWtPriorBillUpdate t set t.aprvFlag=?,t.aprvDate=?,t.aprvBy=? ,t.rejectDate=?,t.rejectedBy=?,t.aprvRemarks=? WHERE t.priorBillUpdateId = ?");
            query.setParameter(1, billEntityEdit.getAprvFlag());
            query.setParameter(2, billEntityEdit.getAprvDate());
            query.setParameter(3, billEntityEdit.getAprvBy());
            query.setParameter(4, billEntityEdit.getRejectDate());
            query.setParameter(5, billEntityEdit.getRejectedBy());
            query.setParameter(6, billEntityEdit.getAprvRemarks());
            query.setParameter(7, billEntityEdit.getPriorBillUpdateId());
            query.executeUpdate();
        } catch (final Exception e) {
            log.error("Error In Updating TbWtPriorBillUpdate Edit Details" + e);
            throw new FrameworkException("Error In Updating TbWtPriorBillUpdate Edit Details", e);
        }

    }

    @Override
    public List<Object[]> fetchPriorTo2001BillDetailsBillId(List<Long> billId) {
        List<Object[]> result = null;
        final Query query = createNativeQuery(
                "select period,water_charges,sewerage_charges,meter_rent,additional_charge,demand_register,PRIORBILL_ID,PRIORBILL_UPDATE_ID,CCN_NUMBER,APROVAL_FLAG from tb_wt_priorbill_update WHERE PRIORBILL_ID=:billId and APROVAL_FLAG=\"P\"");
        query.setParameter("PRIORBILL_ID", billId);
        query.setMaxResults(1000);
        try {
            result = query.getResultList();
        } catch (final Exception e) {
            log.error("Exception in Serching  Update Prior 2001 Bill Details In Connection:" + e);
            throw new FrameworkException("Exception in Serching  Update Prior 2001 Bill Details In Connection:", e);
        }
        return result;
    }

    // fetching aprv status of bill
    @Override
    public Object getBillAprvStatus(String csCcn, String aprvFlag) {
        Object results = null;
        String sqlString = "select APROVAL_FLAG from tb_wt_priorbill_update where APROVAL_FLAG=:aprvFlag and ccn_number=:csCcn and  PRIORBILL_ID not in ('0') limit 1";
        final Query query = createNativeQuery(sqlString);
        query.setParameter("csCcn", csCcn);
        query.setParameter("aprvFlag", aprvFlag);
        try {
            results = query.getSingleResult();
        } catch (final Exception e) {
            log.error("Exception in Serching  Bill Aprv Status In Connection:" + csCcn, e);
            /* throw new FrameworkException("Exception in Serching  Bill Aprv Status In Connection:", e); */
        }
        return results;
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<TbWtOldBillReceiptEntity> fetchChequePaymentDataForPrior(final List<Long> chequeId,
            final long orgid, final Long deptId, final Date fromDate, final Date toDate, final String receiptNo,
            final Long chequeNo,final Long locId) {

        final StringBuilder qlString1 = new StringBuilder(
                "select s from  TbWtOldBillReceiptEntity s where s.createdAt=:locId and  "
                        + "  s.receiptId in (select mode.receiptId.receiptId from TbWtOldBillReceiptModeEntity mode where mode.orgId=:orgId and  mode.cpdFeemode"
                        + " in (:cpdFeemode) and mode.rdSrChkDis is null and mode.receiptId.receiptId in (select d.oldRcptId.receiptId from TbWtOldReceiptDetEntity d "
                        + " where d.orgId=:orgId) ");

        if (chequeNo != null) {
            qlString1.append(" and mode.rdChequeddno=:rdChequeddno ");
        }
        qlString1.append(")");

        if ((fromDate != null) && (toDate != null)) {
            qlString1.append(" and s.receiptDate between :fromDate and :todate ");
        }

        if (!StringUtils.isEmpty(receiptNo)) {
            qlString1.append(" and s.receiptCode=:rmRcptno ");
        }
        qlString1.append(" order by s.receiptCode desc ");

        final Query query = entityManager.createQuery(qlString1.toString());
        query.setParameter("cpdFeemode", chequeId);
        query.setParameter("orgId", orgid);
        query.setParameter("locId", locId);
        // query.setParameter("dpDeptId", deptId);

        if ((fromDate != null) && (toDate != null)) {
            query.setParameter("fromDate", fromDate);
            query.setParameter("todate",
                    toDate);
        }

        if (!StringUtils.isEmpty(receiptNo)) {
            query.setParameter("rmRcptno", receiptNo);
        }
        if (chequeNo != null) {
            query.setParameter("rdChequeddno", chequeNo.toString());
        }
        final List<TbWtOldBillReceiptEntity> result = query.getResultList();
        return result;
    }

	@Override
	public List<TbWtPriorBillUpdate> fetchPendingPriorTo2001BillDetailsByCsCcn(String csCcn, Long groupRef) {
		final Query query = entityManager
				.createQuery("SELECT m FROM TbWtPriorBillUpdate m WHERE m.ccnNumber =:csCcn and m.priorbillId='0' and m.groupReff=:groupRef order by m.priorBillUpdateId DESC");
		query.setParameter("csCcn", csCcn);
		query.setParameter("groupRef", groupRef);
		List<TbWtPriorBillUpdate> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return result;
		} else {
			return null;
		}
	}

	@Override
	public Object getBillEntryAprvStatus(String csCcn, String aprvFlag) {
		 Object results = null;
	        String sqlString = "select APROVAL_FLAG from tb_wt_priorbill_update where APROVAL_FLAG=:aprvFlag and ccn_number=:csCcn and  PRIORBILL_ID in ('0') limit 1";
	        final Query query = createNativeQuery(sqlString);
	        query.setParameter("csCcn", csCcn);
	        query.setParameter("aprvFlag", aprvFlag);
	        try {
	            results = query.getSingleResult();
	        } catch (final Exception e) {
	            log.error("getBillEntryAprvStatus() = Bill Aprv Status is not found for the Connection==" + csCcn);
	        }
	        return results;
	}

	 @SuppressWarnings("unchecked")
	    @Override
	    public List<TbWtOldBillReceiptEntity> fetchChequePaymentDataForPriorForEdit(final List<Long> chequeId,
	            final long orgid, final Long deptId, final Date fromDate, final Date toDate, final String receiptNo,
	            final Long chequeNo,final Long locId) {

	        final StringBuilder qlString1 = new StringBuilder(
	                "select s from  TbWtOldBillReceiptEntity s where s.createdAt=:locId and  "
	                        + "  s.receiptId in (select mode.receiptId.receiptId from TbWtOldBillReceiptModeEntity mode where mode.orgId=:orgId and  mode.cpdFeemode"
	                        + " in (:cpdFeemode) and mode.rdSrChkDis is not null and mode.receiptId.receiptId in (select d.oldRcptId.receiptId from TbWtOldReceiptDetEntity d "
	                        + " where d.orgId=:orgId) ");

	        if (chequeNo != null) {
	            qlString1.append(" and mode.rdChequeddno=:rdChequeddno ");
	        }
	        qlString1.append(")");

	        if ((fromDate != null) && (toDate != null)) {
	            qlString1.append(" and s.receiptDate between :fromDate and :todate ");
	        }

	        if (!StringUtils.isEmpty(receiptNo)) {
	            qlString1.append(" and s.receiptCode=:rmRcptno ");
	        }
	        qlString1.append(" order by s.receiptCode desc ");

	        final Query query = entityManager.createQuery(qlString1.toString());
	        query.setParameter("cpdFeemode", chequeId);
	        query.setParameter("orgId", orgid);
	        query.setParameter("locId", locId);
	        // query.setParameter("dpDeptId", deptId);

	        if ((fromDate != null) && (toDate != null)) {
	            query.setParameter("fromDate", fromDate);
	            query.setParameter("todate",
	                    toDate);
	        }

	        if (!StringUtils.isEmpty(receiptNo)) {
	            query.setParameter("rmRcptno", receiptNo);
	        }
	        if (chequeNo != null) {
	            query.setParameter("rdChequeddno", chequeNo.toString());
	        }
	        final List<TbWtOldBillReceiptEntity> result = query.getResultList();
	        return result;
	    }
	 
	        @Override
	        public TbWtOldBillReceiptModeEntity fetchOldReceiptModeFeeDetails(final Long rdModesid, final Long orgId) {
	            final Query query = entityManager
	                    .createQuery("select m from TbWtOldBillReceiptModeEntity m where m.rdModesid=:rdModesid and m.orgId=:orgId ");
	            query.setParameter("rdModesid", rdModesid);
	            query.setParameter("orgId", orgId);
	            final TbWtOldBillReceiptModeEntity result = (TbWtOldBillReceiptModeEntity) query.getSingleResult();
	            return result;
	        }
	        
	        @Override
	        public void updateOldReceiptModeDetails(TbWtOldBillReceiptModeEntity tbWtOldBillReceiptModeEntity) {
	        	 try {
		                final Query query = createQuery(
		                        "UPDATE TbWtOldBillReceiptModeEntity t set t.rdSrChkDate=?,t.rd_dishonor_remark=? WHERE t.rdModesid =? ");
		                query.setParameter(1, tbWtOldBillReceiptModeEntity.getRdSrChkDate());
		                query.setParameter(2, tbWtOldBillReceiptModeEntity.getRd_dishonor_remark());
		                query.setParameter(3, tbWtOldBillReceiptModeEntity.getRdModesid());
		                query.executeUpdate();
		            } catch (final Exception e) {
		                log.error("Error In Updating TbWtPriorbill Details" + e);
		                throw new FrameworkException("Error In Updating TbWtPriorbill Details:", e);
		            }
	        }
	        
	       
}
