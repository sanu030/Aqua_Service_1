package com.abm.mainet.cfc.loi.dao;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.cfc.loi.domain.TbLoiMasEntity;
import com.abm.mainet.cfc.loi.dto.LoiPaymentSearchDTO;
import com.abm.mainet.common.dao.AbstractDAO;
import com.abm.mainet.common.integration.report.utility.ReportUtility;

import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;

/**
 * @author Rahul.Yadav
 *
 */
@Primary @Repository
public class LoiMasterPaymentDAO extends AbstractDAO<TbLoiMasEntity> implements ILoiMasterPaymentDAO {

	 private static final Logger LOGGER = LoggerFactory
	            .getLogger(LoiMasterPaymentDAO.class);
    /*
     * (non-Javadoc)
     * @see
     * com.abm.mainetservice.web.loi.repository.ILoiMasterPaymentDAO#findLoiMasBySearchDTO(com.abm.mainetservice.web.loi.bean.
     * LoiPaymentSearchDTO)
     */
    @Override
    public TbLoiMasEntity findLoiMasBySearchDTO(final LoiPaymentSearchDTO searchDto) {
        final StringBuilder queryString = new StringBuilder(
                "select m from TbLoiMasEntity m where m.compositePrimaryKey.orgid=?1 and m.loiPaid='N' and m.loiStatus='A' ");
        if (searchDto.getApplicationId() != null) {
            queryString.append("and m.loiRefId=?2 ");
        }
        if ((searchDto.getLoiNo() != null) && !searchDto.getLoiNo().isEmpty()) {
            queryString.append("and m.loiNo=?3 ");
        }
        if (searchDto.getLoiDate() != null) {
            queryString.append("and m.loiDate=?4 ");
        }
        final Query queryData = entityManager.createQuery(queryString.toString());
        queryData.setParameter(1, searchDto.getOrgId());

        if (searchDto.getApplicationId() != null) {
            queryData.setParameter(2, searchDto.getApplicationId());
        }
        if ((searchDto.getLoiNo() != null) && !searchDto.getLoiNo().isEmpty()) {
            queryData.setParameter(3, searchDto.getLoiNo());
        }
        if (searchDto.getLoiDate() != null) {
            queryData.setParameter(4, searchDto.getLoiDate());
        }
        @SuppressWarnings("unchecked")
        final List<TbLoiMasEntity> loiMas = queryData.getResultList();
        if ((loiMas != null) && !loiMas.isEmpty()) {
            return loiMas.get(0);
        }
        return null;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.web.loi.repository.ILoiMasterPaymentDAO#findLoiMasBySearchDTO(java.lang.Long, java.lang.Long)
     */
    @Override
    public void updateLoiMaster(final Long loiId, final Long orgid) {
        final Query query = entityManager.createQuery(
                "update  TbLoiMasEntity l set l.loiPaid='Y' where l.compositePrimaryKey.loiId=?1 and l.compositePrimaryKey.orgid=?2");
        query.setParameter(1, loiId);
        query.setParameter(2, orgid);
        query.executeUpdate();
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.web.loi.repository.ILoiMasterPaymentDAO#updateLoiPaidByLoiNo(java.lang.String, long)
     */
    @Override
    public void updateLoiPaidByLoiNo(final String loiNo, final long orgid) {
        final Query query = entityManager
                .createQuery("update  TbLoiMasEntity l set l.loiPaid='Y' where l.loiNo=?1 and l.compositePrimaryKey.orgid=?2");
        query.setParameter(1, loiNo);
        query.setParameter(2, orgid);
        query.executeUpdate();
    }

    @Override
    public void updateLoiMasterStatus(final String loiNo, final long orgId, final Long empId, final String deleteRemark) {
        final Query query = entityManager.createQuery("update  TbLoiMasEntity l set l.loiStatus='I',l.loiDelRemark=?5"
                + ",l.updatedBy=?3,l.updatedDate=?4 where l.loiNo=?1 and l.compositePrimaryKey.orgid=?2 ");
        query.setParameter(1, loiNo);
        query.setParameter(2, orgId);
        query.setParameter(3, empId);
        query.setParameter(4, new Date());
        query.setParameter(5, deleteRemark);
        query.executeUpdate();
    }

   
	 @Override
	 @Transactional(readOnly=true)
	public byte[] generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName) {
		  JRPdfExporter exporter = new JRPdfExporter();

	        try {
	        	LOGGER.info("==============================================================================================");
	        	LOGGER.info("Method Parameter Are outputStream "+ outputStream +" oParms " +oParms+ " fileName "+ fileName);
	        	LOGGER.info("==============================================================================================");
	        	final JasperReport jasperReport = ReportUtility.getJasperReportLookUp().get(fileName);
	        	LOGGER.info("After Fetching ReportUtility.getJasperReportLookUp().get(fileName)...JasperReport Object Is"+jasperReport);
	            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, oParms, getConnectionFromHibernateEntityManager());
	            LOGGER.info("After Fetching JasperFillManager.fillReport(jasperReport,oParms,conn)...JasperPrint Object Is"+jasperPrint);
	            exporter.setExporterInput(new SimpleExporterInput(jasperPrint)); //
	            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outputStream));
	            exporter.exportReport();
	            LOGGER.info("END OF Method");
	        } catch (Exception e) {
	            e.printStackTrace();
	            System.out.println("Error in generate Report..."
	                    + e);
	            LOGGER.error("Error in generate Report...", e);
	        } finally {

	        }
	        return outputStream.toByteArray();
	}

}
