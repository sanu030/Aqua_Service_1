package com.abm.mainet.water.service;

import java.io.File;
import java.util.Date;
import java.util.List;
import java.util.Set;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.water.dto.NeftReconcillationDTO;
import com.abm.mainet.water.dto.NeftReconcillationResponseDTO;

@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
public interface NeftReconcillService {

//	List<String> saveNeftDataFromCsv( NeftReconcillationDTO  neftReconcilList);

  //  TbWtCsmrInfoEntity getcsmrInfoByCcnNUm(String ccnNUm);

    List<NeftReconcillationDTO>  readCsvFileToDTO(File file,Employee employee,String csvType,Set<String> uniqueRecords);
    
    NeftReconcillationResponseDTO updateWaterBillThroughNeftData(NeftReconcillationDTO waterBillData , Set<String> uniqueResults);
    
   // void updateNeftCollection(String flag, String recptNo, String csCcn);
    
    boolean checkNeftCsvUpload(String csvName);

	boolean checkPaymentGatewayCsvUpload(String csvName);

    void readNeftfileAndAutoImport();

    void readNeftfileAndManualImport(Date date);
}
