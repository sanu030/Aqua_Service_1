package com.abm.mainet.common.dao;

import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Map;

import javax.persistence.Query;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.domain.ReceivableDemandEntry;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.report.utility.ReportUtility;

import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;

@Primary @Repository
public class ReceivableDemandEntryDaoImpl extends AbstractDAO<ReceivableDemandEntry> implements IReceivableDemandEntryDao {

    private static final Logger logger = Logger.getLogger(ReceivableDemandEntryDaoImpl.class);

    @SuppressWarnings("unchecked")
    @Override
    public List<Object[]> searchDemandEntry(String refNumber, String billNo, Long orgid, String wardCode, Long locId) {
        List<Object[]> list = null;
        Query query = createNativeQuery(buildQuery(refNumber, billNo, wardCode, locId));
        query.setParameter("orgid", orgid);
        query.setParameter("wardCode", wardCode);
        query.setParameter("locId", locId);
        if (StringUtils.isNoneBlank(billNo) || StringUtils.isNoneBlank(refNumber)) {
            query.setParameter("refNumber", refNumber);
            query.setParameter("billNo", billNo);
        }
        query.setMaxResults(500);
        try {
            list = (List<Object[]>) query.getResultList();

        } catch (final Exception exception) {
            logger.error("Exception occur while fetching data for supplementry bill ", exception);
        }

        return list;
    }

    private String buildQuery(String refNumber, String billNo, String wardCode, Long locId) {
        StringBuilder searchQuery = new StringBuilder(
                "select a.* from \r\n" +
                        "(select bill.BM_ID,bill.CM_REFNO,csmr.CS_ID,bill.APM_APPLICATION_ID,bill.BM_BILLNO,bill.CREATED_DATE billcreatedDate,bill.BM_AMOUNT,rp.RM_RCPTNO,rp.RM_DATE rpCreatedDate\r\n" +
                        "from tb_bill_mas bill left join tb_receipt_mas rp on bill.RECEIPT_ID=rp.RM_RCPTID\r\n" +
                        "left join tb_wt_csmr_info csmr on bill.CM_REFNO=csmr.CS_ID \r\n" +
                        "left join tb_cfc_application_mst ap on bill.APM_APPLICATION_ID=ap.APM_APPLICATION_ID \r\n" +
                        "where  bill.ORGID=:orgid and bill.ISDELETED='N'");

        if (StringUtils.isNoneBlank(billNo) || StringUtils.isNoneBlank(refNumber)) {
            searchQuery.append(" and bill.BM_BILLNO=:billNo union select bill.BM_ID,bill.CM_REFNO,csmr.CS_ID,bill.APM_APPLICATION_ID,bill.BM_BILLNO,bill.CREATED_DATE billcreatedDate,bill.BM_AMOUNT,rp.RM_RCPTNO,rp.RM_DATE rpCreatedDate \r\n" +
                    "from tb_bill_mas bill left join tb_receipt_mas rp on bill.RECEIPT_ID=rp.RM_RCPTID\r\n" +
                    "left join tb_wt_csmr_info csmr on bill.CM_REFNO=csmr.CS_ID \r\n" +
                    "left join tb_cfc_application_mst ap on bill.APM_APPLICATION_ID=ap.APM_APPLICATION_ID \r\n" +
                    "where bill.ORGID=:orgid and csmr.CS_CCN=:refNumber and bill.ISDELETED='N' \r\n" +
                    "union \r\n" +
                    "select bill.BM_ID,bill.CM_REFNO,csmr.CS_ID,bill.APM_APPLICATION_ID,bill.BM_BILLNO,bill.CREATED_DATE billcreatedDate,bill.BM_AMOUNT,rp.RM_RCPTNO,rp.RM_DATE rpCreatedDate \r\n" +
                    "from tb_bill_mas bill left join tb_receipt_mas rp on bill.RECEIPT_ID=rp.RM_RCPTID\r\n" +
                    "left join tb_wt_csmr_info csmr on bill.CM_REFNO=csmr.CS_ID \r\n" +
                    "left join tb_cfc_application_mst ap on bill.APM_APPLICATION_ID=ap.APM_APPLICATION_ID \r\n" +
                    "where bill.ORGID=:orgid and ap.REF_NO=:refNumber and bill.ISDELETED='N' union " +
                    "select bill.BM_ID,bill.CM_REFNO,csmr.CS_ID,bill.APM_APPLICATION_ID,bill.BM_BILLNO,bill.CREATED_DATE billcreatedDate,bill.BM_AMOUNT,\r\n" + 
                    "rp.RM_RCPTNO,rp.RM_DATE rpCreatedDate\r\n" + 
                    "from tb_bill_mas bill left join tb_receipt_mas rp on bill.RECEIPT_ID=rp.RM_RCPTID\r\n" + 
                    "left join tb_wt_csmr_info csmr on bill.APM_APPLICATION_ID=csmr.APM_APPLICATION_ID\r\n" + 
                    "where bill.ORGID=:orgid and bill.APM_APPLICATION_ID=:refNumber and bill.ISDELETED='N' union select bill.BM_ID,bill.CM_REFNO,csmr.CS_ID,bill.APM_APPLICATION_ID,bill.BM_BILLNO,bill.CREATED_DATE billcreatedDate,bill.BM_AMOUNT, \r\n" + 
                    "                    rp.RM_RCPTNO,rp.RM_DATE rpCreatedDate from tb_bill_mas bill left join \r\n" + 
                    "                                        tb_receipt_mas rp on bill.RECEIPT_ID=rp.RM_RCPTID left join \r\n" + 
                    "                                        tb_wt_csmr_info csmr on bill.APM_APPLICATION_ID=csmr.CS_CCN_IDN_ID \r\n" + 
                    "                    where bill.ORGID=:orgid and csmr.CS_CCN=:refNumber and bill.ISDELETED='N' union select bill.BM_ID,bill.CM_REFNO,csmr.CS_ID,bill.APM_APPLICATION_ID,bill.BM_BILLNO,bill.CREATED_DATE billcreatedDate,bill.BM_AMOUNT,rp.RM_RCPTNO,rp.RM_DATE rpCreatedDate \r\n" + 
                    "                    from tb_bill_mas bill left join \r\n" + 
                    "                                        tb_receipt_mas rp on bill.RECEIPT_ID=rp.RM_RCPTID left join \r\n" + 
                    "                                        tb_wt_csmr_info csmr on bill.APM_APPLICATION_ID=csmr.APM_APPLICATION_ID  left join \r\n" + 
                    "                                        tb_cfc_application_mst ap on bill.APM_APPLICATION_ID=ap.APM_APPLICATION_ID \r\n" + 
                    "                    where bill.ORGID=:orgid and csmr.CS_CCN=:refNumber and bill.ISDELETED='N'");
        }

        searchQuery.append(") a ,(\r\n" +
                "select bill.BM_ID,csmr.CS_CCN,ap.REF_NO,bill.APM_APPLICATION_ID,bill.BM_BILLNO,bill.CREATED_DATE billcreatedDate,bill.BM_AMOUNT,rp.RM_RCPTNO,rp.RM_DATE rpCreatedDate\r\n" +
                "from tb_bill_mas bill left join tb_receipt_mas rp on bill.RECEIPT_ID=rp.RM_RCPTID\r\n" +
                "left join tb_wt_csmr_info csmr on bill.CM_REFNO=csmr.CS_ID \r\n" +
                "left join tb_cfc_application_mst ap on bill.APM_APPLICATION_ID=ap.APM_APPLICATION_ID where bill.ORGID=:orgid and bill.ISDELETED='N' and csmr.LOC_ID in (select LOC_ID from TB_LOCATION_MAS a where\r\n" + 
                " (a.LOC_UNDER_LOCATION in (select b.LOC_ID from TB_LOCATION_MAS b where (b.LOC_UNDER_LOCATION=:locId or b.LOC_ID=:locId)) or \r\n" + 
                " a.LOC_ID in (select c.LOC_ID from TB_LOCATION_MAS c where (c.LOC_UNDER_LOCATION=:locId or c.LOC_ID=:locId)))\r\n" + 
                "and upper(a.loc_name_reg) not like '%Zone%' ) OR ap.REF_NO like :wardCode OR ap.APM_APPLICATION_ID=bill.APM_APPLICATION_ID\r\n" +
                ") b\r\n" +
                "where a.BM_ID=b.BM_ID ORDER BY 1 DESC");
        return searchQuery.toString();
    }

    @Override
    @Transactional(readOnly=true)
    public byte[] generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName,final List<?> dataCollection) {
        JRPdfExporter exporter = new JRPdfExporter();
        try {
          
            final JasperReport jasperReport = ReportUtility.getJasperReportLookUp().get(fileName);
            JasperPrint jasperPrint = null;
            if(dataCollection==null) {
                /*Connection conn = ApplicationContextProvider.getApplicationContext().getBean(ApplicationDatasourceLoader.class).getConnection();
                jasperPrint = JasperFillManager.fillReport(jasperReport, oParms, conn);*/                
                jasperPrint = JasperFillManager.fillReport(jasperReport, oParms, getConnectionFromHibernateEntityManager());
            }else {
                 jasperPrint = JasperFillManager.fillReport(jasperReport, oParms, new JRBeanCollectionDataSource(dataCollection));  
            }         
            exporter.setExporterInput(new SimpleExporterInput(jasperPrint)); //
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outputStream));
            exporter.exportReport();
            logger.info("END OF Method");
        } catch (Exception e) {
            logger.error("Error in generate Report...",e);
        }
        return outputStream.toByteArray();
    }
    
 /*   @Override
    public Connection getConnectionFromHibernateEntityManagers()  {
    	// TODO Auto-generated method stub
    	try {
			return super.getConnectionFromHibernateEntityManager();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			logger.error("Error in Creating Connection...",e);
		}
		return null;
    }*/
    
    @Override
	@Transactional(readOnly=true)
	public void generatePDF(StringBuffer outputFileName, Map oParms, String fileName) {
		JRPdfExporter exporter = new JRPdfExporter();
		try {
			logger.info("==============================================================================================");
			logger.info("Method Parameter Are outputStream "+ outputFileName +" oParms " +oParms+ " fileName "+ fileName);
			logger.info("==============================================================================================");
			final JasperReport jasperReport = ReportUtility.getJasperReportLookUp().get(fileName);
			logger.info("After Fetching ReportUtility.getJasperReportLookUp().get(fileName)...JasperReport Object Is"+jasperReport);
			JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, oParms, getConnectionFromHibernateEntityManager());
			logger.info("After Fetching JasperFillManager.fillReport(jasperReport,oParms,conn)...JasperPrint Object Is"+jasperPrint);
			exporter.setExporterInput(new SimpleExporterInput(jasperPrint)); //
			exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outputFileName.toString()));
			exporter.exportReport();
			logger.info("END OF Method");
		} catch (Exception e) {
			logger.error("Error in generate Report...", e);
			throw new FrameworkException("Error in generate Report...", e);
		}
	}
}
