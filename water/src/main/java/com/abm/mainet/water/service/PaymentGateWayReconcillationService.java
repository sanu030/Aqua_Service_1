package com.abm.mainet.water.service;

import java.util.List;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.integration.payment.dto.PaymentRequestDTO;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.PaymentGateWayReconcillationCsvDTO;

@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
public interface PaymentGateWayReconcillationService {

    List<LookUp> getPgbankDetails();

    PaymentRequestDTO getOnlineTransactionDet(PaymentRequestDTO paymentRequestDTO);

    TbCfcApplicationMstEntity getApplicantDetailsByAppID(String AppId);

   
    TbWtCsmrInfoEntity fetchConnectionByCsIdn(Long csIdn, Long orgid);
    
    void fetchingBillList(TbWtCsmrInfoEntity ccnData, CommonChallanDTO offline,PaymentRequestDTO paymentDTO);

	String getBankParamNameById(Long pgId, Long orgId, String pgName);

	PaymentRequestDTO getOnlineTransactionDetCSV(
			PaymentGateWayReconcillationCsvDTO paymentGateWayReconcillationCsvDTO);

	void updateTransactionData(String status, String BankRefNum, Long txnId, String pgSource, String description);

	void updateTransactionDataManual(String status, String BankRefNum, Long txnId, String pgSource);
 
}
