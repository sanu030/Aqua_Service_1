package com.abm.mainet.water.service;

import java.util.List;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.rest.dto.CustomerBillingDataDto;

@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
public interface CustomerBillDetailsService {

	

	List<CustomerBillingDataDto>  fetchCustomerBillDetails(String fromDate, String toDate);
}
