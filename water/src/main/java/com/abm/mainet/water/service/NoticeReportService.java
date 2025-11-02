package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Map;

import com.abm.mainet.water.dto.NoticesDTO;

public interface NoticeReportService {
	
	public String getNoticeReportDetails (String connectionNo ,String reportType);
	// TODO Auto-generated method stub
	

	// TODO Auto-generated method stub
    public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName);
    
    public String getPriorBillRegisterReportDetails (String connectionNo ,String reportType , Long userId);

    public List<NoticesDTO> getAllNoticesData(String ccnNo, String reportType);

    public NoticesDTO getAllNoticesEdit(String noticesNo);


}
