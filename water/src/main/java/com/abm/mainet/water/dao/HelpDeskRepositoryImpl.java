package com.abm.mainet.water.dao;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.apache.log4j.Logger;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dao.AbstractDAO;
import com.abm.mainet.common.domain.LocationMasEntity;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.domain.TbTaxMasEntity;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.payment.entity.PGBankDetail;
import com.abm.mainet.common.integration.report.utility.ReportUtility;
import com.abm.mainet.water.constant.QueryConstants;
import com.abm.mainet.water.domain.MeterReadingEntity;
import com.abm.mainet.water.domain.OldCcnAddressEntity;
import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.domain.TbWaterCutOffEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.TbWtOldCcnMasterEntity;

import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;

@Repository
public class HelpDeskRepositoryImpl extends AbstractDAO<TbWtCsmrInfoEntity> implements HelpDeskRepository {

	private static final Logger log = Logger.getLogger(HelpDeskRepositoryImpl.class);

	@Override
	public TbWtCsmrInfoEntity fetchConnectionDetailsByConnNo(String csCcn, Long orgid) {

		final Query query = createQuery("SELECT c FROM TbWtCsmrInfoEntity c WHERE c.csCcn=? and c.orgId=?");
		query.setParameter(1, csCcn);
		query.setParameter(2, orgid);
		List<TbWtCsmrInfoEntity> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		} else {
			return null;
		}
	}

	@Override
	public String fetchLocNameByLocId(Long locId) {
		String resultList = null;
		final Query query = createQuery("select p.locNameEng from LocationMasEntity p WHERE p.locId=?1");
		query.setParameter(1, locId);
		try {
			resultList = query.getSingleResult().toString();
		} catch (final Exception e) {
			log.error("Exception in Serching location Name with  loc id:" + locId, e);
			/*throw new FrameworkException("Exception in Serching location Name with  loc id:", e);*/
		}
		return resultList;
	}

	@Override
	public TbMeterMasEntity getMeterDetails(Long meterId, Long orgId) {

		final Query query = createQuery("SELECT m FROM TbMeterMasEntity m WHERE m.mmMtnid =?1 AND m.orgid=?2");
		query.setParameter(1, meterId);
		query.setParameter(2, orgId);
		List<TbMeterMasEntity> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		} else {
			return null;
		}
	}

	@Override
	public Long fetchMeterIdByConnNo(String csCcn, Long orgid) {
		Long meterid = 0l;
		final Query query = createQuery(
				"SELECT m.csMeterId FROM TbWtCsmrInfoEntity m WHERE m.csCcn =?1 AND m.orgId=?2");
		query.setParameter(1, csCcn);
		query.setParameter(2, orgid);
		try {
			String resultList = query.getSingleResult().toString();
			meterid = Long.parseLong(resultList);
		} catch (final Exception e) {
			log.error("Exception in Serching meter id with connection number:" + csCcn, e);
			/*throw new FrameworkException("Exception in Serching meter id with connection number:", e);*/
		}
		return meterid;
	}

	/*Changes In Query-Duplicate Meter Reading Shown With Same Cycle And Financial Year*/
	/*Defect-#13375-- 03-06-2019-Manish Chaurasiya*/
	@Override
	public List<Object[]> fetchMeterReadingDetailsByCsIdn(Long csIdn, Long orgid) {
		List<Object[]> result = null;
		final Query query = createNativeQuery("SELECT c.CYCLE_DISPLAYAS,b.FA_FROMDATE, b.FA_TODATE,a.CMR_CCN_ID,a.CMR_CONSUMPTION,a.CMR_CPD_MTRSTATUS,a.CMR_CPD_GAP,a.CMR_LST_RDG, a.CMR_LST_RDG_DATE,a.CMR_PREV_RDG, a.CMR_PREV_RDG_DATE,a.EXTRA_CONSUMPTION,a.CMR_NOOFDAYS,d.BM_BILL_CONSUMPTION,d.BILL_CONSUMPTION_BILLED\r\n" + 
				"FROM TB_WT_METER_READING a,TB_FINANCIALYEAR b,ABM_CYCLE_MASTER c,TB_WT_BILL_MAS d WHERE a.CMR_CCN_ID =:csIdn And a.ORGID=:orgid\r\n" + 
				"And d.BM_BILL_TYPE=10 And d.ISDELETED=\"N\" AND a.ISDELETED=\"N\" AND d.CS_ID = a.CMR_CCN_ID AND a.CMR_FY_ID = b.FA_YEARID AND a.CMR_CYCLE_ID = c.CYCLE_ID AND b.FA_YEARID = d.BM_YEAR AND a.cmr_cycle_id = d.BM_CYCLE_ID\r\n" + 
				"ORDER BY b.FA_FROMDATE DESC, c.CYCLE_MON_ORDER DESC");
		query.setParameter("csIdn", csIdn.toString());
		query.setParameter("orgid", orgid);
		query.setMaxResults(500);
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			log.error("Exception in Serching  Meter Reading In Connection:" + csIdn, e);
			throw new FrameworkException("Exception in Serching  Meter Reading In Connection:", e);
		}

		return result;

	}

	@Override
	public Long fetchCsIdByConnNo(String csCcn, Long orgid) {
		Long csidn = 0l;
		final Query query = createQuery("SELECT c.csIdn FROM TbWtCsmrInfoEntity c WHERE c.csCcn=? and c.orgId=?");
		query.setParameter(1, csCcn);
		query.setParameter(2, orgid);
		try {
			String resultList = query.getSingleResult().toString();
			csidn = Long.parseLong(resultList);
		} catch (final Exception e) {
			log.error("Exception in Serching CS_IDN with connection number:" + csCcn, e);
			/*throw new FrameworkException("Exception in Serching CS_IDN with connection number::", e);*/
		}
		return csidn;
	}

	/*Additional Charges Column Change From bmToatlInt To bmTotalCumIntArrears*/
	/* 29-05-19-Manish Chaurasiya */
	// need to add after migration ---bmTotalCumIntArrears
//arrearInterest added
	//11-06-2019----#12836--negative amount and total amount problem solved..
	//18-06-2019---change query because cr and dr display without approval and rd_adjustment replace to ABM_ADJUSTMENT_TOTAL
	//07-01-2021---Enhancement #104191 Bill Adjustment Flag against the Security Deposit added
	@Override
	public List<Object[]> fetchBillDetailsByCsIdn(Long csIdn, Long orgid) {
		List<Object[]> result = null;
		String q="SELECT A.BM_NO, A.BM_BILLDT,A.BM_TOTAL_AMOUNT,\r\n" + 
				"				A.BM_TOTAL_AMOUNT + A.ARREAR_INTEREST+A.surcharge,\r\n" + 
				"				A.BM_DUEDATE,\r\n" + 
				"				A.BM_BILL_DISPUTE,\r\n" + 
				"				CASE WHEN (SELECT count(BM_BILL_APPROVED) FROM TB_WT_BILL_MAS WHERE BILL_PARENT_BILL_ID = a.BM_IDNO)<1 THEN BM_BILL_STAT\r\n" + 
				"				WHEN 'Y' in (SELECT BM_BILL_APPROVED FROM TB_WT_BILL_MAS WHERE BILL_PARENT_BILL_ID = a.BM_IDNO) THEN BM_BILL_STAT\r\n" +
				"				WHEN 'P' in (SELECT BM_BILL_APPROVED FROM TB_WT_BILL_MAS WHERE BILL_PARENT_BILL_ID = a.BM_IDNO) THEN BM_BILL_STAT\r\n" +
				"				ELSE NULL END BM_BILL_STAT, A.ARREAR_INTEREST,A.BM_TOTAL_OUTSTANDING,\r\n" + 
				"				A.BILL_ADJ_AMT,\r\n" + 
				"				D.ABM_ADJUSTMENT_TOTAL,\r\n" + 
				"				C.CYCLE_DISPLAYAS,B.FA_FROMDATE,\r\n" + 
				"				B.FA_TODATE,\r\n" + 
				"				A.BM_BILL_PRINT,\r\n" + 
				"				A.BM_IDNO,\r\n" + 
				"				A.BM_TOTAL_AMOUNT + A.ARREAR_INTEREST + A.surcharge - A.BM_TOTAL_OUTSTANDING,\r\n" + 
				"				A.BALANCE_ARREAR_INTEREST,\r\n" + 
				"				A.BM_BILL_ABHAY_YOJNA,\r\n" + 
				"				A.surcharge, CASE WHEN (D.ABM_ADJUSTMENT_TOTAL is NULL) THEN 'N' ELSE (COALESCE((select 'A' from tb_wt_refund_deposite_mst b where \r\n" + 
				"				 b.REF_DEP_SR_ID=D.ABM_ADJUSTMENT_RD_SR_ID and b.REF_DEP_ACCOUNT_CODE in (22,25,30) and b.REF_DEP_CCN_ID=A.CS_ID LIMIT 1),'N')) \r\n" + 
				"				 END adjustmetn_flag ,\r\n" + 
				"                 A.IS_CHARGE_BACK\r\n" + 
				"				FROM  TB_WT_BILL_MAS A\r\n" + 
				"				LEFT JOIN TB_WT_REFUND_DEPOSIT_ADJUSTMENT D\r\n" + 
				"				ON A.BM_IDNO = D.ABM_ADJUSTMENT_BILL_ID\r\n" + 
				"				JOIN TB_FINANCIALYEAR B ON A.BM_YEAR = B.FA_YEARID\r\n" + 
				"				JOIN ABM_CYCLE_MASTER C ON A.BM_CYCLE_ID = C.CYCLE_ID\r\n" + 
				"				WHERE     A.isDeleted = 'N'\r\n" + 
				"				AND A.CS_ID =:csIdn\r\n" + 
				"				AND A.ORGID =:orgid\r\n" + 
				"				AND (A.BM_BILL_APPROVED = 'Y' or A.BM_BILL_APPROVED ='P')\r\n" + 
				"				AND A.ISDELETED = 'N'\r\n" + 
				"				ORDER BY A.BM_BILLDT DESC, A.BM_IDNO DESC\r\n" + 
				"				LIMIT 500";
		final Query query=createNativeQuery(q);
		query.setParameter("csIdn", csIdn);
		query.setParameter("orgid", orgid);
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			log.error("Exception in Serching  Bill Details In Connection:" + csIdn, e);
			throw new FrameworkException("Exception in Serching  Bill Details In Connection:", e);
		}
		return result;
	}
	@Override
	public List<Object[]> fetchReceiptDetailsApplicationNumber(Long csIdn, Long orgid) {
		List<Object[]> result = null;
		final Query query = createNativeQuery("SELECT * FROM (\r\n" + 
				"\r\n" + 
				"SELECT DISTINCT a.RM_RCPTNO,a.RM_DATE,a.RM_AMOUNT,c.BM_NO,c.BM_BILLDT,c.BM_TOTAL_AMOUNT + c.ARREAR_INTEREST + c.surcharge,a.rm_rcptid,a.REBATE,d.RD_SR_CHK_DIS\r\n" + 
				"\r\n" + 
				"FROM tb_receipt_mas a,tb_receipt_det b,tb_wt_bill_mas c,tb_receipt_mode d\r\n" + 
				"\r\n" + 
				"WHERE a.rm_rcptid = b.RM_RCPTID AND b.BM_IDNO = c.BM_IDNO AND a.RM_RCPTID = d.RM_RCPTID AND\r\n" + 
				"\r\n" + 
				"a.ADDITIONAL_REF_NO = :csIdns AND a.ORGID =:orgid AND coalesce(a.RECEIPT_DEL_FLAG,'N')='N'\r\n" + 
				"\r\n" + 
				"union\r\n" + 
				"\r\n" + 
				"select a.RM_RCPTNO,a.RM_DATE,a.RM_AMOUNT,null,null,null,null,null,null from tb_receipt_mas a\r\n" + 
				"\r\n" + 
				"where ADDITIONAL_REF_NO = :csIdns AND a.ORGID =:orgid AND coalesce(a.RECEIPT_DEL_FLAG,'N')='N' and RM_DATE<'2006-12-31'\r\n" + 
				"\r\n" + 
				"union\r\n" + 
				"\r\n" + 
				"SELECT DISTINCT a.RM_RCPTNO,a.RM_DATE,a.RM_AMOUNT,null BM_NO,null BM_BILLDT,0,a.rm_rcptid,a.REBATE,d.RD_SR_CHK_DIS\r\n" + 
				"\r\n" + 
				"FROM tb_receipt_mas a, tb_receipt_det b, tb_receipt_mode d\r\n" + 
				"\r\n" + 
				"WHERE a.rm_rcptid = b.RM_RCPTID AND b.BM_IDNO is null AND b.SUPP_BILL_ID is null AND a.RM_RCPTID = d.RM_RCPTID AND\r\n" + 
				"\r\n" + 
				"a.ADDITIONAL_REF_NO =:csIdns AND a.ORGID = :orgid AND coalesce(a.RECEIPT_DEL_FLAG,'N')='N')z\r\n" + 
				"\r\n" + 
				"ORDER BY z.RM_DATE DESC,z.rm_rcptno DESC");
		query.setParameter("csIdns", csIdn.toString());
		query.setParameter("orgid", orgid);
		query.setMaxResults(500);
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			log.error("Exception in Serching Receipt Details In csIdn:" + csIdn, e);
			throw new FrameworkException("Exception in Serching Receipt Details In csIdn:", e);
		}

		return result;
	}

	@Override
	public List<Object[]> fetchReceiptDetailsForAudit(String p_date, Long locId,String shift) {
		List<Object[]> result = null;
		final Query query = createNativeQuery("SELECT * FROM (\r\n" + 
				"								SELECT\r\n" + 
				"									cm.cs_ccn   , REF_NO,\r\n" + 
				"								    ifnull(a.LOC_NAME_ENG,aa.LOC_NAME_ENG ) as Ward,cma.CS_CCN_IDN_ID,\r\n" + 
				"				                    -- ifnull(cm.cs_ccn,cma.CS_CCN_IDN_ID) as connectionno,\r\n" + 
				"								    RM.APM_APPLICATION_ID, \r\n" + 
				"								    RM.RM_RCPTID,\r\n" + 
				"								    RM.RM_RCPTNO,\r\n" + 
				"								    DATE(RM_DATE) AS RM_DATE,\r\n" + 
				"								    RM.RM_AMOUNT,\r\n" + 
				"								    RM.SM_SERVICE_ID,\r\n" + 
				"								    IFNULL((SELECT SM.SM_SERVICE_NAME FROM tb_services_mst SM WHERE SM_SERVICE_ID=RM.SM_SERVICE_ID),'') SERVICE_NAME,\r\n" + 
				"								    RM.FIELD_ID,\r\n" + 
				"								   -- FM.FIELD_DESC,\r\n" + 
				"								    (CASE\r\n" + 
				"								        WHEN DATE_FORMAT(RM.CREATED_DATE, '%H') < 15 THEN '1'\r\n" + 
				"								        WHEN DATE_FORMAT(RM.CREATED_DATE, '%H') >= 15 THEN '2'\r\n" + 
				"								    END) AS SHIFT\r\n" + 
				"								FROM\r\n" + 
				"								    tb_receipt_mas RM\r\n" + 
				"								left join tb_wt_csmr_info cm on RM.additional_ref_no=ifnull(cm.CS_ID,CS_CCN_IDN_ID)\r\n" + 
				"								left join tb_cfc_application_mst cfc on RM.APM_APPLICATION_ID=cfc.APM_APPLICATION_ID\r\n" + 
				"				                left join tb_wt_csmr_info cma on cfc.APM_APPLICATION_ID=cma.APM_APPLICATION_ID\r\n" + 
				"				                left join tb_location_mas a on cm.loc_id = a.loc_id\r\n" + 
				"				                left join tb_location_mas aa on cma.loc_id = aa.loc_id\r\n" + 
				"				                left join tb_services_mst b on cfc.SM_SERVICE_ID=b.SM_SERVICE_ID and b.SM_SERVICE_ID not in (2,7)\r\n" + 
				"								--        INNER JOIN\r\n" + 
				"								  --  tb_ac_field_master FM ON RM.FIELD_ID = FM.FIELD_ID\r\n" + 
				"								WHERE\r\n" + 
				"								    DATE(RM.RM_DATE) = :p_date\r\n" + 
				"								        AND RM.FIELD_ID = :locId\r\n" + 
				"								        AND (RM.RECEIPT_DEL_FLAG IS NULL OR RM.RECEIPT_DEL_FLAG !='Y')) AS RM\r\n" + 
				"								        WHERE ('ALL'= :shift OR SHIFT = :shift)");
		query.setParameter("p_date", p_date);
		query.setParameter("locId", locId);
		query.setParameter("shift", shift);
		query.setMaxResults(500);
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			log.error("Exception in Serching Receipt Details In current date:" + p_date, e);
			throw new FrameworkException("Exception in Serching Receipt Details In current date:", e);
		}

		return result;
	}
	
	//Query Change For Total Outstanding Showing Wrong In Case Of CR/DR
	//Enhancement #86952 -- Disputed Bill whose BM_BILL_STAT='DR' should come for collection
	@Override
	public Object getTotalOutstadingAgainstConNumber(Long csIdn, Long orgid) {

		Object results = null;
		String qlString = "SELECT sum( BM_TOTAL_OUTSTANDING)\r\n" + 
		        "FROM TB_WT_BILL_MAS\r\n" + 
		        "WHERE ISDELETED = 'N'\r\n" + 
		        "AND BM_PAID_FLAG <> 'Y'\r\n" + 
		        "AND CS_ID = :csIdns \r\n" + 
		        "AND ORGID = :orgid\r\n" + 
		        "AND ( \r\n" + 
		        "  (BM_BILL_APPROVED = 'Y'  AND (BM_BILL_STAT = 'DR' OR (BM_BILL_STAT IS NULL AND  bm_bill_dispute<>'Y')) ) \r\n" + 
		        "  OR  (BM_BILL_APPROVED = 'P'  AND  bm_bill_dispute<>'Y'   AND (BM_BILL_STAT = 'CR' OR BM_BILL_STAT = 'DR')) \r\n" + 
		        "  ) \r\n" + 
		        "ORDER BY BM_BILLDT DESC, BM_IDNO DESC";
		final Query query = createNativeQuery(qlString);
		query.setParameter("csIdns", csIdn);
		query.setParameter("orgid", orgid);
		try {
			results = query.getSingleResult();
		} catch (final Exception e) {
			log.error("Exception in Serching  Outstanding In Connection:" + csIdn, e);
		
		}
		return results;
	}

	@Override
	public TbWaterCutOffEntity getMeterCutOffDetailsByMeterId(Long meterId, Long orgid) {
		final Query query = entityManager
				.createQuery("SELECT m FROM TbWaterCutOffEntity m WHERE m.cutMeterId =?1 order by m.cutId DESC");
		query.setParameter(1, meterId);
		query.setMaxResults(1);
		List<TbWaterCutOffEntity> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		} else {
			return null;
		}

	}

	@Override
	@Transactional(readOnly=true)
	public byte[] generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName) {
		JRPdfExporter exporter = new JRPdfExporter();
		try {
			log.info("==============================================================================================");
			log.info("Method Parameter Are outputStream "+ outputStream +" oParms " +oParms+ " fileName "+ fileName);
			log.info("==============================================================================================");
			/*Connection conn = ApplicationContextProvider.getApplicationContext()
					.getBean(ApplicationDatasourceLoader.class).getConnection();*/
			final JasperReport jasperReport = ReportUtility.getJasperReportLookUp().get(fileName);
			log.info("After Fetching ReportUtility.getJasperReportLookUp().get(fileName)...JasperReport Object Is"+jasperReport);
			JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, oParms, getConnectionFromHibernateEntityManager());
			log.info("After Fetching JasperFillManager.fillReport(jasperReport,oParms,conn)...JasperPrint Object Is"+jasperPrint);
			exporter.setExporterInput(new SimpleExporterInput(jasperPrint)); //
			exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outputStream));
			exporter.exportReport();
			log.info("END OF Method");
		} catch (Exception e) {
			log.error("Error in generate Report...", e);
			throw new FrameworkException("Error in generate Report...", e);
		}
		return outputStream.toByteArray();

	}

	@Override
	public List<Object[]> fetchPriorBillDetailsBycsCcn(String csCcn, Long orgid) {
		List<Object[]> result = null;
		final Query query = createQuery(
				"select period,waterCharges,sewerageCharges,totalAmount,paidamount,meterRent,priorbillId,additionalCharge from TbWtPriorbill where ccnNumber=? and orgid=? and isdeleted='N'");
		query.setParameter(1, csCcn);
		query.setParameter(2, orgid);
		query.setMaxResults(1000);
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			log.error("Exception in Serching  Bill Details In Connection:" + csCcn, e);
			throw new FrameworkException("Exception in Serching  Bill Details In Connection:", e);
		}
		return result;
	}

	@Override
	public OldCcnAddressEntity fetchOldConnectionAddress(TbWtOldCcnMasterEntity oldCcnMas) {
		final Query query = createQuery("SELECT m FROM OldCcnAddressEntity m WHERE m.oldCcnId =?1");
		query.setParameter(1, oldCcnMas);
		List<OldCcnAddressEntity> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		} else {
			return null;
		}
	}

	@Override
	public Object getTotalOutstadingAgainstPriorConNumber(String csCcn, Long orgid) {
		Object results = null;
		//Query Change Because paidAmount Have Null Value...
		String qlString = "SELECT SUM(coalesce(x.totalAmount,0)-coalesce(x.paidamount,0)) FROM TbWtPriorbill x \r\n" + 
				"where x.ccnNumber=? and x.orgid=? and x.isdeleted='N' and x.isbillpaid<>'Y'";
		final Query query = createQuery(qlString);
		query.setParameter(1, csCcn);
		query.setParameter(2, orgid);
		query.setMaxResults(500);
		try {
			results = query.getSingleResult();
		} catch (final Exception e) {
			log.error("Exception in Serching  Outstanding In Connection:" + csCcn, e);
			/*throw new FrameworkException("Exception in Serching  Outstanding In Connection:", e);*/
		}
		return results;
	}

	@Override
	public List<Object[]> fetchPriorReceiptDetailsBycsCcn(Long ccnId) {
		List<Object[]> result = null;
		final Query query = createNativeQuery(
				"SELECT A.RECEIPT_CODE,A.RECEIPT_DATE,A.RECEIPT_AMOUNT,C.PERIOD,C.TOTAL_AMOUNT,A.RECEIPT_ID FROM TB_WT_OLDBILL_RECEIPT A,TB_WT_OLD_RECEIPT_DET B,TB_WT_PRIORBILL C where A.RECEIPT_ID=B.OLD_RCPT_ID AND C.PRIORBILL_ID=B.OLD_BILL_ID AND A.RECEIPT_CCN_ID=:RECEIPT_CCN_ID and A.ISDELETED='N'  ORDER BY  A.RECEIPT_DATE DESC");
		query.setParameter("RECEIPT_CCN_ID", ccnId);
		query.setMaxResults(1000);
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			log.error("Exception in Serching  Prior 2001 Receipt In Connection:" + ccnId, e);
			throw new FrameworkException("Exception in Serching  Prior 2001 Receipt In Connection:", e);
		}
		return result;
	}

	/* bm_toatl_int remove and  BM_TOTAL_CUM_INT_ARREARS added*/
	//Defect. #127055
	@Override
	public List<Object[]> fetchAdjustmentDetails(Long csIdn, Long orgid) {
		List<Object[]> result = null;
		final Query query = createNativeQuery(
				"select BM_NO,BM_BILLDT,(select concat(date_format(a.FA_FROMDATE,'%Y'),'-',date_format(a.FA_TODATE,'%Y')) \r\n"
						+ "from tb_financialyear a where FA_YEARID=BM_YEAR) bill_YEAR,concat(date_format(bm_fromdt,'%b'),'-',date_format(bm_todt,'%b')) duration_bill,\r\n"
						+ "(bm_total_amount) as bill_amount,BM_TOTAL_CUM_INT_ARREARS as additional_chrg,\r\n"
						+ "(BM_TOTAL_AMOUNT + ARREAR_INTEREST + surcharge) Total_bill_amt,\r\n"
						+ "((BM_TOTAL_AMOUNT + ARREAR_INTEREST + surcharge)-BM_TOTAL_OUTSTANDING) as paid_amt,\r\n"
						+ "b.ABM_ADJUSTMENT_TOTAL adjusted_amt from tb_wt_bill_mas a, tb_wt_refund_deposit_adjustment b where a.BM_IDNO=b.ABM_ADJUSTMENT_BILL_ID and cs_id=:cs_id  order by BM_BILLDT desc");
		query.setParameter("cs_id", csIdn);
		query.setMaxResults(1000);
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			log.error("Exception in Serching  Fetch Adjustment Details In csIdn:" + csIdn, e);
			throw new FrameworkException("Exception in Serching  Fetch Adjustment Details In csIdn:", e);
		}
		return result;
	}

	@Override
	public Object fetchAdjustmentExcessPayementDetails(Long csIdn) {
		Object results = null;
		final Query query = createNativeQuery("select sum(exc_amt-adj_amt) from tb_wt_excess_amt where cs_idn=:csIdns");
		query.setParameter("csIdns", csIdn.toString());
		try {
			results = query.getSingleResult();
		} catch (final Exception e) {
			log.error("Exception in fetch Adjustment Excess Payement Details In Connection:" + csIdn, e);
			/*throw new FrameworkException("Exception in fetch Adjustment Excess Payement Details In Connection:", e);*/
		}
		return results;

	}

	@Override
	public Object[] fetchExcessPayementDetails(Long csIdn, Long taxId) {
		List<Object[]> result = null;
		Object[] rs = null;
		final Query query = createNativeQuery(
				"select distinct d.amnt,replace(substr(ac_head_code,14,11),'-','') GL_code ,c.SAC_HEAD_DESC from\r\n"
						+ "  ( select * from  tb_receipt_det where RM_RCPTID in (select RM_RCPTID from tb_receipt_mas where tb_receipt_mas.ADDITIONAL_REF_NO=:csIdn)) a,\r\n"
						+ "  TB_TAX_AC_MAPPING b,tb_ac_secondaryhead_master c ,(select sum(exc_amt-adj_amt) amnt from tb_wt_excess_amt where cs_idn=:csIdn) d where  a.tax_id=:taxId and a.TAX_ID=b.TAX_ID \r\n"
						+ "  and b.sac_head_id=c.sac_head_id ");

		query.setParameter("csIdn", csIdn.toString());
		query.setParameter("taxId", taxId);

		try {
			result = query.getResultList();
			if ((result != null) && !result.isEmpty()) {
				rs = result.get(0);
			}
		} catch (final Exception e) {
			log.error("Exception in fetch Excess Amount Details In Connection:" + csIdn, e);
			throw new FrameworkException("Exception in fetch Excess Amount Details In Connection:", e);
		}
		return rs;

	}

	@Override
	public Object[] fetchAdjustmentSecurityDepositDetails(Long csIdn, Long taxId) {
		List<Object[]> result = null;
		Object[] rs = null;
		final Query query = createNativeQuery(
				"select sum(tbd_amount),ACCT_FICO_CODE,TAX_DESC from tb_bill_det a,tb_tax_mas b,tb_bill_mas c where a.TAX_ID = b.TAX_ID\r\n"
						+ "and a.BM_ID=c.BM_ID and CM_REFNO=:csIdn and b.tax_id =:taxId group by TAX_DESC,ACCT_FICO_CODE");
		query.setParameter("csIdn", csIdn.toString());
		query.setParameter("taxId", taxId);
		try {
			result = query.getResultList();
			if ((result != null) && !result.isEmpty()) {
				rs = result.get(0);
			}
		} catch (final Exception e) {
			log.error("Exception in fetch Adjustment Security Deposit Details In Connection:" + csIdn, e);
			throw new FrameworkException("Exception in fetch Adjustment Security Deposit Details In Connection:", e);
		}
		return rs;

	}

	@Override
	public Object[] fetchAdjustmentTempDepositDetails(Long csIdn, Long taxId) {
		List<Object[]> result = null;
		Object[] rs = null;
		final Query query = createNativeQuery(
				"select sum(tbd_amount),ACCT_FICO_CODE,TAX_DESC from tb_bill_det a,tb_tax_mas b,tb_bill_mas c where a.TAX_ID = b.TAX_ID and a.BM_ID=c.BM_ID and CM_REFNO=:csIdn and b.tax_id =:taxId group by TAX_DESC,ACCT_FICO_CODE");
		query.setParameter("csIdn", csIdn.toString());
		try {
			result = query.getResultList();
			if ((result != null) && !result.isEmpty()) {
				rs = result.get(0);
			}
		} catch (final Exception e) {
			log.error("Exception in  fetch Adjustment Temp Deposit Details In Connection:" + csIdn, e);
			throw new FrameworkException("Exception in  fetch Adjustment Temp Deposit Details In Connection:", e);
		}
		return rs;
	}

	@Override
	public Object fetchIdnNumber(Long csCcnIdnId) {
		Object results = null;
		CriteriaBuilder criteriaBuilder = this.entityManager.getCriteriaBuilder();
		CriteriaQuery<?> criteriaQuery = criteriaBuilder.createQuery();
		Root<TbCfcApplicationMstEntity> tbCfcApplicationMstEntity = criteriaQuery.from(TbCfcApplicationMstEntity.class);
		criteriaQuery.select(tbCfcApplicationMstEntity.get("refNo"));
		criteriaQuery.where(criteriaBuilder.equal(tbCfcApplicationMstEntity.get("apmApplicationId"), csCcnIdnId));
		Query query = this.entityManager.createQuery(criteriaQuery);
		try {
			results = query.getSingleResult();
		} catch (final Exception e) {
			log.error("Exception in Serching  IDN Number In IDN ID:" + csCcnIdnId, e);
			/*throw new FrameworkException("Exception in Serching  IDN Number In IDN ID:", e);*/
		}
		return results;
	}

	@Override
	public TbTaxMasEntity getTaxMasterByTaxCode(String taxCode) {
		final Query query = createQuery("SELECT m FROM TbTaxMasEntity m WHERE m.taxCode =?1");
		query.setParameter(1, taxCode);
		List<TbTaxMasEntity> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		} else {
			return null;
		}
	}

	@Override
	public List<Object[]> fetchHierachicalLookUpDetailsByShortCode(String prefixName, String shortCodeLevel1,
			String shortCodeLevel2) {

		List<Object[]> result = null;
		final Query query = createNativeQuery("select COD_ID,COD_DESC from tb_comparent_det where COM_ID in (\r\n"
				+ "select COM_ID from tb_comparent_mas where cpm_id in (\r\n"
				+ "select cpm_id from tb_comparam_mas where cpm_prefix=:prefixName) and cod_value=:shortCodeLevel1)\r\n"
				+ "union\r\n" + "select COD_ID,COD_DESC from tb_comparent_det where COM_ID in (\r\n"
				+ "select COM_ID from tb_comparent_mas where cpm_id in (\r\n"
				+ "select cpm_id from tb_comparam_mas where cpm_prefix=:prefixName and cod_value=:shortCodeLevel2))\r\n"
				+ "");
		query.setParameter("prefixName", prefixName);
		query.setParameter("shortCodeLevel1", shortCodeLevel1);
		query.setParameter("shortCodeLevel2", shortCodeLevel2);
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			log.error("Exception in  fetch Hierachical LookUp Details By Short Code:" + prefixName + " "
					+ shortCodeLevel1 + " " + shortCodeLevel2, e);
			throw new FrameworkException("Exception in  fetch Hierachical LookUp Details By Short Code::", e);
		}
		return result;
	}

	@Override
	public TbTaxMasEntity fetchTaxId(Long category, Long subCategory, Long applicateAtId) {

		String qlString = "SELECT x FROM TbTaxMasEntity x WHERE x.taxCategory1=? AND x.taxCategory2=? AND x.taxApplicable=?";
		final Query query = createQuery(qlString);
		query.setParameter(1, category);
		query.setParameter(2, subCategory);
		query.setParameter(3, applicateAtId);
		List<TbTaxMasEntity> result = query.getResultList();
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		} else {
			return null;
		}
	}

	@Override
	public Object[] fetchSecurityAndTempDeposit(String prefixName, String shortCodeLevel1, String shortCodeLevel2,
			Long csIdn) {
		List<Object[]> result = null;
		Object[] rs = null;
		final Query query = createNativeQuery("select sum(tbd_amount),ACCT_FICO_CODE,TAX_DESC from \r\n"
				+ "tb_bill_det a,tb_tax_mas b,tb_bill_mas c\r\n"
				+ "where a.TAX_ID = b.TAX_ID and a.BM_ID=c.BM_ID and \r\n"
				+ "CM_REFNO=:csIdn and b.tax_id in (select tax_id from tb_tax_mas where  tax_category1 in (select COD_ID from tb_comparent_det where COM_ID in (\r\n"
				+ "select COM_ID from tb_comparent_mas where cpm_id in (\r\n"
				+ "select cpm_id from tb_comparam_mas where cpm_prefix='TAC') and cod_value=:shortCodeLevel1)) and tax_category2 in (select COD_ID from tb_comparent_det where COM_ID in (\r\n"
				+ "select COM_ID from tb_comparent_mas where cpm_id in (\r\n"
				+ "select cpm_id from tb_comparam_mas where cpm_prefix='TAC') and cod_value=:shortCodeLevel2)\r\n"
				+ ") and tax_applicable in (\r\n"
				+ "select cpd_id from tb_comparam_det where cpd_value=:prefixName and cpm_id in (\r\n"
				+ "select cpm_id from tb_comparam_mas where cpm_prefix='CAA'))) group by TAX_DESC,ACCT_FICO_CODE\r\n"
				+ "");
		query.setParameter("csIdn", csIdn.toString());
		query.setParameter("prefixName", prefixName);
		query.setParameter("shortCodeLevel1", shortCodeLevel1);
		query.setParameter("shortCodeLevel2", shortCodeLevel2);
		try {
			result = query.getResultList();
			if ((result != null) && !result.isEmpty()) {
				rs = result.get(0);
			}
		} catch (final Exception e) {
			log.error("Exception in  fetch Security And Temperory Deposit Details In Connection:" + csIdn, e);
			throw new FrameworkException("Exception in  fetch Security And Temperory Deposit Details In Connection::", e);
		}
		return rs;
	}

	@Override
	public Object[] fetchExcessPayement(Long csIdn, String prefixName, String shortCodeLevel1, String shortCodeLevel2) {
		List<Object[]> result = null;
		Object[] rs = null;
		final Query query = createNativeQuery(
				"select distinct d.amnt,replace(substr(ac_head_code,14,11),'-','') GL_code ,c.SAC_HEAD_DESC \r\n"
						+ "from  ( select * from  tb_receipt_det where RM_RCPTID in (select RM_RCPTID from tb_receipt_mas where tb_receipt_mas.ADDITIONAL_REF_NO=:csIdn)) a,\r\n"
						+ "TB_TAX_AC_MAPPING b,tb_ac_secondaryhead_master c ,(select sum(exc_amt-adj_amt) amnt from tb_wt_excess_amt where cs_idn=:csIdn) d \r\n"
						+ "where  a.tax_id in (select tax_id from tb_tax_mas where  tax_category1 in (select COD_ID from tb_comparent_det where COM_ID in (\r\n"
						+ "select COM_ID from tb_comparent_mas where cpm_id in (\r\n"
						+ "select cpm_id from tb_comparam_mas where cpm_prefix='TAC') and cod_value=:shortCodeLevel1)) and tax_category2 in (select COD_ID from tb_comparent_det where COM_ID in (\r\n"
						+ "select COM_ID from tb_comparent_mas where cpm_id in (\r\n"
						+ "select cpm_id from tb_comparam_mas where cpm_prefix='TAC') and cod_value=:shortCodeLevel2)\r\n"
						+ ") and tax_applicable in (\r\n"
						+ "select cpd_id from tb_comparam_det where cpd_value=:prefixName and cpm_id in (\r\n"
						+ "select cpm_id from tb_comparam_mas where cpm_prefix='CAA'))) and a.TAX_ID=b.TAX_ID \r\n"
						+ "and b.sac_head_id=c.sac_head_id ");

		query.setParameter("csIdn", csIdn.toString());
		query.setParameter("prefixName", prefixName);
		query.setParameter("shortCodeLevel1", shortCodeLevel1);
		query.setParameter("shortCodeLevel2", shortCodeLevel2);
		try {
			result = query.getResultList();
			if ((result != null) && !result.isEmpty()) {
				rs = result.get(0);
			}
		} catch (final Exception e) {
			log.error("Exception in  fetch Excess Payement Deposit Details In Connection:" + csIdn, e);
			throw new FrameworkException("Exception in  fetch Excess Payement Deposit Details In Connection::", e);
		}
		return rs;
	}

	@Override
	public Object getMeterInstallationDateByCsId(Long csIdn) {
		Object results = null;
		final Query query = createNativeQuery(
				"select b.REST_RESTORE_DATE from tb_wt_ccn_cutoff a,tb_wt_ccn_restoration b,tb_wt_csmr_info c where a.cut_ccn_id=?1 and a.Cut_id=b.REST_CUT_ID and a.CUT_CCN_ID=c.CS_ID  and a.CUT_STATUS=?2 and A.APRV_FLAG =?3 and c.CUT_STATUS is not null order by b.REST_ID desc limit 1");
		query.setParameter(1, csIdn);
		query.setParameter(2, MainetConstants.Water.RESTORE_STATUS);
		query.setParameter(3, MainetConstants.Water.APPROVAL_STATUS_APPROVED);
		try {
			results = query.getSingleResult();
		} catch (final Exception e) {
			log.error("Exception in Serching  Meter Installation Date:" + csIdn, e);
			/*throw new FrameworkException("Exception in Serching  Meter Installation Date:", e);*/
		}
		return results;
	}

	@Override
	public Object[] getMeterInstallationDetails(Long csIdn, Long restoreReason1, Long restoreReason2,Long meterReplacedByConsumerID) {
		List<Object[]> result = null;
		Object[] rs = null;
		final Query query = createNativeQuery("select b.REST_RESTORE_DATE,b.REST_RESTORE_RDG\r\n"
				+ "from tb_wt_ccn_cutoff a,tb_wt_ccn_restoration b,tb_wt_csmr_info c\r\n" + "where a.cut_ccn_id=?1\r\n"
				+ "and a.CUT_CCN_ID=c.CS_ID and a.Cut_id=b.REST_CUT_ID \r\n"
				+ "and a.CUT_STATUS=\"R\" and c.CUT_STATUS is not null and(A.APRV_FLAG =\"A\" or A.APRV_FLAG is null) and(B.APRV_FLAG =\"A\" or B.APRV_FLAG is null)  \r\n"
				+ "and (b.REST_REASON_AQ8_ID=?2 or b.REST_REASON_AQ8_ID=?3 or b.REST_REASON_AQ8_ID=?4)\r\n" + "order by b.REST_ID desc limit 1");

		query.setParameter(1, csIdn);
		query.setParameter(2, restoreReason1);
		query.setParameter(3, restoreReason2);
		query.setParameter(4, meterReplacedByConsumerID);
		try {
			result = query.getResultList();
			if ((result != null) && !result.isEmpty()) {
				rs = result.get(0);
			}
		} catch (final Exception e) {
			log.error("Exception in Fetching Meter Installation Details In Connection:" + csIdn + " Restore Reason: "
					+ restoreReason1 + " OR" + restoreReason2, e);
			throw new FrameworkException("Exception in Fetching Meter Installation Details In Connection:", e);
		}
		return rs;

	}

	@Override
	public List<Object[]> fetchRefundDetails(Long ccnId) {

		List<Object[]> result = null;
		final Query query = createNativeQuery("select distinct( a.ABM_RD_SR_ID),a.BANK_ACCOUNT_NO,b.ABM_RD_SEC_DEP_AMNT,a.REASON_OF_REFUND,a.BANK_MICR_CODE,a.BANK_NAME,a.FIRST_REMARK_BY_AEWW,b.ABM_RD_SANCTION_NO,b.ABM_RD_SANCTION_DATE,b.ABM_RD_SANCTION_AUTHORITY,a.BANK_BRANCH_NAME,a.SECOND_REMARK_BY_AEWW,b.ABM_RD_AMOUNT,b.ABM_RD_AMOUNT_EXC from tb_wt_refund_deposit a,tb_wt_refund_deposit_ref b where a.ABM_RD_CCN_ID = b.ABM_RD_CCN_ID and a.ABM_RD_SR_ID=b.ABM_RD_SRID and a.ABM_RD_CCN_ID=:csId order by a.ABM_RD_SR_ID desc,b.ABM_RD_SANCTION_DATE desc  ;");
		query.setParameter("csId", ccnId);
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			log.error("Exception in Serching Refund Details:"+ccnId, e);
			throw new FrameworkException("Exception in Serching Refund Details:", e);
		}
		return result;
	}

	@Override
	public List<Object[]> fetchUnpaidBill(Long ccnId,String billDate) {
		List<Object[]> result = null;
		final Query query = createNativeQuery("SELECT A.BM_NO, A.BM_BILLDT,A.BM_TOTAL_AMOUNT,A.BM_FROMDT, A.BM_TODT, A.BM_TOTAL_AMOUNT+ A.ARREAR_INTEREST - A.BILL_ADJ_AMT,A.BILL_ADJ_AMT,\r\n" + 
				"A.ARREAR_INTEREST,A.BALANCE_ARREAR_INTEREST,A.BM_TOTAL_ARREARS_WITHOUT_INT,A.BM_TOTAL_ARREARS,A.BALANCE_ADDITIONAL_INTEREST, A.BM_INT_TO,A.TOTAL_INT,\r\n" + 
				"B.BD_CUR_TAXAMT,A.BM_DUEDATE,A.BM_TOTAL_OUTSTANDING FROM TB_WT_BILL_MAS A,TB_WT_BILL_DET B,TB_TAX_MAS C where A.CS_ID=:ccnId \r\n" + 
				"AND A.BM_IDNO = B.BM_IDNO AND B.TAX_ID = C.TAX_ID\r\n" + 
				"AND A.ISDELETED = 'N' AND C.TAX_CODE='MR' AND date_format(A.BM_BILLDT,'%Y-%m-%d')<:billDate order by A.BM_BILLDT DESC");
		query.setParameter("ccnId", ccnId);
		query.setParameter("billDate", billDate);
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			log.error("Exception in Serching Un-Paid Bill Details:"+ccnId, e);
			throw new FrameworkException("Exception in Serching Un-Paid Bill Details:", e);
		}
		return result;
	}

	@Override
	public List<Object[]> fetchDepositRegisterDetails(String csCcn) {
	    //Added last union to show newly generated offline ccn security deposit
	    //	Defect. #98957 - dishonor cheque receipts filtered.
		//defect #99515 new query given by shamik
		List<Object[]> result = null;
		final Query query = createNativeQuery("SELECT CCN_NUMBER, RECEIPT_CODE, RECEIPT_DATE, RECEIPT_AMOUNT,\r\n" + 
				"SECURITY_DEPOSIT_AMT, TEMP_DEPOSIT_AMT, EXCESS_PAYMENT, OTHER_PAYMENT,\r\n" + 
				"EXCESS_THROUGH_ADJ,\r\n" + 
				"(SELECT C.ACCT_FICO_CODE FROM tb_tax_mas C WHERE C.TAX_ID=SBD_ACCT_ID) GL_CODE,\r\n" + 
				"(SELECT C.TAX_DESC FROM tb_tax_mas C WHERE C.TAX_ID=SBD_ACCT_ID) ACCT_DESC,\r\n" + 
				"(select isadjustment from tb_wt_refund_deposit where (ISAPPROVED is null or ISAPPROVED='A')\r\n" + 
				" and ABM_RD_CCN_ID=(select cs_id from tb_wt_csmr_info where cs_ccn=:csCcn) ) Adjustment,\r\n" + 
				"(select case when count(1)>0 then 'Y' else 'N' end from tb_wt_refund_deposite_mst a,tb_receipt_mas b where a.REF_DEP_RECEIPT_ID=b.rm_rcptid\r\n" + 
				"and b.rm_rcptno=tbl2.RECEIPT_CODE\r\n" + 
				" and REF_DEP_APPROVED='N' and REF_DEP_CCN_ID=(select cs_id from tb_wt_csmr_info where cs_ccn=:csCcn)) Refund\r\n" + 
				"FROM ( SELECT cm.CS_CCN CCN_NUMBER, R.RM_RCPTNO RECEIPT_CODE, R.RM_DATE RECEIPT_DATE,\r\n" + 
				"R.RM_AMOUNT RECEIPT_AMOUNT, SD.TAX_ID SBD_ACCT_ID,\r\n" + 
				"(CASE WHEN SD.TAX_ID=22 THEN SD.TBD_AMOUNT ELSE 0 END ) SECURITY_DEPOSIT_AMT,\r\n" + 
				"(CASE WHEN SD.TAX_ID=25 THEN SD.TBD_AMOUNT ELSE 0 END ) TEMP_DEPOSIT_AMT,\r\n" + 
				"(CASE WHEN SD.TAX_ID=30 THEN SD.TBD_AMOUNT ELSE 0 END ) EXCESS_PAYMENT,\r\n" + 
				"(CASE WHEN SD.TAX_ID NOT IN (22,25,30) THEN SD.TBD_AMOUNT ELSE 0 END) OTHER_PAYMENT,\r\n" + 
				"0 EXCESS_THROUGH_ADJ,\r\n" + 
				"cm.cs_id\r\n" + 
				"FROM\r\n" + 
				"tb_wt_csmr_info CM,\r\n" + 
				"tb_bill_mas SB,\r\n" + 
				"tb_bill_det SD,\r\n" + 
				"tb_receipt_mas R,\r\n" + 
				"tb_tax_mas AC ,\r\n" + 
				"tb_receipt_mode md\r\n" + 
				"WHERE\r\n" + 
				"cm.CS_CCN_IDN_ID = SB.APM_APPLICATION_ID AND\r\n" + 
				" coalesce(RECEIPT_DEL_FLAG,'N')='N' and\r\n" + 
				"SB.BM_ID=SD.BM_ID and\r\n" + 
				"R.RM_RCPTID=md.RM_RCPTID and\r\n" + 
				"SB.RECEIPT_ID = R.RM_RCPTID AND\r\n" + 
				"sd.TAX_ID=ac.TAX_ID and\r\n" + 
				"SB.RECEIPT_ID IS NOT NULL AND\r\n" + 
				"md.RD_SR_CHK_DIS is null AND\r\n" + 
				"-- AC.TAX_ID in (22,25,30) AND\r\n" + 
				"SD.ISDELETED='N' AND\r\n" + 
				"CM.CS_CCN =:csCcn AND\r\n" + 
				"CM.ISDELETED='N'\r\n" + 
				"group by CM.CS_CCN, CM.CS_NAME, R.RM_RCPTNO, R.RM_DATE,\r\n" + 
				"RM_AMOUNT, SD.TAX_ID, TBD_AMOUNT, cs_id\r\n" + 
				"uNION\r\n" + 
				"SELECT\r\n" + 
				"cm.CS_CCN CCN_NUMBER,\r\n" + 
				"R.RM_RCPTNO RECEIPT_CODE,\r\n" + 
				"R.RM_DATE RECEIPT_DATE,\r\n" + 
				"R.RM_AMOUNT RECEIPT_AMOUNT,\r\n" + 
				"SD.TAX_ID SBD_ACCT_ID,\r\n" + 
				"(CASE WHEN SD.TAX_ID=22 THEN SD.TBD_AMOUNT ELSE 0 END ) SECURITY_DEPOSIT_AMT,\r\n" + 
				"(CASE WHEN SD.TAX_ID=25 THEN SD.TBD_AMOUNT ELSE 0 END ) TEMP_DEPOSIT_AMT,\r\n" + 
				"(CASE WHEN SD.TAX_ID=30 THEN SD.TBD_AMOUNT ELSE 0 END ) EXCESS_PAYMENT,\r\n" + 
				"(CASE WHEN SD.TAX_ID NOT IN (22,25,30) THEN SD.TBD_AMOUNT ELSE 0 END) OTHER_PAYMENT,\r\n" + 
				"0 EXCESS_THROUGH_ADJ,\r\n" + 
				"cm.cs_id\r\n" + 
				"FROM\r\n" + 
				"(select * from tb_wt_csmr_info where CS_CCN =:csCcn\r\n" + 
				"and ISDELETED='N') CM,\r\n" + 
				"tb_bill_mas SB,\r\n" + 
				"tb_bill_det SD,\r\n" + 
				"tb_receipt_mas R,\r\n" + 
				"tb_tax_mas AC ,\r\n" + 
				"tb_receipt_mode md\r\n" + 
				"WHERE\r\n" + 
				"cm.cs_id = SB.CM_REFNO AND\r\n" + 
				"coalesce(RECEIPT_DEL_FLAG,'N')='N' and\r\n" + 
				"SB.BM_ID=SD.BM_ID and\r\n" + 
				"SB.RECEIPT_ID = R.RM_RCPTID AND\r\n" + 
				"sd.TAX_ID=ac.TAX_ID and\r\n" + 
				"R.RM_RCPTID=md.RM_RCPTID and\r\n" + 
				"SB.RECEIPT_ID IS NOT NULL AND\r\n" + 
				"-- AC.TAX_ID in (22,25,30) AND\r\n" + 
				"SD.ISDELETED='N' and md.RD_SR_CHK_DIS is null\r\n" + 
				"group by\r\n" + 
				"CM.CS_CCN,\r\n" + 
				"CM.CS_NAME,\r\n" + 
				"R.RM_RCPTNO,\r\n" + 
				"R.RM_DATE,\r\n" + 
				"RM_AMOUNT,\r\n" + 
				"SD.TAX_ID,\r\n" + 
				"TBD_AMOUNT,\r\n" + 
				"cs_id\r\n" + 
				"union\r\n" + 
				"select tbl1.* from (\r\n" + 
				"SELECT\r\n" + 
				"cm.CS_CCN CCN_NUMBER,\r\n" + 
				"NULL RECEIPT_CODE,\r\n" + 
				"'' RECEIPT_DATE,\r\n" + 
				"0 RECEIPT_AMOUNT,\r\n" + 
				"(select TAX_ID from tb_tax_mas where TAX_ID =30)SBD_ACCT_ID,\r\n" + 
				"0 SECURITY_DEPOSIT_AMT,\r\n" + 
				"0 TEMP_DEPOSIT_AMT,\r\n" + 
				"0 EXCESS_PAYMENT,\r\n" + 
				"0 OTHER_PAYMENT,\r\n" + 
				"(SELECT SUM(ifnull(EX.EXC_AMT,0)) FROM tb_wt_excess_amt EX where EX.CS_IDN=cm.cs_id GROUP BY EX.CS_IDN) EXCESS_THROUGH_ADJ,\r\n" + 
				"cm.cs_id ccn_id\r\n" + 
				"FROM\r\n" + 
				"tb_wt_csmr_info cm\r\n" + 
				"WHERE\r\n" + 
				"cm.CS_CCN =:csCcn -- =$P{CCN_NUM}\r\n" + 
				"-- AND\r\n" + 
				"-- cm.ISDELETED='N' And\r\n" + 
				"-- AC.ISDELETED='N' AND\r\n" + 
				"-- AU.ISDELETED='N'\r\n" + 
				"GROUP BY\r\n" + 
				"CM.CS_CCN,\r\n" + 
				"CM.CS_NAME,\r\n" + 
				"cm.cs_id\r\n" + 
				") tbl1\r\n" + 
				"where tbl1.EXCESS_THROUGH_ADJ!=0\r\n" + 
				"union\r\n" + 
				"SELECT cm.CS_CCN CCN_NUMBER, R.RM_RCPTNO RECEIPT_CODE, R.RM_DATE RECEIPT_DATE,\r\n" + 
				"R.RM_AMOUNT RECEIPT_AMOUNT, ac.TAX_ID SBD_ACCT_ID,\r\n" + 
				"(CASE WHEN ac.TAX_ID=22 THEN D.RF_FEEAMOUNT ELSE 0 END ) SECURITY_DEPOSIT_AMT,\r\n" + 
				"(CASE WHEN ac.TAX_ID=25 THEN D.RF_FEEAMOUNT ELSE 0 END ) TEMP_DEPOSIT_AMT,\r\n" + 
				"(CASE WHEN ac.TAX_ID=30 THEN D.RF_FEEAMOUNT ELSE 0 END ) EXCESS_PAYMENT,\r\n" + 
				"(CASE WHEN ac.TAX_ID NOT IN (22,25,30) THEN D.RF_FEEAMOUNT ELSE 0 END) OTHER_PAYMENT,\r\n" + 
				"0 EXCESS_THROUGH_ADJ,\r\n" + 
				"cm.cs_id\r\n" + 
				"FROM\r\n" + 
				"tb_wt_csmr_info CM,\r\n" + 
				"tb_receipt_mas R,tb_receipt_det D, tb_receipt_mode md,\r\n" + 
				"tb_tax_mas AC\r\n" + 
				"WHERE\r\n" + 
				"D.RM_RCPTID = R.RM_RCPTID AND\r\n" + 
				"coalesce(RECEIPT_DEL_FLAG,'N')='N' and\r\n" + 
				"md.RM_RCPTID = R.RM_RCPTID AND\r\n" + 
				"D.TAX_ID=ac.TAX_ID and\r\n" + 
				"AC.TAX_ID in (30) AND\r\n" + 
				"CM.CS_CCN =:csCcn AND\r\n" + 
				"CM.ISDELETED='N' and md.RD_SR_CHK_DIS is null\r\n" + 
				"and ADDITIONAL_REF_NO =cast(cs_id as char)\r\n" + 
				"group by CM.CS_CCN, CM.CS_NAME, R.RM_RCPTNO,R.RM_AMOUNT, ac.TAX_ID,R.RM_DATE,RF_FEEAMOUNT, cs_id\r\n" + 
				"union\r\n" + 
				"SELECT cm.CS_CCN CCN_NUMBER, null RECEIPT_CODE, '' RECEIPT_DATE,\r\n" + 
				"0 RECEIPT_AMOUNT, 22 SBD_ACCT_ID,\r\n" + 
				"SECURITY_DEPOSIT SECURITY_DEPOSIT_AMT,\r\n" + 
				"0 TEMP_DEPOSIT_AMT,\r\n" + 
				"0 EXCESS_PAYMENT,\r\n" + 
				"0 OTHER_PAYMENT,\r\n" + 
				"0 EXCESS_THROUGH_ADJ,\r\n" + 
				"cm.cs_id\r\n" + 
				"FROM\r\n" + 
				"tb_wt_csmr_info CM where\r\n" + 
				"CM.CS_CCN =:csCcn AND SECURITY_DEPOSIT IS NOT NULL AND\r\n" + 
				"CM.ISDELETED='N') tbl2\r\n" + 
				"gROUP BY CCN_NUMBER,RECEIPT_CODE,RECEIPT_DATE,RECEIPT_AMOUNT,SBD_ACCT_ID,SECURITY_DEPOSIT_AMT,TEMP_DEPOSIT_AMT,EXCESS_PAYMENT,OTHER_PAYMENT,EXCESS_THROUGH_ADJ\r\n" + 
				"                ORDER BY CCN_NUMBER;");
		query.setParameter("csCcn", csCcn);
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			log.error("Exception in Serching Deposite Register Details:"+csCcn, e);
			throw new FrameworkException("Exception in Serching Deposite Register Details:", e);
		}
		return result;
	}
	
	//Defect. #129801 - Query replaced as provided by shamik sir
	@Override
	public List<Object[]> fetchReceiptDetailsByConnectionNumber(Long orgId, String csId,ArrayList<Long> payModeId) {
		List<Object[]> result = null;
		final Query query = createNativeQuery("select T.* from \r\n" + 
                        "\r\n" + 
                        "(select distinct a.RM_RCPTNO,a.RM_DATE,a.RM_AMOUNT,c.BM_NO,c.BM_BILLDT, \r\n" + 
                        "                               c.BM_TOTAL_AMOUNT+c.ARREAR_INTEREST,a.rm_rcptid,a.REBATE,4186 cpd_feemode,a.FIELD_ID,a.CREATED_BY -- ,rm_date \r\n" + 
                        "                               from tb_receipt_mas a,tb_receipt_det b,tb_wt_bill_mas c,tb_receipt_mode d \r\n" + 
                        "                               where a.rm_rcptid=b.RM_RCPTID and b.BM_IDNO=c.BM_IDNO and a.RM_RCPTID=d.RM_RCPTID \r\n" + 
                        "                               and b.BM_IDNO is not null and b.SUPP_BILL_ID is null and \r\n" + 
                        "                               a.ADDITIONAL_REF_NO=:csCcn  and a.ORGID=:orgId and d.cpd_feemode in (3469) and FIELD_ID=1 \r\n" + 
                        "                               and coalesce(a.RECEIPT_DEL_FLAG,'N')='N' \r\n" + 
                        "              \r\n" + 
                        "                               union all\r\n" + 
                        "                               select distinct a.RM_RCPTNO,a.RM_DATE,a.RM_AMOUNT,c.BM_NO,c.BM_BILLDT, \r\n" + 
                        "                               c.BM_TOTAL_AMOUNT+c.ARREAR_INTEREST,a.rm_rcptid,a.REBATE,3480 cpd_feemode,a.FIELD_ID,a.CREATED_BY -- ,rm_date \r\n" + 
                        "                               from tb_receipt_mas a,tb_receipt_det b,tb_wt_bill_mas c,tb_receipt_mode d \r\n" + 
                        "                               where a.rm_rcptid=b.RM_RCPTID and b.BM_IDNO=c.BM_IDNO and a.RM_RCPTID=d.RM_RCPTID \r\n" + 
                        "                               and b.BM_IDNO is not null and b.SUPP_BILL_ID is null and \r\n" + 
                        "                               a.ADDITIONAL_REF_NO=:csCcn  and a.ORGID=:orgId and d.cpd_feemode in (3469) and FIELD_ID=46 \r\n" + 
                        "                               and coalesce(a.RECEIPT_DEL_FLAG,'N')='N' \r\n" + 
                        "               \r\n" + 
                        "                               union all\r\n" + 
                        "                               select distinct a.RM_RCPTNO,a.RM_DATE,a.RM_AMOUNT,c.BM_NO,c.BM_BILLDT, \r\n" + 
                        "                               c.BM_TOTAL_AMOUNT+c.ARREAR_INTEREST,a.rm_rcptid,a.REBATE,d.cpd_feemode,a.FIELD_ID,a.CREATED_BY -- ,rm_date \r\n" + 
                        "                               from tb_receipt_mas a,tb_receipt_det b,tb_wt_bill_mas c,tb_receipt_mode d \r\n" + 
                        "                               where a.rm_rcptid=b.RM_RCPTID and b.BM_IDNO=c.BM_IDNO and a.RM_RCPTID=d.RM_RCPTID \r\n" + 
                        "                               and b.BM_IDNO is not null and b.SUPP_BILL_ID is null and \r\n" + 
                        "                               a.ADDITIONAL_REF_NO=:csCcn  and a.ORGID=:orgId and d.cpd_feemode in (:payModeId) \r\n" + 
                        "                               and coalesce(a.RECEIPT_DEL_FLAG,'N')='N'  "
                        + "union all \r\n" +
                        "                                select distinct a.RM_RCPTNO,a.RM_DATE,a.RM_AMOUNT,null BM_NO,null BM_BILLDT,  \r\n" + 
                        "                                0,a.rm_rcptid,a.REBATE,d.cpd_feemode,a.FIELD_ID,a.CREATED_BY -- ,rm_date  \r\n" + 
                        "                                from tb_receipt_mas a,tb_receipt_det b, tb_receipt_mode d  \r\n" + 
                        "                                where a.rm_rcptid=b.RM_RCPTID  and a.RM_RCPTID=d.RM_RCPTID\r\n" + 
                        "                                and  b.BM_IDNO is null and b.SUPP_BILL_ID is null and  \r\n" + 
                        "                                a.ADDITIONAL_REF_NO=:csCcn and a.ORGID=:orgId  and d.cpd_feemode in (:payModeId)  \r\n" + 
                        "                                and coalesce(a.RECEIPT_DEL_FLAG,'N')='N') as T \r\n" + 
                        "                order by T.RM_DATE desc");
		query.setParameter("orgId", orgId);
		query.setParameter("csCcn", csId);
		query.setParameter("payModeId",payModeId);
		query.setMaxResults(1000);
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			log.error("Exception in Serching Receipt Details In csIdn:" + csId, e);
			throw new FrameworkException("Exception in Serching Receipt Details In csIdn:", e);
		}

		return result;
	}
	@Override
	public List<PGBankDetail> getBankList(){
		  try {
	            final Query query = entityManager.createQuery("select p from PGBankDetail p");
	            return query.getResultList();
	        } catch (NoResultException e) {
	            return null;
	        }
	}
	

	@Override
	public List<TbWtCsmrInfoEntity> fetchConsumerDetailsByName(Long orgId, String name) {
		Query query = entityManager.createQuery(
				"select m from TbWtCsmrInfoEntity m where m.csName LIKE CONCAT('%',:name,'%') and m.orgId=:orgId  and m.csCcn is not null and m.isDeleted='N' ");
		query.setParameter("name", name);
		query.setParameter("orgId", orgId);
		query.setMaxResults(25);
//		Query query = entityManager.createNativeQuery(
//				"select * from TB_WT_CSMR_INFO  as m where m.CS_NAME LIKE CONCAT('%',?1,'%')  and m.ORGID=?2  and m.CS_CCN is not null and m.ISDELETED='N'  order by m.ISDELETED desc limit 20");
//		query.setParameter(1, name);
//		query.setParameter(2, orgId);
		
		try {
			return query.getResultList();
		} catch (final Exception e) {
			log.error("Exception in Serching Connection Details:"+name, e);
			throw new FrameworkException("Exception in Serching Connection Details", e);
		}
	}
	
	

	@Override
	public List<TbWtCsmrInfoEntity> fetchConnectionDetailsByBinderNumber(Long binderNumber,Long locId) {
		Query query = entityManager.createQuery(QueryConstants.helpDesk.FETCH_CONNECTION_DETAILS_BY_BINDERNUMBER);
		query.setParameter("binderNumber", binderNumber);
		query.setParameter("locId", locId);
		
		try {
			return query.getResultList();
		} catch (final Exception e) {
			log.error("Exception in Serching Connection Details:"+binderNumber, e);
			throw new FrameworkException("Exception in Serching Connection Details", e);
		}
	}
	
	@Override
	public List<TbWtCsmrInfoEntity> fetchConsumerDetailsByNameORaddress(Long orgId, String name,String address) {
		/*Query query = entityManager.createQuery(
				"select m from TbWtCsmrInfoEntity m"
				+ "  TbWtCsmrAddEntity  ad  where ad.csAddressLine1 LIKE CONCAT('%',:address,'%') OR ad.csAddressLine2 LIKE CONCAT('%',:address,'%') OR ad.csAddressLine3 LIKE CONCAT('%',:address,'%')"
				+ "   OR ad.csAddressLine4 LIKE CONCAT('%',:address,'%') OR m.csName LIKE CONCAT('%',:name,'%')  and m.orgId=:orgId  and m.csCcn is not null and m.isDeleted='N'   ");*/
		Query query = entityManager.createQuery(
				"select m from TbWtCsmrInfoEntity m  where m.orgId=:orgId and m.isDeleted='N' and   m.csIdn IN ("
				+ " select ad.csIdn from TbWtCsmrAddEntity  ad  where ad.csAddressLine1 LIKE CONCAT('%',:address,'%') OR ad.csAddressLine2 LIKE CONCAT('%',:address,'%') OR ad.csAddressLine3 LIKE CONCAT('%',:address,'%')"
				+ "   OR ad.csAddressLine4 LIKE CONCAT('%',:address,'%') and ad.orgId=:orgId   )  ");
		//query.setParameter("name", name);
		query.setParameter("orgId", orgId);
		query.setParameter("address",address);
		query.setMaxResults(50);
//		Query query = entityManager.createNativeQuery(
//				"select * from TB_WT_CSMR_INFO  as m where m.CS_NAME LIKE CONCAT('%',?1,'%')  and m.ORGID=?2  and m.CS_CCN is not null and m.ISDELETED='N'  order by m.ISDELETED desc limit 20");
//		query.setParameter(1, name);
//		query.setParameter(2, orgId);
		
		try {
			return query.getResultList();
		} catch (final Exception e) {
			log.error("Exception in Serching Connection Details:"+name, e);
			throw new FrameworkException("Exception in Serching Connection Details", e);
		}
	}
	
	
	@Override
	public Object fetchBillidDetails(Long bmIdno) {
		Object results = null;
		List<Object> resultList =null;
		final Query query = createNativeQuery("select BILL_DATE from report_merge_duplicate_bill where BILLID=:bmIdno");
		query.setParameter("bmIdno",bmIdno.toString());
		try {
		    resultList = query.getResultList();
                    if(!resultList.isEmpty())results =resultList.get(0);
		} catch (final Exception e) {
			log.error("Exception in fetch Bill ID Details :" + bmIdno);
			/*throw new FrameworkException("Exception in fetch Adjustment Excess Payement Details In Connection:", e);*/
		}
		return results;

	}
	
	@Override
	public Object fetchDuplicateBillDetails(Long bmIdno) {
		Object results = null;
		List<Object> resultList =null;
		final Query query = createNativeQuery("select DB_BILL_ID from abm_duplicate_bill where DB_BILL_ID=:bmIdno");
		query.setParameter("bmIdno",bmIdno.toString());
		try {
		    resultList = query.getResultList();
	                  if(!resultList.isEmpty())results =resultList.get(0);
		} catch (final Exception e) {
			log.error("fetchDuplicateBillDetails() -> Duplicate Bill Details not found in abm_duplicate_bill for Bill ID == " + bmIdno);
			/*throw new FrameworkException("Exception in fetch Adjustment Excess Payement Details In Connection:", e);*/
		}
		return results;

	}
	
	@Override
	public Object fetchDuplicateBillNewDetails(Long bmIdno) {
		Object results = null;
		List<Object> resultList =null;
		final Query query = createNativeQuery("select DB_BILL_ID from abm_duplicate_bill_new where DB_BILL_ID=:bmIdno");
		query.setParameter("bmIdno",bmIdno.toString());
		try {
		    resultList = query.getResultList();
		  if(!resultList.isEmpty())results =resultList.get(0);
		} catch (final Exception e) {
			log.error("No Bill ID found in bill table :" + bmIdno);
			/*throw new FrameworkException("Exception in fetch Adjustment Excess Payement Details In Connection:", e);*/
		}
		return results;

	}
	
	
	
	@Override
        public Object fetchNewDuplicateBillDetails(Long bmIdno) {
                Object results = null;
                List<Object> resultList =null;
                final Query query = createNativeQuery("select BM_BILLDT from tb_wt_bill_mas where BM_IDNO=:bmIdno");
                query.setParameter("bmIdno",bmIdno);
                try {
                    resultList = query.getResultList();
                    if(!resultList.isEmpty())results =resultList.get(0);
                } catch (final Exception e) {
                        log.error("No Bill ID found in bill table :" + bmIdno);
                        /*throw new FrameworkException("Exception in fetch Adjustment Excess Payement Details In Connection:", e);*/
                }
                return results;

        }

    /* (non-Javadoc)
     *   Replacing fetchDepositRegisterDetails union query into five subqueries as said by shamik (performance issue)
     *   #Defect 116412: Applied union on query1 & query2 to eliminate duplicate result as said by shamik
     *   #Enhancement #131383 - Only deposit Tax Id requried
     */
    @Override
    public List<Object[]> fetchDepositRegisterDetailsQuery1(String csCcn) {
        List<Object[]> result = null;
        final Query query = createNativeQuery("(SELECT CCN_NUMBER, RECEIPT_CODE, RECEIPT_DATE, RECEIPT_AMOUNT,   \r\n" + 
                "                SECURITY_DEPOSIT_AMT, TEMP_DEPOSIT_AMT, EXCESS_PAYMENT, A50P_DISPUTE,   \r\n" + 
                "                EXCESS_THROUGH_ADJ,   \r\n" + 
                "                IS_CHARGE_BACK,   \r\n" + 
                "                (SELECT C.ACCT_FICO_CODE FROM tb_tax_mas C WHERE C.TAX_ID=SBD_ACCT_ID) GL_CODE,   \r\n" + 
                "                (SELECT C.TAX_DESC FROM tb_tax_mas C WHERE C.TAX_ID=SBD_ACCT_ID) ACCT_DESC,   \r\n" + 
                "                (select distinct isadjustment from tb_wt_refund_deposit_adjustment c left join tb_wt_refund_deposite_mst a on  a.REF_DEP_SR_ID=c.abm_adjustment_rd_sr_id \r\n" + 
                "                left join tb_wt_refund_deposit d on a.REF_DEP_SR_ID = d.ABM_RD_SR_ID left join  tb_receipt_mas b on a.REF_DEP_RECEIPT_ID=b.rm_rcptid   \r\n" + 
                "                where (ISAPPROVED is null or ISAPPROVED='A') and d.ABM_RD_CCN_ID=(select cs_id from tb_wt_csmr_info where cs_ccn=:csCcn)) Adjustment ,  \r\n" + 
                "                (select case when count(1)>0 then 'Y' else 'N' end   \r\n" + 
                "                from tb_wt_refund_deposit_ref c  left join tb_wt_refund_deposite_mst a on REF_DEP_SR_ID=ABM_RD_SRID  \r\n" + 
                "                left join tb_receipt_mas b on a.REF_DEP_RECEIPT_ID=b.rm_rcptid  \r\n" + 
                "                where  REF_DEP_APPROVED='N' and REF_DEP_CCN_ID=(select cs_id from tb_wt_csmr_info where cs_ccn=:csCcn))  Refund  ,ADJ_REFUND_TBD_AMOUNT \r\n" + 
                "                FROM ( SELECT cm.CS_CCN CCN_NUMBER, R.RM_RCPTNO RECEIPT_CODE, R.RM_DATE RECEIPT_DATE,   \r\n" + 
                "                R.RM_AMOUNT RECEIPT_AMOUNT, SD.TAX_ID SBD_ACCT_ID,   \r\n" + 
                "                (CASE WHEN SD.TAX_ID=22 THEN SD.TBD_AMOUNT ELSE 0 END ) SECURITY_DEPOSIT_AMT,   \r\n" + 
                "                (CASE WHEN SD.TAX_ID=25 THEN SD.TBD_AMOUNT ELSE 0 END ) TEMP_DEPOSIT_AMT,   \r\n" + 
                "                (CASE WHEN SD.TAX_ID=30 THEN SD.TBD_AMOUNT ELSE 0 END ) EXCESS_PAYMENT,   \r\n" + 
                "                (CASE WHEN SD.TAX_ID=85 THEN SD.TBD_AMOUNT ELSE 0 END) A50P_DISPUTE,   \r\n" + 
                "                CAST(0 AS DECIMAL) EXCESS_THROUGH_ADJ,   \r\n" + 
                "                cm.cs_id,   \r\n" + 
                "                ' ' IS_CHARGE_BACK,\r\n" + 
                "                SD.ADJ_REFUND_TBD_AMOUNT\r\n" + 
                "                FROM   \r\n" + 
                "                tb_wt_csmr_info CM,   \r\n" + 
                "                tb_bill_mas SB,   \r\n" + 
                "                tb_bill_det SD,   \r\n" + 
                "                tb_receipt_mas R,   \r\n" + 
                "                tb_tax_mas AC ,   \r\n" + 
                "                tb_receipt_mode md   \r\n" + 
                "                WHERE   \r\n" + 
                "                cm.CS_CCN_IDN_ID = SB.APM_APPLICATION_ID AND   \r\n" + 
                "                coalesce(RECEIPT_DEL_FLAG,'N')='N' and   \r\n" + 
                "                SB.BM_ID=SD.BM_ID and   \r\n" + 
                "                R.RM_RCPTID=md.RM_RCPTID and   \r\n" + 
                "                SB.RECEIPT_ID = R.RM_RCPTID AND   \r\n" + 
                "                sd.TAX_ID=ac.TAX_ID and   \r\n" + 
                "                SB.RECEIPT_ID IS NOT NULL AND   \r\n" + 
                "                md.RD_SR_CHK_DIS is null AND   \r\n" + 
                "                AC.TAX_ID in (22,25,30,85) AND   \r\n" + 
                "                SD.ISDELETED='N' AND   \r\n" + 
                "                CM.CS_CCN =:csCcn AND   \r\n" + 
                "                CM.ISDELETED='N'   \r\n" + 
                "                group by CM.CS_CCN, CM.CS_NAME, R.RM_RCPTNO, R.RM_DATE,   \r\n" + 
                "                RM_AMOUNT, SD.TAX_ID, TBD_AMOUNT, cs_id,IS_CHARGE_BACK,ADJ_REFUND_TBD_AMOUNT  ) tbl2   \r\n" + 
                "                gROUP BY CCN_NUMBER,RECEIPT_CODE,RECEIPT_DATE,RECEIPT_AMOUNT,SBD_ACCT_ID,SECURITY_DEPOSIT_AMT,TEMP_DEPOSIT_AMT,EXCESS_PAYMENT,A50P_DISPUTE,EXCESS_THROUGH_ADJ,IS_CHARGE_BACK   ,ADJ_REFUND_TBD_AMOUNT\r\n" + 
                "                 ORDER BY CCN_NUMBER)   \r\n" + 
                "                   \r\n" + 
                "                 UNION   \r\n" + 
                "                   \r\n" + 
                "                SELECT CCN_NUMBER, RECEIPT_CODE, RECEIPT_DATE, RECEIPT_AMOUNT,   \r\n" + 
                "                SECURITY_DEPOSIT_AMT, TEMP_DEPOSIT_AMT, EXCESS_PAYMENT, A50P_DISPUTE,   \r\n" + 
                "                EXCESS_THROUGH_ADJ,   \r\n" + 
                "                IS_CHARGE_BACK,   \r\n" + 
                "                (SELECT C.ACCT_FICO_CODE FROM tb_tax_mas C WHERE C.TAX_ID=SBD_ACCT_ID) GL_CODE,   \r\n" + 
                "                (SELECT C.TAX_DESC FROM tb_tax_mas C WHERE C.TAX_ID=SBD_ACCT_ID) ACCT_DESC,   \r\n" + 
                "                (select distinct isadjustment from tb_wt_refund_deposit_adjustment c left join tb_wt_refund_deposite_mst a on  a.REF_DEP_SR_ID=c.abm_adjustment_rd_sr_id \r\n" + 
                "                left join tb_wt_refund_deposit d on a.REF_DEP_SR_ID = d.ABM_RD_SR_ID left join  tb_receipt_mas b on a.REF_DEP_RECEIPT_ID=b.rm_rcptid   \r\n" + 
                "                where (ISAPPROVED is null or ISAPPROVED='A') and d.ABM_RD_CCN_ID=(select cs_id from tb_wt_csmr_info where cs_ccn=:csCcn)) Adjustment ,  \r\n" + 
                "                (select case when count(1)>0 then 'Y' else 'N' end   \r\n" + 
                "                from tb_wt_refund_deposit_ref c  left join tb_wt_refund_deposite_mst a on REF_DEP_SR_ID=ABM_RD_SRID  \r\n" + 
                "                left join tb_receipt_mas b on a.REF_DEP_RECEIPT_ID=b.rm_rcptid  \r\n" + 
                "                where  REF_DEP_APPROVED='N' and REF_DEP_CCN_ID=(select cs_id from tb_wt_csmr_info where cs_ccn=:csCcn))  Refund,ADJ_REFUND_TBD_AMOUNT   \r\n" + 
                "                FROM ( \r\n" + 
                "                SELECT   \r\n" + 
                "                cm.CS_CCN CCN_NUMBER,   \r\n" + 
                "                R.RM_RCPTNO RECEIPT_CODE,   \r\n" + 
                "                R.RM_DATE RECEIPT_DATE,   \r\n" + 
                "                R.RM_AMOUNT RECEIPT_AMOUNT,   \r\n" + 
                "                SD.TAX_ID SBD_ACCT_ID,   \r\n" + 
                "                (CASE WHEN SD.TAX_ID=22 THEN SD.TBD_AMOUNT ELSE 0 END ) SECURITY_DEPOSIT_AMT,   \r\n" + 
                "                (CASE WHEN SD.TAX_ID=25 THEN SD.TBD_AMOUNT ELSE 0 END ) TEMP_DEPOSIT_AMT,   \r\n" + 
                "                (CASE WHEN SD.TAX_ID=30 THEN SD.TBD_AMOUNT ELSE 0 END ) EXCESS_PAYMENT,   \r\n" + 
                "                (CASE WHEN SD.TAX_ID=85 THEN SD.TBD_AMOUNT ELSE 0 END) A50P_DISPUTE,   \r\n" + 
                "                CAST(0 AS DECIMAL) EXCESS_THROUGH_ADJ,   \r\n" + 
                "                cm.cs_id,   \r\n" + 
                "                ' ' IS_CHARGE_BACK ,\r\n" + 
                "                SD.ADJ_REFUND_TBD_AMOUNT\r\n" + 
                "                FROM   \r\n" + 
                "                (select cs_id,cs_ccn,cs_name from tb_wt_csmr_info where CS_CCN =:csCcn   \r\n" + 
                "                and ISDELETED='N') CM,   \r\n" + 
                "                tb_bill_mas SB,   \r\n" + 
                "                tb_bill_det SD,   \r\n" + 
                "                tb_receipt_mas R,   \r\n" + 
                "                tb_tax_mas AC ,   \r\n" + 
                "                tb_receipt_mode md   \r\n" + 
                "                WHERE   \r\n" + 
                "                cm.cs_id = SB.CM_REFNO AND   \r\n" + 
                "                coalesce(RECEIPT_DEL_FLAG,'N')='N' and   \r\n" + 
                "                SB.BM_ID=SD.BM_ID and   \r\n" + 
                "                SB.RECEIPT_ID = R.RM_RCPTID AND   \r\n" + 
                "                sd.TAX_ID=ac.TAX_ID and   \r\n" + 
                "                R.RM_RCPTID=md.RM_RCPTID and   \r\n" + 
                "                SB.RECEIPT_ID IS NOT NULL AND   \r\n" + 
                "                AC.TAX_ID in (22,25,30,85) AND   \r\n" + 
                "                SD.ISDELETED='N' and md.RD_SR_CHK_DIS is null   \r\n" + 
                "                group by CM.CS_CCN, CM.CS_NAME, R.RM_RCPTNO, R.RM_DATE, RM_AMOUNT,SD.TAX_ID, TBD_AMOUNT, cs_id,IS_CHARGE_BACK,ADJ_REFUND_TBD_AMOUNT  ) tbl2   \r\n" + 
                "                gROUP BY CCN_NUMBER,RECEIPT_CODE,RECEIPT_DATE,RECEIPT_AMOUNT,SBD_ACCT_ID,SECURITY_DEPOSIT_AMT,TEMP_DEPOSIT_AMT,EXCESS_PAYMENT,A50P_DISPUTE,EXCESS_THROUGH_ADJ,IS_CHARGE_BACK,ADJ_REFUND_TBD_AMOUNT");
        query.setParameter("csCcn", csCcn);
        try {
                result = query.getResultList();
        } catch (final Exception e) {
                log.error("Exception in Serching Deposite Register Details query 1:"+csCcn, e);
                throw new FrameworkException("Exception in Serching Deposite Register Details query 1:", e);
        }
        return result;
    }

    /* (non-Javadoc)
     *  Replacing fetchDepositRegisterDetails union query into five subqueries as said by shamik
     *  #Enhancement #131383 - Only deposit Tax Id requried
     */
    /*
    @Override
    public List<Object[]> fetchDepositRegisterDetailsQuery2(String csCcn) {
        List<Object[]> result = null;
        final Query query = createNativeQuery("SELECT CCN_NUMBER, RECEIPT_CODE, RECEIPT_DATE, RECEIPT_AMOUNT,\r\n" + 
                "                SECURITY_DEPOSIT_AMT, TEMP_DEPOSIT_AMT, EXCESS_PAYMENT, OTHER_PAYMENT,\r\n" + 
                "                EXCESS_THROUGH_ADJ,\r\n" + 
                "                (SELECT C.ACCT_FICO_CODE FROM tb_tax_mas C WHERE C.TAX_ID=SBD_ACCT_ID) GL_CODE,\r\n" + 
                "                (SELECT C.TAX_DESC FROM tb_tax_mas C WHERE C.TAX_ID=SBD_ACCT_ID) ACCT_DESC,\r\n" + 
                "                (select isadjustment from tb_wt_refund_deposit where (ISAPPROVED is null or ISAPPROVED='A')\r\n" + 
                "                 and ABM_RD_CCN_ID=(select cs_id from tb_wt_csmr_info where cs_ccn=:csCcn) ) Adjustment,\r\n" + 
                "                (select case when count(1)>0 then 'Y' else 'N' end from tb_wt_refund_deposite_mst a,tb_receipt_mas b where a.REF_DEP_RECEIPT_ID=b.rm_rcptid\r\n" + 
                "                and b.rm_rcptno=tbl2.RECEIPT_CODE\r\n" + 
                "                 and REF_DEP_APPROVED='N' and REF_DEP_CCN_ID=(select cs_id from tb_wt_csmr_info where cs_ccn=:csCcn)) Refund\r\n" + 
                "                FROM (               \r\n" + 
                "                SELECT\r\n" + 
                "                cm.CS_CCN CCN_NUMBER,\r\n" + 
                "                R.RM_RCPTNO RECEIPT_CODE,\r\n" + 
                "                R.RM_DATE RECEIPT_DATE,\r\n" + 
                "                R.RM_AMOUNT RECEIPT_AMOUNT,\r\n" + 
                "                SD.TAX_ID SBD_ACCT_ID,\r\n" + 
                "                (CASE WHEN SD.TAX_ID=22 THEN SD.TBD_AMOUNT ELSE 0 END ) SECURITY_DEPOSIT_AMT,\r\n" + 
                "                (CASE WHEN SD.TAX_ID=25 THEN SD.TBD_AMOUNT ELSE 0 END ) TEMP_DEPOSIT_AMT,\r\n" + 
                "                (CASE WHEN SD.TAX_ID=30 THEN SD.TBD_AMOUNT ELSE 0 END ) EXCESS_PAYMENT,\r\n" + 
                "                (CASE WHEN SD.TAX_ID NOT IN (22,25,30) THEN SD.TBD_AMOUNT ELSE 0 END) OTHER_PAYMENT,\r\n" + 
                "                CAST(0 AS DECIMAL) EXCESS_THROUGH_ADJ,\r\n" + 
                "                cm.cs_id\r\n" + 
                "                FROM\r\n" + 
                "                (select cs_id,cs_ccn,cs_name from tb_wt_csmr_info where CS_CCN =:csCcn \r\n" + 
                "                and ISDELETED='N') CM,\r\n" + 
                "                tb_bill_mas SB,\r\n" + 
                "                tb_bill_det SD,\r\n" + 
                "                tb_receipt_mas R,\r\n" + 
                "                tb_tax_mas AC ,\r\n" + 
                "                tb_receipt_mode md\r\n" + 
                "                WHERE\r\n" + 
                "                cm.cs_id = SB.CM_REFNO AND\r\n" + 
                "                coalesce(RECEIPT_DEL_FLAG,'N')='N' and\r\n" + 
                "                SB.BM_ID=SD.BM_ID and\r\n" + 
                "                SB.RECEIPT_ID = R.RM_RCPTID AND\r\n" + 
                "                sd.TAX_ID=ac.TAX_ID and\r\n" + 
                "                R.RM_RCPTID=md.RM_RCPTID and\r\n" + 
                "                SB.RECEIPT_ID IS NOT NULL AND\r\n" + 
                "                -- AC.TAX_ID in (22,25,30) AND\r\n" + 
                "                SD.ISDELETED='N' and md.RD_SR_CHK_DIS is null\r\n" + 
                "                group by CM.CS_CCN, CM.CS_NAME, R.RM_RCPTNO, R.RM_DATE, RM_AMOUNT,SD.TAX_ID, TBD_AMOUNT, cs_id  ) tbl2\r\n" + 
                "                gROUP BY CCN_NUMBER,RECEIPT_CODE,RECEIPT_DATE,RECEIPT_AMOUNT,SBD_ACCT_ID,SECURITY_DEPOSIT_AMT,TEMP_DEPOSIT_AMT,EXCESS_PAYMENT,OTHER_PAYMENT,EXCESS_THROUGH_ADJ;");
        query.setParameter("csCcn", csCcn);
        try {
                result = query.getResultList();
        } catch (final Exception e) {
                log.error("Exception in Serching Deposite Register Details query 2:"+csCcn, e);
                throw new FrameworkException("Exception in Serching Deposite Register Details query 2:", e);
        }
        return result;
    }*/

    /* (non-Javadoc)
     * Replacing fetchDepositRegisterDetails union query into five subqueries as said by shamik
     * #Enhancement #131383 - Only deposit Tax Id requried
     */
    @Override
    public List<Object[]> fetchDepositRegisterDetailsQuery3(String csCcn) {
        List<Object[]> result = null;
        final Query query = createNativeQuery("SELECT CCN_NUMBER, RECEIPT_CODE, RECEIPT_DATE, RECEIPT_AMOUNT,  \r\n" + 
                "SECURITY_DEPOSIT_AMT, TEMP_DEPOSIT_AMT, EXCESS_PAYMENT, A50P_DISPUTE,  \r\n" + 
                "EXCESS_THROUGH_ADJ,  \r\n" + 
                "IS_CHARGE_BACK,  \r\n" + 
                "(SELECT C.ACCT_FICO_CODE FROM tb_tax_mas C WHERE C.TAX_ID=SBD_ACCT_ID) GL_CODE,  \r\n" + 
                "(SELECT C.TAX_DESC FROM tb_tax_mas C WHERE C.TAX_ID=SBD_ACCT_ID) ACCT_DESC,  \r\n" + 
                "(select distinct isadjustment from tb_wt_refund_deposit_adjustment c left join tb_wt_refund_deposite_mst a on  a.REF_DEP_SR_ID=c.abm_adjustment_rd_sr_id\r\n" + 
                "left join tb_wt_refund_deposit d on a.REF_DEP_SR_ID = d.ABM_RD_SR_ID left join  tb_receipt_mas b on a.REF_DEP_RECEIPT_ID=b.rm_rcptid  \r\n" + 
                "where (ISAPPROVED is null or ISAPPROVED='A') and d.ABM_RD_CCN_ID=(select cs_id from tb_wt_csmr_info where cs_ccn=:csCcn)) Adjustment , \r\n" + 
                "(select case when count(1)>0 then 'Y' else 'N' end  \r\n" + 
                "from tb_wt_refund_deposit_ref c  left join tb_wt_refund_deposite_mst a on REF_DEP_SR_ID=ABM_RD_SRID \r\n" + 
                "left join tb_receipt_mas b on a.REF_DEP_RECEIPT_ID=b.rm_rcptid \r\n" + 
                "where  REF_DEP_APPROVED='N' and REF_DEP_CCN_ID=(select cs_id from tb_wt_csmr_info where cs_ccn=:csCcn))  Refund,CAST(0 AS DECIMAL) ADJ_REFUND_TBD_AMOUNT  \r\n" + 
                "FROM (  \r\n" + 
                "select tbl1.* from (  \r\n" + 
                "SELECT  \r\n" + 
                "cm.CS_CCN CCN_NUMBER,  \r\n" + 
                "' ' RECEIPT_CODE,  \r\n" + 
                "' ' RECEIPT_DATE,  \r\n" + 
                "CAST(0 AS DECIMAL) RECEIPT_AMOUNT,  \r\n" + 
                "(select TAX_ID from tb_tax_mas where TAX_ID =30)SBD_ACCT_ID,  \r\n" + 
                "CAST(0 AS DECIMAL) SECURITY_DEPOSIT_AMT,  \r\n" + 
                "CAST(0 AS DECIMAL) TEMP_DEPOSIT_AMT,  \r\n" + 
                "CAST(0 AS DECIMAL) EXCESS_PAYMENT,  \r\n" + 
                "CAST(0 AS DECIMAL) A50P_DISPUTE,  \r\n" + 
                "(SELECT SUM(ifnull(EX.EXC_AMT,0)) FROM tb_wt_excess_amt EX where EX.CS_IDN=cm.cs_id GROUP BY EX.CS_IDN) EXCESS_THROUGH_ADJ,  \r\n" + 
                "cm.cs_id ccn_id,  \r\n" + 
                "' ' IS_CHARGE_BACK  \r\n" + 
                "FROM  \r\n" + 
                "tb_wt_csmr_info cm  \r\n" + 
                "WHERE  \r\n" + 
                "cm.CS_CCN =:csCcn  \r\n" + 
                "GROUP BY  \r\n" + 
                "CM.CS_CCN,  \r\n" + 
                "CM.CS_NAME,  \r\n" + 
                "cm.cs_id  \r\n" + 
                ") tbl1  \r\n" + 
                "where tbl1.EXCESS_THROUGH_ADJ!=0  ) tbl2  \r\n" + 
                "gROUP BY CCN_NUMBER,RECEIPT_CODE,RECEIPT_DATE,RECEIPT_AMOUNT,SBD_ACCT_ID,SECURITY_DEPOSIT_AMT,TEMP_DEPOSIT_AMT,EXCESS_PAYMENT,A50P_DISPUTE,EXCESS_THROUGH_ADJ,IS_CHARGE_BACK  \r\n" + 
                "ORDER BY CCN_NUMBER");
        query.setParameter("csCcn", csCcn);
        try {
                result = query.getResultList();
        } catch (final Exception e) {
                log.error("Exception in Serching Deposite Register Details query 3:"+csCcn, e);
                throw new FrameworkException("Exception in Serching Deposite Register Details query 3:", e);
        }
        return result;
    }

    /* (non-Javadoc)
     *  Replacing fetchDepositRegisterDetails union query into five subqueries as said by shamik
     *  #Enhancement #131383 - Only deposit Tax Id requried
     */
    @Override
    public List<Object[]> fetchDepositRegisterDetailsQuery4(String csCcn) {
        List<Object[]> result = null;
        final Query query = createNativeQuery("SELECT CCN_NUMBER, RECEIPT_CODE, RECEIPT_DATE, RECEIPT_AMOUNT,  \r\n" + 
                "SECURITY_DEPOSIT_AMT, TEMP_DEPOSIT_AMT, EXCESS_PAYMENT, A50P_DISPUTE,  \r\n" + 
                "EXCESS_THROUGH_ADJ,\r\n" + 
                "IS_CHARGE_BACK,  \r\n" + 
                "(SELECT C.ACCT_FICO_CODE FROM tb_tax_mas C WHERE C.TAX_ID=SBD_ACCT_ID) GL_CODE,  \r\n" + 
                "(SELECT C.TAX_DESC FROM tb_tax_mas C WHERE C.TAX_ID=SBD_ACCT_ID) ACCT_DESC,  \r\n" + 
                "(select distinct isadjustment from tb_wt_refund_deposit_adjustment c left join tb_wt_refund_deposite_mst a on  a.REF_DEP_SR_ID=c.abm_adjustment_rd_sr_id\r\n" + 
                "left join tb_wt_refund_deposit d on a.REF_DEP_SR_ID = d.ABM_RD_SR_ID left join  tb_receipt_mas b on a.REF_DEP_RECEIPT_ID=b.rm_rcptid  \r\n" + 
                "where (ISAPPROVED is null or ISAPPROVED='A') and d.ABM_RD_CCN_ID=(select cs_id from tb_wt_csmr_info where cs_ccn=:csCcn)) Adjustment , \r\n" + 
                "(select case when count(1)>0 then 'Y' else 'N' end  \r\n" + 
                "from tb_wt_refund_deposit_ref c  left join tb_wt_refund_deposite_mst a on REF_DEP_SR_ID=ABM_RD_SRID \r\n" + 
                "left join tb_receipt_mas b on a.REF_DEP_RECEIPT_ID=b.rm_rcptid \r\n" + 
                "where  REF_DEP_APPROVED='N' and REF_DEP_CCN_ID=(select cs_id from tb_wt_csmr_info where cs_ccn=:csCcn))  Refund,CAST(0 AS DECIMAL) ADJ_REFUND_TBD_AMOUNT  \r\n" + 
                "FROM ( \r\n" + 
                "SELECT cm.CS_CCN CCN_NUMBER, R.RM_RCPTNO RECEIPT_CODE, R.RM_DATE RECEIPT_DATE,  \r\n" + 
                "R.RM_AMOUNT RECEIPT_AMOUNT, ac.TAX_ID SBD_ACCT_ID,  \r\n" + 
                "(CASE WHEN ac.TAX_ID=22 THEN D.RF_FEEAMOUNT ELSE 0 END ) SECURITY_DEPOSIT_AMT,  \r\n" + 
                "(CASE WHEN ac.TAX_ID=25 THEN D.RF_FEEAMOUNT ELSE 0 END ) TEMP_DEPOSIT_AMT,  \r\n" + 
                "(CASE WHEN ac.TAX_ID=30 THEN D.RF_FEEAMOUNT ELSE 0 END ) EXCESS_PAYMENT,  \r\n" + 
                "(CASE WHEN ac.TAX_ID=85 THEN D.RF_FEEAMOUNT ELSE 0 END) A50P_DISPUTE,  \r\n" + 
                "CAST(0 AS DECIMAL) EXCESS_THROUGH_ADJ,  \r\n" + 
                "cm.cs_id ,  \r\n" + 
                "case when D.tax_id = 30 then  md.IS_CHARGE_BACK else ' ' end as IS_CHARGE_BACK  \r\n" + 
                "FROM  \r\n" + 
                "tb_wt_csmr_info CM,  \r\n" + 
                "tb_receipt_mas R,tb_receipt_det D, tb_receipt_mode md,  \r\n" + 
                "tb_tax_mas AC  \r\n" + 
                "WHERE  \r\n" + 
                "D.RM_RCPTID = R.RM_RCPTID AND  \r\n" + 
                "coalesce(RECEIPT_DEL_FLAG,'N')='N' and  \r\n" + 
                "md.RM_RCPTID = R.RM_RCPTID AND  \r\n" + 
                "D.TAX_ID=ac.TAX_ID and  \r\n" + 
                "AC.TAX_ID in (30) AND  \r\n" + 
                "CM.CS_CCN =:csCcn AND  \r\n" + 
                "CM.ISDELETED='N' and md.RD_SR_CHK_DIS is null  \r\n" + 
                "and ADDITIONAL_REF_NO =cast(cs_id as char)  \r\n" + 
                "AND CM.CS_ID = MD.RD_CCN_ID  \r\n" + 
                "group by CM.CS_CCN, CM.CS_NAME, R.RM_RCPTNO,R.RM_AMOUNT, ac.TAX_ID,R.RM_DATE,RF_FEEAMOUNT, cs_id,IS_CHARGE_BACK  ) tbl2  \r\n" + 
                "GROUP BY CCN_NUMBER,RECEIPT_CODE,RECEIPT_DATE,RECEIPT_AMOUNT,SBD_ACCT_ID,SECURITY_DEPOSIT_AMT,TEMP_DEPOSIT_AMT,EXCESS_PAYMENT,A50P_DISPUTE,EXCESS_THROUGH_ADJ,IS_CHARGE_BACK  \r\n" + 
                "ORDER BY CCN_NUMBER");
        query.setParameter("csCcn", csCcn);
        try {
                result = query.getResultList();
        } catch (final Exception e) {
                log.error("Exception in Serching Deposite Register Details query 4:"+csCcn, e);
                throw new FrameworkException("Exception in Serching Deposite Register Details query 4:", e);
        }
        return result;
    }

    /* (non-Javadoc)
     *  Replacing fetchDepositRegisterDetails union query into five subqueries as said by shamik
     *  #Enhancement #131383 - Only deposit Tax Id requried
     */
    @Override
    public List<Object[]> fetchDepositRegisterDetailsQuery5(String csCcn) {
        List<Object[]> result = null;
        final Query query = createNativeQuery("SELECT CCN_NUMBER, RECEIPT_CODE, RECEIPT_DATE, RECEIPT_AMOUNT,\r\n" + 
                "SECURITY_DEPOSIT_AMT, TEMP_DEPOSIT_AMT, EXCESS_PAYMENT, A50P_DISPUTE,\r\n" + 
                "EXCESS_THROUGH_ADJ,\r\n" + 
                "IS_CHARGE_BACK,  \r\n" + 
                "(SELECT C.ACCT_FICO_CODE FROM tb_tax_mas C WHERE C.TAX_ID=SBD_ACCT_ID) GL_CODE,\r\n" + 
                "(SELECT C.TAX_DESC FROM tb_tax_mas C WHERE C.TAX_ID=SBD_ACCT_ID) ACCT_DESC,\r\n" + 
                "(select distinct isadjustment from tb_wt_refund_deposite_mst a left join tb_receipt_mas b on a.REF_DEP_RECEIPT_ID=b.rm_rcptid\r\n" + 
                "left join tb_wt_refund_deposit_adjustment c on a.REF_DEP_SR_ID=c.abm_adjustment_rd_sr_id left join tb_wt_refund_deposit d on a.REF_DEP_SR_ID = d.ABM_RD_SR_ID\r\n" + 
                "where (ISAPPROVED is null or ISAPPROVED='A') and d.ABM_RD_CCN_ID=(select cs_id from tb_wt_csmr_info where cs_ccn=:csCcn)) Adjustment , \r\n" + 
                "(select case when count(1)>0 then 'Y' else 'N' end  \r\n" + 
                "from tb_wt_refund_deposit_ref c  left join tb_wt_refund_deposite_mst a on REF_DEP_SR_ID=ABM_RD_SRID \r\n" + 
                "left join tb_receipt_mas b on a.REF_DEP_RECEIPT_ID=b.rm_rcptid \r\n" + 
                "where  REF_DEP_APPROVED='N' and REF_DEP_CCN_ID=(select cs_id from tb_wt_csmr_info where cs_ccn=:csCcn))  Refund,CAST(0 AS DECIMAL) ADJ_REFUND_TBD_AMOUNT\r\n" + 
                "FROM ( SELECT :csCcn CCN_NUMBER, CM.RCPT_NO AS RECEIPT_CODE,(select rm_date from tb_receipt_mas where RM_RCPTNO=CM.RCPT_NO) AS RECEIPT_DATE,\r\n" + 
                "CAST(0 AS DECIMAL) RECEIPT_AMOUNT, 22 SBD_ACCT_ID,\r\n" + 
                "SECURITY_DEPOSIT SECURITY_DEPOSIT_AMT,\r\n" + 
                "CAST(0 AS DECIMAL) TEMP_DEPOSIT_AMT,\r\n" + 
                "CAST(0 AS DECIMAL) EXCESS_PAYMENT,\r\n" + 
                "CAST(0 AS DECIMAL) A50P_DISPUTE,\r\n" + 
                "CAST(0 AS DECIMAL) EXCESS_THROUGH_ADJ,\r\n" + 
                "cm.cs_id ,  \r\n" + 
                "' ' IS_CHARGE_BACK  \r\n" + 
                "FROM\r\n" + 
                "tb_wt_csmr_info CM where\r\n" + 
                "CM.CS_CCN =:csCcn AND SECURITY_DEPOSIT IS NOT NULL AND\r\n" + 
                "CM.ISDELETED='N') tbl2\r\n" + 
                "gROUP BY CCN_NUMBER,RECEIPT_CODE,RECEIPT_DATE,RECEIPT_AMOUNT,SBD_ACCT_ID,SECURITY_DEPOSIT_AMT,TEMP_DEPOSIT_AMT,EXCESS_PAYMENT,A50P_DISPUTE,EXCESS_THROUGH_ADJ,IS_CHARGE_BACK  \r\n" + 
                "ORDER BY CCN_NUMBER");
        query.setParameter("csCcn", csCcn);
        try {
                result = query.getResultList();
        } catch (final Exception e) {
                log.error("Exception in Serching Deposite Register Details query 5:"+csCcn, e);
                throw new FrameworkException("Exception in Serching Deposite Register Details query 5:", e);
        }
        return result;
    }
    
    @Override
    public List<Object[]> fetchDepositRegisterDetailsQuery6(String csCcn) {
        List<Object[]> result = null;
        final Query query = createNativeQuery("SELECT CCN_NUMBER, RECEIPT_CODE, RECEIPT_DATE, RECEIPT_AMOUNT,   \r\n" + 
                "                SECURITY_DEPOSIT_AMT, TEMP_DEPOSIT_AMT, EXCESS_PAYMENT, A50P_DISPUTE,   \r\n" + 
                "                EXCESS_THROUGH_ADJ,   \r\n" + 
                "                IS_CHARGE_BACK,   \r\n" + 
                "                (SELECT C.ACCT_FICO_CODE FROM tb_tax_mas C WHERE C.TAX_ID=SBD_ACCT_ID) GL_CODE,   \r\n" + 
                "                (SELECT C.TAX_DESC FROM tb_tax_mas C WHERE C.TAX_ID=SBD_ACCT_ID) ACCT_DESC,   \r\n" + 
                "                (select distinct isadjustment from tb_wt_refund_deposit_adjustment c left join tb_wt_refund_deposite_mst a on  a.REF_DEP_SR_ID=c.abm_adjustment_rd_sr_id \r\n" + 
                "                left join tb_wt_refund_deposit d on a.REF_DEP_SR_ID = d.ABM_RD_SR_ID left join  tb_receipt_mas b on a.REF_DEP_RECEIPT_ID=b.rm_rcptid   \r\n" + 
                "                where (ISAPPROVED is null or ISAPPROVED='A') and d.ABM_RD_CCN_ID=(select cs_id from tb_wt_csmr_info where cs_ccn=:csCcn)) Adjustment ,  \r\n" + 
                "                (select case when count(1)>0 then 'Y' else 'N' end   \r\n" + 
                "                from tb_wt_refund_deposit_ref c  left join tb_wt_refund_deposite_mst a on REF_DEP_SR_ID=ABM_RD_SRID  \r\n" + 
                "                left join tb_receipt_mas b on a.REF_DEP_RECEIPT_ID=b.rm_rcptid  \r\n" + 
                "                where  REF_DEP_APPROVED='N' and REF_DEP_CCN_ID=(select cs_id from tb_wt_csmr_info where cs_ccn=:csCcn))  Refund,CAST(0 AS DECIMAL) ADJ_REFUND_TBD_AMOUNT   \r\n" + 
                "                FROM (   \r\n" + 
                "                select tbl1.* from (   \r\n" + 
                "                SELECT   \r\n" + 
                "                cm.CS_CCN CCN_NUMBER,   \r\n" + 
                "                ' ' RECEIPT_CODE,   \r\n" + 
                "                ' ' RECEIPT_DATE,   \r\n" + 
                "                CAST(0 AS DECIMAL) RECEIPT_AMOUNT,   \r\n" + 
                "                (select TAX_ID from tb_tax_mas where TAX_ID =30)SBD_ACCT_ID,   \r\n" + 
                "                CAST(0 AS DECIMAL) SECURITY_DEPOSIT_AMT,   \r\n" + 
                "                CAST(0 AS DECIMAL) TEMP_DEPOSIT_AMT,   \r\n" + 
                "                CAST(0 AS DECIMAL) EXCESS_PAYMENT,   \r\n" + 
                "                CAST(0 AS DECIMAL) A50P_DISPUTE,   \r\n" + 
                "                ((select SUM(ifnull(ref.ABM_RD_AMOUNT_EXC,0)) from tb_wt_refund_deposit_ref ref where  ref.ABM_RD_CCN_ID = cm.cs_id) +\r\n" + 
                "                                (SELECT SUM(ifnull(adj.ABM_ADJUSTMENT_EXCESS_AMT,0)) FROM tb_wt_refund_deposit_adjustment adj where adj.ABM_ADJUSTMENT_CCN_ID=cm.cs_id )) EXCESS_THROUGH_ADJ,   \r\n" + 
                "                cm.cs_id ccn_id,   \r\n" + 
                "                ' ' IS_CHARGE_BACK   \r\n" + 
                "                FROM   \r\n" + 
                "                tb_wt_csmr_info cm   \r\n" + 
                "                WHERE   \r\n" + 
                "                cm.CS_CCN =:csCcn   \r\n" + 
                "                GROUP BY   \r\n" + 
                "                CM.CS_CCN,   \r\n" + 
                "                CM.CS_NAME,   \r\n" + 
                "                cm.cs_id   \r\n" + 
                "                ) tbl1   \r\n" + 
                "                where tbl1.EXCESS_THROUGH_ADJ!=0  ) tbl2   \r\n" + 
                "                gROUP BY CCN_NUMBER,RECEIPT_CODE,RECEIPT_DATE,RECEIPT_AMOUNT,SBD_ACCT_ID,SECURITY_DEPOSIT_AMT,TEMP_DEPOSIT_AMT,EXCESS_PAYMENT,A50P_DISPUTE,EXCESS_THROUGH_ADJ,IS_CHARGE_BACK   \r\n" + 
                "                ORDER BY CCN_NUMBER;\r\n" + 
                "                ");
        query.setParameter("csCcn", csCcn);
        try {
                result = query.getResultList();
        } catch (final Exception e) {
                log.error("Exception in Serching Deposite Register Details query 6 for advanced amount:"+csCcn, e);
                throw new FrameworkException("Exception in Serching Deposite Register Details query 5:", e);
        }
        return result;
    }
    
    @Override
    public MeterReadingEntity getMeterReadingEntity(Integer sizeOfMeter) {
        final Query query = entityManager.createQuery("select p from MeterReadingEntity p where p.sizeOfMeter =?1");
        query.setParameter(1, sizeOfMeter);
       
        final MeterReadingEntity meterReadingEntity = (MeterReadingEntity) query.getSingleResult();

        return meterReadingEntity;
    }
    
	
    @Override
    public List<Object[]> getDepositRegisterForRefundAdjustment(String csCcn) {
        List<Object[]> result = null;
        final Query query = createNativeQuery("select taxId,taxAmnt,adj_excess,adj_sec,adj_other,ref_excess,ref_sec,ref_other from (\r\n" + 
                "select ABM_RD_SR_ID,ABM_RD_CCN_ID,group_concat(REF_DEP_ACCOUNT_CODE) taxId, group_concat(REF_DEP_TAX_AMT) taxAmnt from  tb_wt_refund_deposit a, tb_wt_refund_deposite_mst b where\r\n" + 
                "REF_DEP_CCN_ID=(select cs_id from tb_wt_csmr_info where cs_ccn=:csCcn) and a.ABM_RD_CCN_ID=b.REF_DEP_CCN_ID and a.ISDELETED='N' and a.ABM_RD_SR_ID=b.REF_DEP_SR_ID \r\n" + 
                "GROUP BY  ABM_RD_SR_ID,ABM_RD_CCN_ID ) a              \r\n" + 
                "left join\r\n" + 
                " (select  ABM_ADJUSTMENT_RD_SR_ID,ABM_ADJUSTMENT_CCN_ID,sum(ABM_ADJUSTMENT_EXCESS_AMT) adj_excess , sum(ABM_ADJUSTMENT_SEC_DEP_AMT) adj_sec ,sum(ABM_ADJUSTMENT_TEMP_DEP_AMT) adj_other\r\n" + 
                " from  tb_wt_refund_deposit_adjustment GROUP BY ABM_ADJUSTMENT_CCN_ID,ABM_ADJUSTMENT_RD_SR_ID) b on  b.ABM_ADJUSTMENT_CCN_ID=a.ABM_RD_CCN_ID\r\n" + 
                " and b.ABM_ADJUSTMENT_RD_SR_ID=a.ABM_RD_SR_ID\r\n" + 
                "left join \r\n" + 
                "(select ABM_RD_SRID,ABM_RD_CCN_ID,ABM_RD_AMOUNT_EXC ref_excess,ABM_RD_SEC_DEP_AMNT ref_sec, ABM_RD_AMOUNT ref_other \r\n" + 
                "from  tb_wt_refund_deposit_ref) c  on c.ABM_RD_CCN_ID=a.ABM_RD_CCN_ID\r\n" + 
                " and c.ABM_RD_SRID=a.ABM_RD_SR_ID;");
        query.setParameter("csCcn", csCcn);
        try {
                result = query.getResultList();
        } catch (final Exception e) {
                log.error("Exception in getting refund adjustement data"+csCcn, e);
                throw new FrameworkException("Exception in getting refund adjustement data:", e);
        }
        return result;
    }
    
    @Override
	public List<Object[]> fetchLocDetailByLocId(Long locId,String ccn,String billNumber) {
    	List<Object[]> result = null;
		  LocationMasEntity locationMasEntity=null;
		/*final Query query = entityManager.createNativeQuery("select z1.LOC_PHONE1,z1.LOC_EMAIL,p.LOC_ADDRESS from TB_LOCATION_MAS p join tb_wt_location z1 ON p.loc_id=z1.loc_id WHERE p.loc_id=:locId");*/
		  final Query query = entityManager.createNativeQuery("select z1.LOC_PHONE1,z1.LOC_EMAIL,z.LOC_ADDRESS ward_address,b.cpd_desc meter_size,z.LOC_NAME_ENG Ward,CS_CCN,CS_NAME,concat(if(x1.CS_ADDRESS_LINE1 is null,'',x1.CS_ADDRESS_LINE1),',',\r\n" + 
		  		"if(x1.CS_ADDRESS_LINE2 is null,'',x1.CS_ADDRESS_LINE2),',',if(x1.CS_ADDRESS_LINE3 is null,'',x1.CS_ADDRESS_LINE3),','\r\n" + 
		  		",if(x1.CS_ADDRESS_LINE4 is null,'',x1.CS_ADDRESS_LINE4)) address,CS_COD_DWZID2 binder,CS_COD_DWZID3 folio,\r\n" + 
		  		"MM_MTRNO meter_number,c.cpd_desc meter_make,acm.cycle_displayas bill_cycle,\r\n" + 
		  		"date(tb.BM_FROMDT) BM_FROMDT,date(tb.BM_TODT) BM_TODT\r\n" + 
		  		"from tb_wt_csmr_info x\r\n" + 
		  		"join tb_location_mas z on x.loc_id=z.loc_id\r\n" + 
		  		"join tb_wt_location z1 on z.loc_id=z1.loc_id\r\n" + 
		  		"join tb_wt_csmr_add x1 on x.cs_id=x1.cs_id\r\n" + 
		  		"join tb_wt_meter_mas a on a.METER_ID = x.CS_METER_ID\r\n" + 
		  		"join tb_comparam_det b on a.mm_meter_size_id=b.cpd_id\r\n" + 
		  		"join tb_comparam_det c on a.MM_MTRMAKE=c.cpd_id\r\n" + 
		  		"join tb_wt_bill_mas tb on x.cs_id = tb.cs_id\r\n" + 
		  		"join abm_cycle_master acm on acm.cycle_id = tb.bm_cycle_id\r\n" + 
		  		"where x.isdeleted = 'N'\r\n" + 
		  		"and CS_CCN =:ccn\r\n" + 
		  		"and bm_no =:bmNO  \r\n" + 
		  		"and tb.bm_bill_approved = 'Y'");
		 query.setParameter("ccn", ccn);
		 query.setParameter("bmNO", billNumber);
		try {
			//resultList = query.getSingleResult();
			result= query.getResultList();
			  //locationMasEntity = (LocationMasEntity) query.getSingleResult();
		} catch (final Exception e) {
			log.error("Exception in Serching location Name with  loc id:" + locId, e);
			/*throw new FrameworkException("Exception in Serching location Name with  loc id:", e);*/
		}
		return result;
	}

    @Override
    public Object getMeterInstallationDateByMeterId(Long meterId) {
        Object results = null;
        List<Object> resultList =null;
        final Query query = entityManager.createNativeQuery(
                "select install_date from (\r\n" + 
                "select MM_INSTALL_DATE  install_date from tb_wt_meter_mas where METER_ID=:meterId and MM_INSTALL_DATE is not null union all\r\n" + 
                "select REST_RESTORE_DATE install_date from tb_wt_ccn_restoration where REST_METER_ID=:meterId and REST_RESTORE_DATE is not null \r\n" + 
                "and REST_REASON_AQ8_ID in (select CPD_ID from tb_comparam_det where CPM_ID=(\r\n" + 
                "select CPM_ID from tb_comparam_mas where CPM_PREFIX='RTR') and CPD_VALUE in ('NEW','SRN')) ) as a \r\n" + 
                " ORDER BY 1 asc limit 1");
        query.setParameter("meterId", meterId);
        try {
            resultList = query.getResultList();
            if(!resultList.isEmpty())
                results =resultList.get(0);
        } catch (final Exception e) {
            log.error("Exception in Meter Installation Date for meter Id:" + meterId, e);
        }
        return results;

    }
    
    @Override
	public List<Object[]> fetchCosultantReceiptDetailsByLicNumber(Long orgId,Long receiptId) {
		List<Object[]> result = null;
		final Query query = createNativeQuery("select rm.RM_RCPTNO,rm.RM_DATE,rm.RM_AMOUNT,rm.RM_RCPTID,rm.SM_SERVICE_ID from tb_receipt_mas rm where RM_RCPTID=:receiptId And ORGID=:orgId");
		query.setParameter("orgId", orgId);
		query.setParameter("receiptId", receiptId);
	    query.setMaxResults(1);
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			log.error("Exception in Serching Receipt Details In csIdn:" + receiptId, e);
			throw new FrameworkException("Exception in Serching Receipt Details In csIdn:", e);
		}

		return result;
	}
	
    @Override
	public List<Object[]> fetchPlumberLicReceiptDetailsByLicNumber(Long orgId,Long applicationId) {
		List<Object[]> result = null;
		final Query query = createNativeQuery("select rm.RM_RCPTNO,rm.RM_DATE,rm.RM_AMOUNT,rm.RM_RCPTID,rm.SM_SERVICE_ID from tb_receipt_mas rm where APM_APPLICATION_ID=:applicationId And ORGID=:orgId order by 1 desc");
		query.setParameter("orgId", orgId);
		query.setParameter("applicationId", applicationId);
	    query.setMaxResults(1);
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			log.error("Exception in Serching Receipt Details In csIdn:" + applicationId, e);
			throw new FrameworkException("Exception in Serching Receipt Details In csIdn:", e);
		}

		return result;
	}
	
	@Override
	public String fetchLocAddressByLocId(Long locId) {
		String resultList = null;
		final Query query = createQuery("select p.locAddress from LocationMasEntity p WHERE p.locId=?1");
		query.setParameter(1, locId);
		try {
			resultList = query.getSingleResult().toString();
		} catch (final Exception e) {
			log.error("Exception in Serching location Name with  loc id:" + locId, e);
			/*throw new FrameworkException("Exception in Serching location Name with  loc id:", e);*/
		}
		return resultList;
	}
	
	 @Override
		public List<Object[]> fetchEmailMobileNoByLocId(Long locId) {
			List<Object[]> result = null;
			final Query query = createNativeQuery("select LOC_PHONE1,LOC_EMAIL from tb_wt_location where LOC_ID=:locId ");
			query.setParameter("locId", locId);
			
		    query.setMaxResults(1);
			try {
				result = query.getResultList();
			} catch (final Exception e) {
				//log.error("Exception in Serching Receipt Details In csIdn:" + applicationId, e);
				//throw new FrameworkException("Exception in Serching Receipt Details In csIdn:", e);
			}

			return result;
		}
	
	 
	  
	 
}
