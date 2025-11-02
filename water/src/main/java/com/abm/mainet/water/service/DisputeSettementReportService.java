package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.Map;

public interface DisputeSettementReportService {
	
	public String getDisputeSettlementDetails(Date frmDate,Date toDate,Long locId,Long empId);
    public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName);
	public String getDisputeRegisterReportDetails(Date frmDate, Date toDate, Long locId, Long empId);
	public String getCrNoteRegisterReportDetails(Date frmDate, Date toDate, Long locId, Long empId);
	public String getDrNoteRegisterReportDetails(Date frmDate, Date toDate, Long locId, Long empId);
	public String getUserLoginLogoutDetails(Date frmDate, Date toDate, Long locId, Long empId);
	public String getMinimumChargesReportDetails(Date frmDate, Date toDate, Long locId, Long empId);
	public String getCreditRegisterReportDetails(Date frmDate, Date toDate, Long locId, Long empId);
	public String getDebitRegisterReportDetails(Date frmDate, Date toDate, Long locId, Long empId);
	
	

}
