package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.abm.mainet.common.integration.payment.entity.PGBankDetail;
import com.abm.mainet.common.master.dto.TbLocationMas;

public interface OnlinePaymentSuccessReportService {
	
	public String getOnlinePaymentSuccessReportDetails(Date frmDate,Date toDate,String bankId,Long userId);

	public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName);

	public List<PGBankDetail> getBankList();
	 

}
