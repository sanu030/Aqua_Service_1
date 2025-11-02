package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import com.abm.mainet.water.domain.MblMtrReadingEntity;
import com.abm.mainet.water.dto.MblMtrReadingDto;
import com.fasterxml.jackson.core.JsonProcessingException;

@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
public interface MblMtrReadingService {

	public Map<String, String> authenticateMobileEmp(Long orgId, String EmpId, String EmpPassword, String isFinalAttempt);

	public Object getConnectionDetails(Long locId, String csCcn, String empDesignation) throws JsonProcessingException;

	public List<String> getMeterStatusList(Long orgId);

	public MblMtrReadingEntity getMobMeterReadingDtls(Long csId, Long cycleId, Long finYearId);

	public boolean saveMeterReadingDetail(MblMtrReadingDto mblMtrReadingDto);

	public String getQrCodeForCcn(Date fromDate, Date toDate, Long locId); //Using for QR Code Jasper Report 

	public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName); //Using for QR Code Jasper Report 
	
	public MblMtrReadingDto getConnectionDetails(Long orgId, String csCcn);
	
	public boolean saveManualMeterReadingDetail(MblMtrReadingDto mblMtrReadingDto);
	
	public boolean checkMeterReadingExist(Long csId, Long cycleId, Long finYearId);
}