package com.abm.mainet.water.dao;

import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.QueryConstants;
import com.abm.mainet.common.dao.AbstractDAO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.report.utility.ReportUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.domain.PlumberMaster;
import com.abm.mainet.water.domain.PlumberRenewalRegisterMaster;
import com.abm.mainet.water.domain.TbPlumRenewalScheduler;
import com.abm.mainet.water.domain.TbPlumberExperience;
import com.abm.mainet.water.domain.TbPlumberQualification;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.PlumberQualificationDTO;

import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;

/**
 * @author Arun.Chavda
 *
 */
@Primary @Repository
public class PlumberLicenseRepositoryImpl extends AbstractDAO<PlumberMaster> implements PlumberLicenseRepository {

    private static final Logger LOGGER = LoggerFactory
            .getLogger(PlumberLicenseRepositoryImpl.class);

    @Override
    public PlumberMaster savePlumberLicenseDetails(final PlumberMaster master) {
        entityManager.persist(master);
        return master;
    }

    @Override
    public void savePlumberLicenseExperienceDetails(final List<TbPlumberExperience> experience) {
        for (final TbPlumberExperience experienceEntity : experience) {
            if (experienceEntity.getPlumExpId() == 0l) {
                entityManager.persist(experienceEntity);
            } else {
                experienceEntity.setUpdatedDate(new Date());
                experienceEntity.setUpdatedBy(UserSession.getCurrent().getEmployee().getEmpId());
                experienceEntity.setLgIpMacUpd(Utility.getMacAddress());
                entityManager.merge(experienceEntity);
            }
        }
    }

    @Override
    public void savePlumberLicenseAcademicDetails(final List<TbPlumberQualification> qualification) {
        for (final TbPlumberQualification tbPlumberQualification : qualification) {
            if (tbPlumberQualification.getPlumQualId() == 0l) {
                entityManager.persist(tbPlumberQualification);
            } else {
                tbPlumberQualification.setUpdatedDate(new Date());
                tbPlumberQualification.setUpdatedBy(UserSession.getCurrent().getEmployee().getEmpId());
                tbPlumberQualification.setLgIpMacUpd(Utility.getMacAddress());
                entityManager.merge(tbPlumberQualification);
            }
        }
    }

    @Override
    public PlumberMaster getPlumberDetailsByAppId(final long applicationId, final Long orgId) {
        final Query query = entityManager.createQuery(QueryConstants.PLUMBER_QUERY.PLUMBER_LICENSE_DETAIL);
        query.setParameter("applicationId", applicationId);
        query.setParameter("orgId", orgId);
        final PlumberMaster plumberMaster = (PlumberMaster) query.getSingleResult();
        return plumberMaster;
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<TbPlumberQualification> getPlumberQualificationDetails(PlumberMaster plumberMaster, final Long orgId) {
        final Query query = entityManager.createQuery(QueryConstants.PLUMBER_QUERY.PLUMBER_QUALIFICATION_DETAIL);
        query.setParameter("plumId", plumberMaster);
        query.setParameter("orgId", orgId);
        // query.setParameter("isDeleted", MainetConstants.PlumberLicense.ISDELETED_N);
        final List<TbPlumberQualification> plumberQualifications = query.getResultList();
        return plumberQualifications;
    }

    @Override
    public List<TbPlumberExperience> getPlumberExperienceDetails(final Long plumberId, final Long orgId) {
        final Query query = entityManager.createQuery(QueryConstants.PLUMBER_QUERY.PLUMBER_EXPERIENCE_DETAIL);
        query.setParameter("plumId", plumberId);
        query.setParameter("orgId", orgId);
        query.setParameter("isDeleted", MainetConstants.PlumberLicense.ISDELETED_N);
        @SuppressWarnings("unchecked")
        final List<TbPlumberExperience> plumberQualifications = query.getResultList();
        return plumberQualifications;
    }

    @Override
    public boolean updatedQualificationIsDeletedFlag(final Long qaulId) {
        try {
            final Query query = entityManager.createQuery(QueryConstants.PLUMBER_QUERY.UPDATE_PLUM_QUAL_ISDELETED);
            query.setParameter("isDeleted", MainetConstants.PlumberLicense.ISDELETED_Y);
            query.setParameter("plumQualId", qaulId);
            query.executeUpdate();
        } catch (final Exception e) {
            logger.error("Error occured during update Qualification IsDeleted Flag", e);
             throw new FrameworkException("Error occured during update Qualification IsDeleted Flag",e);
        }
        return true;
    }

    @Override
    public boolean updatedExpIsDeletedFlag(final Long expId) {
        try {
            final Query query = entityManager.createQuery(QueryConstants.PLUMBER_QUERY.UPDATE_PLUM_EXP_ISDELETED);
            query.setParameter("isDeleted", MainetConstants.PlumberLicense.ISDELETED_Y);
            query.setParameter("plumExpId", expId);
            query.executeUpdate();
        } catch (final Exception e) {
            logger.error("Error occured during update Experience IsDeleted Flag ", e);
            throw new FrameworkException("Error occured during update Experience IsDeleted Flag ",e);
        }
        return true;
    }

    @Override
    public void savePlumberInterviewDetails(final PlumberMaster master) {
        entityManager.merge(master);
    }

    @Override
    public void updatedPlumberLicenseExecutionDetailsByDept(final PlumberMaster master) {
        entityManager.merge(master);
    }

    @Override
    public List<TbPlumRenewalScheduler> getPlumRenewalSchedulerDetails(final Long serviceId, final Long orgId) {
        final Query query = entityManager.createQuery(QueryConstants.PLUMBER_QUERY.PLUM_RENEWAL_SCHEDULAR_DETAIL);
        query.setParameter("serviceId", serviceId);
        query.setParameter("orgId", orgId);
        @SuppressWarnings("unchecked")
        final List<TbPlumRenewalScheduler> schedulers = query.getResultList();
        return schedulers;
    }

    @Override
    public PlumberMaster fetchPlumberByPlumberId(Long plumId) {
        final Query query = entityManager.createQuery("Select p from PlumberMaster p where p.plumId=:plumId ");
        query.setParameter("plumId", plumId);
        return (PlumberMaster) query.getSingleResult();
    }

    @Override
    public void updateAuthStatus(String authStatus, Long authBy, Date authDate, Long applicationId, Long orgId) {
        // TODO Auto-generated method stub
        final Query query = entityManager.createQuery(
                "update TbCfcApplicationMstEntity ar SET ar.apmAppRejFlag =:authStatus,ar.apmApprovedBy=:authBy,ar.apmApprovedDate=:authDate where  ar.apmApplicationId=:applicationId");
        query.setParameter("authStatus", authStatus);
        query.setParameter("authBy", authBy);
        query.setParameter("authDate", authDate);
        query.setParameter("applicationId", applicationId);
        query.executeUpdate();

    }

    @Override
    public List<Object[]> getReceiptDetails(PlumberLicenseRequestDTO plumDto) {
        // TODO Auto-generated method stub
        final StringBuilder builder = new StringBuilder();
        builder.append(
                "select d.rmAmount,d.rmReceivedfrom,d.apmApplicationId,d.smServiceId,d.rmRcptno,d.rmDate FROM TbServiceReceiptMasEntity d where ");
        if (plumDto.getReceiptNo() != null && !plumDto.getReceiptNo().isEmpty()) {
            builder.append("d.rmRcptno=:recptNo");

        } else if (plumDto.getApplicationId() != null) {
            builder.append("d.apmApplicationId=:appId");
        }
        final Query query = createQuery(builder.toString());

        if (plumDto.getReceiptNo() != null && !plumDto.getReceiptNo().isEmpty()) {
            query.setParameter("recptNo", plumDto.getReceiptNo());
        } else if (plumDto.getApplicationId() != null || plumDto.getApplicationId() != 0) {
            query.setParameter("appId", plumDto.getApplicationId());
        }

        if (query.getResultList().size() > 0) {
            return query.getResultList();
        } else

            return null;
    }

    @Override
    public boolean updateLicNumber(PlumberLicenseRequestDTO plumDto) {
        // TODO Auto-generated method stub
        final Query query = entityManager.createQuery(
                "update PlumberMaster pm set pm.plumLicNo=:licNo,pm.plumLicFromDate=:fromDate,pm.plumLicToDate=:toDate where pm.apmApplicationId=:appId");
        query.setParameter("appId", plumDto.getApplicationId());
        query.setParameter("licNo", plumDto.getPlumberLicenceNo());
        query.setParameter("fromDate", plumDto.getPlumLicFromDate());
        query.setParameter("toDate", plumDto.getPlumLicToDate());
        query.executeUpdate();
        if (query.executeUpdate() != 0)
            return true;
        else
            return false;
    }

    @Override
    public String getplumLicenseNo(Long applicationId) {
        // TODO Auto-generated method stub
        final Query query = entityManager.createQuery(
                "select pm.plumLicNo from PlumberMaster pm  where pm.apmApplicationId=:appId");
        query.setParameter("appId", applicationId);
        List<String> retList = query.getResultList();
        try {
            String result = (String) retList.get(0);
            return result.toString();
        } catch (Exception e) {
            LOGGER.error("No result found for applicationId:" + applicationId, e);
        }
        return null;
    }

    @Override
    public Object[] getLicenseDetail(String licNo) {
        // TODO Auto-generated method stub
        Object[] data = null;
        final Query query = entityManager.createQuery(
                "select pm.plumId,pm.apmApplicationId,pm.plumLicFromDate,pm.plumLicToDate from PlumberMaster pm  where pm.plumLicNo=:licNo And isdeleted='N' order by createdDate desc ");
        query.setParameter("licNo", licNo);
        query.setMaxResults(1);

        List<Object[]> retList = query.getResultList();
        if (retList != null && !retList.isEmpty()) {
            Object[] result = (Object[]) retList.get(0);
            return result;
        } else
            return data;

    }

    @Override
    public Object[] getConsultantLicenseDetail(String licNo) {
        // TODO Auto-generated method stub
        Object[] data = null;
        final Query query = entityManager.createQuery(
                "select pm.plumId,pm.apmApplicationId,pm.consFormDate,pm.consToDate,pm.consultantNo from ConsultantMaster pm  where pm.consultantNo=:licNo And isdeleted='N' order by createdDate desc ");
        query.setParameter("licNo", licNo);
        query.setMaxResults(1);

        List<Object[]> retList = query.getResultList();
        if (retList != null && !retList.isEmpty()) {
            Object[] result = (Object[]) retList.get(0);
            return result;
        } else
            return data;

    }
    
    @Override
    public Object[] getConsultantRenewalLicenseDetailByPlumId(Long plumId) {
        // TODO Auto-generated method stub
        Object[] data = null;
        final Query query = entityManager.createQuery(
                "select cm.apm_application_id,cm.cons_rn_fromdate,cm.cons_rn_todate,cm.receiptId from ConsultantRenewalRegisterMaster cm where cm.plum_id=:plumId And cm.receiptId !=0 order by cm.cons_rn_id desc");
        query.setParameter("plumId", plumId);
        query.setMaxResults(1);

        List<Object[]> retList = query.getResultList();
        if (retList != null && !retList.isEmpty()) {
            Object[] result = (Object[]) retList.get(0);
            return result;
        } else
            return data;

    }
    @Override
    public PlumberRenewalRegisterMaster savePlumberLicenseRenewalDetails(final PlumberRenewalRegisterMaster master) {
        // TODO Auto-generated method stub
        entityManager.persist(master);
        return master;

    }

    @Override
    public Long getLicenseDetail(Long applicationId) {
        // TODO Auto-generated method stub
        Long data = 0l;
        final Query query = entityManager.createQuery(
                "select pm.plum_id from PlumberRenewalRegisterMaster pm  where pm.apm_application_id=:appId");
        query.setParameter("appId", applicationId);
        try {
            data = (Long) query.getSingleResult();
        } catch (final Exception e) {
            LOGGER.error("Exception in Plumber License Authorisation applicationId:" + applicationId, e);
        }
        return data;

    }
    
    @Override
    public Long getConsultantRenewalLicenseDetail(Long applicationId) {
        // TODO Auto-generated method stub
        Long data = 0l;
        final Query query = entityManager.createQuery(
                "select pm.plum_id from ConsultantRenewalRegisterMaster pm  where pm.apm_application_id=:appId");
        query.setParameter("appId", applicationId);
        try {
            data = (Long) query.getSingleResult();
        } catch (final Exception e) {
            LOGGER.error("Exception in Plumber License Authorisation applicationId:" + applicationId, e);
        }
        return data;

    }
   
    @Override
    public String getConsultantLicenseDetail(Long plumId) {
        // TODO Auto-generated method stub
    	String data = "";
        final Query query = entityManager.createNativeQuery(
                "select pm.CONSULTANT_NO from tb_wt_cons_mas pm  where pm.PLUM_ID=:plumId order by 1 desc limit 1");
        query.setParameter("plumId", plumId);
        try {
            data = query.getSingleResult().toString();
        } catch (final Exception e) {
            LOGGER.error("Exception in Plumber License Authorisation applicationId:" + plumId, e);
        }
        return data;

    }
   
    
    @Override
	public Long getPlumIdConsultantMst(Long applicationId) {
    	Long results = 0l;
		final Query query = createNativeQuery("select PLUM_ID from tb_wt_cons_mas where APM_APPLICATION_ID=:appId And ISDELETED=:isDeleted");
		query.setParameter("appId",applicationId.toString());
		query.setParameter("isDeleted","N");
		try {
			results =Long.valueOf(((BigInteger) query.getResultList().get(0)).toString());
			//results = (Long) query.getSingleResult();
		} catch (final Exception e) {
			 LOGGER.error("Exception in Consultant License  applicationId:" + applicationId, e);
		}
		return results;

	}
    @Override
    public Long getApplicationNumByPlumId(Long plumId) {
        // TODO Auto-generated method stub
    Long data=0l;
        final Query query = entityManager.createQuery(
                "select pm.apmApplicationId from PlumberMaster pm  where pm.plumId=:plumId");
        query.setParameter("plumId", plumId);
        try {
        	 
        	 if(!query.getResultList().isEmpty()) {
        		 data=(Long) query.getResultList().get(0);
        	 }
        } catch (final Exception e) {
            LOGGER.error("Exception in Plumber License Authorisation applicationId:" + plumId, e);
        }
        return data;
    }

    @Override
    public Object[] getRenewDetail(Long plumId) {
        // TODO Auto-generated method stub
        final Query query = entityManager.createNativeQuery(
                "select rn_fromdate,rn_todate,PLUM_RN_ID,APM_APPLICATION_ID from tb_wt_plumrenewal_reg where plum_id=:plumId And rn_fromdate IS NOT NULL order by  rn_date desc limit 1");
        query.setParameter("plumId", plumId);
        try {
            return (Object[]) query.getSingleResult();
        } catch (Exception e) {
            LOGGER.error("No result found for renual plumId:" + plumId, e);
        }
        return null;
    }

    @Override
    public boolean updateConsultantValiDates(PlumberLicenseRequestDTO plumDto) {
        // TODO Auto-generated method stub
        final Query query = entityManager.createQuery(
                "update ConsultantRenewalRegisterMaster pm set pm.cons_rn_fromdate=:fromDate,pm.cons_rn_todate=:toDate where pm.apm_application_id=:appId");
        query.setParameter("appId", plumDto.getApplicationId());
        query.setParameter("fromDate", plumDto.getPlumRenewFromDate());
        query.setParameter("toDate", plumDto.getPlumRenewToDate());
        query.executeUpdate();
        if (query.executeUpdate() != 0)
            return true;
        else
            return false;
    }
	
	@Override
    public boolean updateNewConsultantValiDates(PlumberLicenseRequestDTO plumDto) {
        // TODO Auto-generated method stub
        final Query query = entityManager.createQuery(
                "update ConsultantMaster pm set pm.consFormDate=:fromDate,pm.consToDate=:toDate,pm.consultantNo=:consultantNO where pm.apmApplicationId=:appId");
        query.setParameter("appId", plumDto.getApplicationId());
        query.setParameter("fromDate", plumDto.getPlumRenewFromDate());
        query.setParameter("toDate", plumDto.getPlumRenewToDate());
        query.setParameter("consultantNO", plumDto.getConsultantNo());
        query.executeUpdate();
        if (query.executeUpdate() != 0)
            return true;
        else
            return false;
    }
    
    @Override
    public boolean updateValiDates(PlumberLicenseRequestDTO plumDto) {
        // TODO Auto-generated method stub
        final Query query = entityManager.createQuery(
                "update PlumberRenewalRegisterMaster pm set pm.rn_fromdate=:fromDate,pm.rn_todate=:toDate where pm.apm_application_id=:appId");
        query.setParameter("appId", plumDto.getApplicationId());
        query.setParameter("fromDate", plumDto.getPlumRenewFromDate());
        query.setParameter("toDate", plumDto.getPlumRenewToDate());
        query.executeUpdate();
        if (query.executeUpdate() != 0)
            return true;
        else
            return false;
    }

    @Override
    public Object[] plumberRenewValidDates(Long applicationId) {
        final Query query = entityManager.createNativeQuery(
                "select rn_fromdate,rn_todate,plum_id from tb_wt_plumrenewal_reg where apm_application_id=:appId");
        query.setParameter("appId", applicationId);
        try {
            return (Object[]) query.getSingleResult();
        } catch (Exception e) {
            LOGGER.error("  applicationId:" + applicationId, e);
        }
        return null;
    }
    
    @Override
    public Object[] plumberRenewalDates(Long plumId) {
        final Query query = entityManager.createNativeQuery(
                "select rn_fromdate,rn_todate,plum_id from tb_wt_plumrenewal_reg where plum_id=:plumId And RN_TODATE IS NOT NULL order by 1 desc limit 1");
        query.setParameter("plumId",plumId );
        try {
            return (Object[]) query.getSingleResult();
        } catch (Exception e) {
            LOGGER.error("  plumId:" + plumId, e);
        }
        return null;
    }
    
    
    

    @Override
    public Object[] consultantRenewValidDates(Long applicationId) {
        final Query query = entityManager.createNativeQuery(
                "select CONS_RN_FROMDATE,CONS_RN_TODATE,plum_id from tb_wt_cons_renewal where APM_APPLICATION_ID=:appId");
        query.setParameter("appId", applicationId);
        try {
            return (Object[]) query.getSingleResult();
        } catch (Exception e) {
            LOGGER.error("  applicationId:" + applicationId, e);
        }
        return null;
    }

    
    @Override
    public Object[] objectionNoticeDatafetch(String objectionNo) {
        final Query query = entityManager.createNativeQuery(
                "SELECT  A.OBJ_REFID,\r\n" + 
                "							-- B.BM_BILLDT, \r\n" + 
                "                            B.BM_FROMDT,\r\n" + 
                "                            B.BM_TODT,\r\n" + 
                "							(SELECT CYCLE_DISPLAYAS FROM abm_cycle_master cym where cym.cycle_id = B.BM_CYCLE_ID)BM_CYCLE_ID,\r\n" + 
                "                               -- A.APM_ADDRESS,\r\n" + 
                "                (select concat(coalesce(ad.CS_ADDRESS_LINE1,' '),' ' ,coalesce(ad.CS_ADDRESS_LINE2,' '),' ' ,coalesce(ad.CS_ADDRESS_LINE3,' '), ' ' ,coalesce(ad.CS_ADDRESS_LINE4,' '), ' ' ,coalesce(ad.CS_PINCODE,' ')) from tb_wt_csmr_add ad  where ad.cs_id = B.cs_id ) as APM_ADDRESS, \r\n" + 
                "                (select concat(coalesce(nm.CS_TITLE,' '),coalesce(NM.CS_NAME,' '),coalesce(NM.CS_MNAME,' '),coalesce(NM.CS_LNAME,' ')) FROM tb_wt_csmr_info nm WHERE nm.CS_ID=B.CS_ID ) as Csmr_Name,\r\n" + 
                "                 (SELECT C.CS_COD_DWZID2 FROM tb_wt_csmr_info C WHERE C.CS_ID=B.CS_ID) Binder_Number, \r\n" + 
                "                 (SELECT D.CS_COD_DWZID3 FROM tb_wt_csmr_info D WHERE D.CS_ID=B.CS_ID) Folio_Number,\r\n" + 
                "              \r\n" + 
                "                (SELECT E.LOC_NAME FROM tb_wt_location E WHERE E.LOC_ID=A.LOC_ID) Ward_Name\r\n" + 
                "                                               				FROM tb_objection_mast A  \r\n" + 
                "                									      	 JOIN tb_wt_bill_mas B ON A.bill_No = B.bm_no \r\n" + 
                "                                               			    WHERE A.OBJ_NO =:objectionNo");
        query.setParameter("objectionNo", objectionNo);
        try {
            return (Object[]) query.getSingleResult();
        } catch (Exception e) {
            LOGGER.error("  objectionNo:" + objectionNo, e);
        }
        return null;
    }
    @Override
    public Object[] getmasterDates(Long plumId) {
        final Query query = entityManager.createQuery(
                "select pm.plumLicFromDate,pm.plumLicToDate from PlumberMaster pm  where pm.plumId=:plumId");
        query.setParameter("plumId", plumId);
        try {
            return (Object[]) query.getSingleResult();
        } catch (Exception e) {
            LOGGER.error("plumId:" + plumId, e);
        }
        return null;
    }
    

    @Override
    public Object[] getconsultantMasterDates(Long plumId) {
        final Query query = entityManager.createNativeQuery(
                "select pm.CONS_FORM_DATE,pm.CONS_TO_DATE from TB_WT_CONS_MAS pm  where pm.PLUM_ID=:plumId order by 1 desc limit 1");
        query.setParameter("plumId", plumId);
        try {
            return (Object[]) query.getSingleResult();
        } catch (Exception e) {
            LOGGER.error("plumId:" + plumId, e);
        }
        return null;
    }
    
    @Override
    @Transactional
    public boolean updateConsultantRenewalReceiptId(PlumberLicenseRequestDTO plumDto) {
        // TODO Auto-generated method stub
        final Query query = entityManager.createQuery(
                "update ConsultantRenewalRegisterMaster pm set pm.receiptId=:receiptId where pm.apm_application_id=:appId");
        query.setParameter("appId", plumDto.getApplicationId());
        query.setParameter("receiptId", plumDto.getReceiptId());
        query.executeUpdate();
        if (query.executeUpdate() != 0)
            return true;
        else
            return false;
    }


    @Override
    @Transactional(readOnly=true)
    public byte[] generateJasperReportPDF(PlumberLicenseRequestDTO plumDto, ByteArrayOutputStream outputStream, Map oParms,
            String fileName) {
        // TODO Auto-generated method stub
        JRPdfExporter exporter = new JRPdfExporter();

        try {

           /* Connection conn = new ApplicationDatasourceLoader().getConnection();*/
            final JasperReport jasperReport = ReportUtility.getJasperReportLookUp()
                    .get(fileName);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, oParms, getConnectionFromHibernateEntityManager());
            exporter.setExporterInput(new SimpleExporterInput(jasperPrint)); //
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outputStream));
            exporter.exportReport();
            LOGGER.info("END OF Method");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error in generate Report..."
                    + e);
            
        } finally {

        }
        return outputStream.toByteArray();
    }

    /*
     * @Override public List<TbPlumberQualification> getPlumberQualificationDetails(PlumberMaster plumberMaster, Long orgId) { //
     * TODO Auto-generated method stub return null; }
     */

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.rest.water.dao.NewWaterRepository#getVerifiedPlumberId (java.lang.String)
     */
    @Override
    public List<PlumberMaster> getAllVerifiedPlumber() {
        final Query query = entityManager
                .createQuery(
                        "SELECT m FROM PlumberMaster m,PlumberRenewalRegisterMaster r WHERE m.plumId=r.plum_id AND (?  between m.plumLicFromDate and m.plumLicToDate or ? between r.rn_fromdate and r.rn_todate) order by CAST(m.plumLicNo as int) asc ");
        query.setParameter(1, new Date());
        query.setParameter(2, new Date());
        List<PlumberMaster> plumberList = (List<PlumberMaster>) query.getResultList();
        return plumberList;
    }
    
    @Override
	public List<Object[]> getPlumberLicenceDetailsForScheduler(Date toDate) {
		List<Object[]> result = null;
		final Query query = 
				createNativeQuery("SELECT plum_lic_no,plum_contact_no,email_id from tb_wt_plum_mas where plum_id in(select plum_id from tb_wt_plumrenewal_reg where RN_TODATE=:toDate) or plum_lic_to_date=:toDate");
		query.setParameter("toDate", toDate);
		try {
			result = query.getResultList();
		} catch (final Exception e) {
			 LOGGER.info("Exception in Serching  Plumber Details:");
			throw new FrameworkException("Exception in Serching  Plumber Details:", e);
		}
		return result;
	}
	@Override
	public boolean updatePlumberDetail(PlumberLicenseRequestDTO plumDto) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			if(plumDto.getIsRenewalDateFlag()=="Y") {
				
				
				 final Query query = entityManager.createNativeQuery(
			                "UPDATE tb_wt_plum_mas T1,tb_wt_plumrenewal_reg T2 \r\n" + 
			                "SET \r\n" + 
			                "T1.PLUM_FNAME =:plumberFName,\r\n" + 
			                "T1.PLUM_MNAME =:plumberMName,\r\n" + 
			                "T1.PLUM_LNAME =:plumberLName,\r\n" + 
			                "T1.PLUM_ADD =:plumAddress,T1.\r\n" + 
			                "PLUM_CONTACT_NO =:plumContactNo,\r\n" + 
			                "T1.EMAIL_ID =:emailId,\r\n" + 
			                "T2.rn_fromdate=:plumLicFromDate,\r\n" + 
			                "T2.rn_todate=:plumLicToDate\r\n" + 
			                "WHERE \r\n" + 
			                "T1.PLUM_ID =T2.PLUM_ID \r\n" + 
			                "And T1.PLUM_ID=:plumberId\r\n" + 
			                "And T2.PLUM_RN_ID=:plumRnId");
				 
				    query.setParameter("plumberFName",plumDto.getPlumberFName());
			        query.setParameter("plumberMName",plumDto.getPlumberMName());
			        query.setParameter("plumberLName",plumDto.getPlumberLName());
			        query.setParameter("plumAddress",plumDto.getPlumAddress());
			        query.setParameter("plumContactNo",plumDto.getPlumContactNo());
			        query.setParameter("emailId",plumDto.getEmailId());
			        query.setParameter("plumLicFromDate",plumDto.getPlumLicFromDate());
			        query.setParameter("plumLicToDate",plumDto.getPlumLicToDate());
			        query.setParameter("plumberId",plumDto.getPlumberId());
			        query.setParameter("plumRnId",plumDto.getPlumRnId());
			        
			        updateValue = query.executeUpdate();
			        
			}else {
			final Query query = createQuery(
					"Update PlumberMaster t set t.plumFname=? ,t.plumMname=? , t.plumLname=? , t.plumAddress=?, t.emailId=?,t.plumContactNo=?,t.plumLicFromDate=?,t.plumLicToDate=? WHERE t.plumLicNo=? ");
				query.setParameter(1, plumDto.getPlumberFName());
		        query.setParameter(2, plumDto.getPlumberMName());
		        query.setParameter(3, plumDto.getPlumberLName());
		        query.setParameter(4, plumDto.getPlumAddress());
		        query.setParameter(5, plumDto.getEmailId());
		        query.setParameter(6, plumDto.getPlumContactNo());
		        query.setParameter(7, plumDto.getPlumLicFromDate());
		        query.setParameter(8, plumDto.getPlumLicToDate());
		        query.setParameter(9, plumDto.getPlumberLicenceNo());
		        
		        updateValue = query.executeUpdate();
			}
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
	public boolean updatePlumberEducationalDetail(PlumberQualificationDTO plumDto) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			  final Query query = entityManager.createNativeQuery("UPDATE tb_wt_plum_qualification  SET PLUM_QUALIFICATION=:plumQualification, PLUM_UNIVERSITY_NAME=:plumUniversityName,PLUM_PASSING_YEAR=:plumPassYear,\r\n" + 
			  		"PLUM_COLLEGE_NAME=:plumCollegeName, PLUM_COLLEGE_ADDRESS=:plumCollegeAddress,UPDATED_DATE=:updatedDate,\r\n" + 
			  		"UPDATED_BY=:updatedBy WHERE PLUM_QUAL_ID=:plumQualId ");
				 
				    query.setParameter("plumQualId",plumDto.getPlumQualId());
				    query.setParameter("plumQualification",plumDto.getPlumQualification());
			        query.setParameter("plumUniversityName",plumDto.getPlumUniversityName());
			        query.setParameter("plumPassYear",plumDto.getPlumPassYear());
			        query.setParameter("plumCollegeName",plumDto.getPlumCollegeName());
			        query.setParameter("plumCollegeAddress",plumDto.getPlumCollegeAddress());
			        query.setParameter("updatedBy",plumDto.getUpdatedBy());
			        query.setParameter("updatedDate",plumDto.getUpdatedDate());
			        updateValue = query.executeUpdate();
			        
			
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			// changes in throw exception and return boolean
			throw new FrameworkException("Exception In Updating Plumber Educational Detail", e);
		}
		return upadateFlag;
	}
	
	@Override
    public boolean updatePlumberRenewalDetail(PlumberLicenseRequestDTO plumDto) {
        Integer updateValue = 0;
        boolean upadateFlag = false;
        try {
            if(plumDto.getIsRenewalDateFlag()=="Y") {
               
               
                 final Query query = entityManager.createNativeQuery(
                            "UPDATE tb_wt_plum_mas T1,tb_wt_plumrenewal_reg T2 \r\n" +
                            "SET \r\n" +
                            "T1.PLUM_FNAME =:plumberFName,\r\n" +
                            "T1.PLUM_MNAME =:plumberMName,\r\n" +
                            "T1.PLUM_LNAME =:plumberLName,\r\n" +
                            "T1.PLUM_ADD =:plumAddress,T1.\r\n" +
                            "PLUM_CONTACT_NO =:plumContactNo,\r\n" +
                            "T1.EMAIL_ID =:emailId,\r\n" +
                            "T2.rn_fromdate=:plumLicFromDate,\r\n" +
                            "T2.rn_todate=:plumLicToDate\r\n" +
                            "WHERE \r\n" +
                            "T1.PLUM_ID =T2.PLUM_ID \r\n" +
                            "And T1.PLUM_ID=:plumberId\r\n" +
                            "And T2.PLUM_RN_ID=:plumRnId");
                 
                    query.setParameter("plumberFName",plumDto.getPlumberFName());
                    query.setParameter("plumberMName",plumDto.getPlumberMName());
                    query.setParameter("plumberLName",plumDto.getPlumberLName());
                    query.setParameter("plumAddress",plumDto.getPlumAddress());
                    query.setParameter("plumContactNo",plumDto.getPlumContactNo());
                    query.setParameter("emailId",plumDto.getEmailId());
                    query.setParameter("plumLicFromDate",plumDto.getPlumLicFromDate());
                    query.setParameter("plumLicToDate",plumDto.getPlumLicToDate());
                    query.setParameter("plumberId",plumDto.getPlumberId());
                    query.setParameter("plumRnId",plumDto.getPlumRnId());
                   
                    updateValue = query.executeUpdate();
                   
            }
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
    public Object[] getConsultantLicenseDetailByPlumId(Long plumId) {
        // TODO Auto-generated method stub
        Object[] data = null;
        final Query query = entityManager.createQuery(
                "select pm.plumId,pm.apmApplicationId,pm.consFormDate,pm.consToDate,pm.consultantNo from ConsultantMaster pm  where pm.plumId=:plumId And isdeleted='N' order by createdDate desc ");
        query.setParameter("plumId", plumId);
        query.setMaxResults(1);
        
        List<Object[]> retList = query.getResultList();
        if (retList != null && !retList.isEmpty()) {
            Object[] result = (Object[]) retList.get(0);
            return result;
        } else
            return data;

    }
	
/*	@Override
	public boolean updatePlumberRenewalDetail(PlumberLicenseRequestDTO plumDto) {
		Integer updateValue = 0;
		boolean upadateFlag = false;
		try {
			if(plumDto.getIsRenewalDateFlag()=="Y") {
				
				
				 final Query query = entityManager.createNativeQuery(
			                "UPDATE tb_wt_plum_mas T1,tb_wt_plumrenewal_reg T2 \r\n" + 
			                "SET \r\n" + 
			                "T1.PLUM_FNAME =:plumberFName,\r\n" + 
			                "T1.PLUM_MNAME =:plumberMName,\r\n" + 
			                "T1.PLUM_LNAME =:plumberLName,\r\n" + 
			                "T1.PLUM_ADD =:plumAddress,T1.\r\n" + 
			                "PLUM_CONTACT_NO =:plumContactNo,\r\n" + 
			                "T1.EMAIL_ID =:emailId,\r\n" + 
			                "T2.rn_fromdate=:plumLicFromDate,\r\n" + 
			                "T2.rn_todate=:plumLicToDate\r\n" + 
			                "WHERE \r\n" + 
			                "T1.PLUM_ID =T2.PLUM_ID \r\n" + 
			                "And T1.PLUM_ID=:plumberId\r\n" + 
			                "And T2.PLUM_RN_ID=:plumRnId");
				 
				    query.setParameter("plumberFName",plumDto.getPlumberFName());
			        query.setParameter("plumberMName",plumDto.getPlumberMName());
			        query.setParameter("plumberLName",plumDto.getPlumberLName());
			        query.setParameter("plumAddress",plumDto.getPlumAddress());
			        query.setParameter("plumContactNo",plumDto.getPlumContactNo());
			        query.setParameter("emailId",plumDto.getEmailId());
			        query.setParameter("plumLicFromDate",plumDto.getPlumLicFromDate());
			        query.setParameter("plumLicToDate",plumDto.getPlumLicToDate());
			        query.setParameter("plumberId",plumDto.getPlumberId());
			        query.setParameter("plumRnId",plumDto.getPlumRnId());
			        
			        updateValue = query.executeUpdate();
			        
			}
			if (updateValue > 0) {
				upadateFlag = true;
			}
		} catch (final Exception e) {
			// changes in throw exception and return boolean
			throw new FrameworkException("Exception In Updating Cut-Restore Status In CsmrInfo", e);
		}
		return upadateFlag;
	}*/
	 
}
