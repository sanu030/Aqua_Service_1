package com.abm.mainet.water.service;

import java.io.File;
import java.util.List;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.water.dto.NeftReconcillationDTO;
import com.abm.mainet.water.dto.PaymentGateWayReconcillationCsvDTO;

@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
public interface PaymentGateWayReconcillationCsvService {

	List<PaymentGateWayReconcillationCsvDTO> readCsvFileToDTO(File file, Employee employee);

	boolean checkPaymentGatewayCsvDuplicateData(String prnNo);

}
