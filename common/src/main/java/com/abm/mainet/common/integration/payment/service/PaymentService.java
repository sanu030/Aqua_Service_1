/**
 *
 */
package com.abm.mainet.common.integration.payment.service;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.http.ResponseEntity;

import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dto.PaymentDetailSearchDTO;
import com.abm.mainet.common.integration.dto.PaymentDetailsResponseDTO;
import com.abm.mainet.common.integration.dto.PaymentPostingDto;
import com.abm.mainet.common.integration.dto.ResponseMessageDto;
import com.abm.mainet.common.integration.payment.dto.PaymentRequestDTO;
import com.abm.mainet.common.integration.payment.entity.PaymentTransactionMas;

public interface PaymentService {

    void proceesTransactionOnApplication(HttpServletRequest httpServletRequest, PaymentRequestDTO payURequestDTO)
            throws FrameworkException;

    void proceesTransactionBeforePayment(HttpServletRequest httpServletRequest, PaymentRequestDTO payURequestDTO)
            throws FrameworkException;

    void proceesTransactionAfterPayment(Map<String, String> responseMap, Organisation organisation, Employee employee);

    PaymentTransactionMas proceesTransactionAfterPayment(Map<String, String> responseMap);

    void cancelTransactionBeforePayment(HttpServletRequest httpServletRequest, PaymentRequestDTO payURequestDTO)
            throws FrameworkException;

    Map<String, String> genrateResponse(Map<String, String> responseMap, String gatewayFlag, String sessionAmount, Long orgId,
            Integer langId);

    Map<Long, String> getAllPgBank(long orgId) throws FrameworkException;

    void castPosResponseAfterPayment(String url, Long txnId, String sendUrl, Long orgId);
    
    public CommonChallanDTO prepareOfflineRequest(Map<String, String> responseMap);
    
    public CommonChallanDTO insertIntoReceiptMaster(CommonChallanDTO requestDTO);

	public List<PaymentTransactionMas> getPaymentMasterListById(Long tranCmId);
	
	public PaymentTransactionMas getPaymentMasterByTxnId(Long tranCmId);

	public Map<String,Object> checkAuthorization(HttpServletRequest request);
    
    public String getEncryptDecryptKey(String bankShortCode,String orgCode);

    public ResponseMessageDto checkValidationForPaymentPostingV2 (PaymentPostingDto payDto, ResponseMessageDto messageDto);

    public ResponseMessageDto paymentPostingDataUpdate(HttpServletRequest request, PaymentPostingDto paymentPostingDto, String pgName) throws Exception;
    
    public long getCountByTransactionId(String tranCmId, String orgCode);

	public Map<String, String> getPaymentPostingStatus(String requestTransactionNo);

	public Organisation getOgrnByOrgCode(String orgCode);

	public Long getCountByApplNoOrLegacyNo(String applNo, String legacyApplNo, Long orgId, String deptCode);

	public PaymentDetailsResponseDTO fetchPaymentDetails(PaymentDetailSearchDTO paySearchDeatilDto, Long orgId);

	public ResponseEntity<?> getDetails(PaymentDetailSearchDTO paySearchDeatilDto);

    public CommonChallanDTO sendSMSAndEmail(CommonChallanDTO offline, String serviceName);

	Map<String,Object> getBillDetails(PaymentDetailSearchDTO paySearchDeatilDto,Organisation orgn,String EmpName);
	
	public ResponseMessageDto paymentPostingDataUpdateIndiaBank(HttpServletRequest request, PaymentPostingDto paymentPostingDto, String pgName,String ApiName) throws Exception;
	
	public Map<String, String> CheckRequestTransactionNo(String requestTransactionNo);

	Map<String, Object> getHeaderData(HttpServletRequest request);
	
	public PaymentTransactionMas getCheckPaymentPostingStatus(String requestTransactionNo);
    
	public String getCCNumber(Long csId);

	void updateOnlinePosTransactionMas(PaymentRequestDTO paymentRequestDTO);

}
