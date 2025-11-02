package com.abm.mainet.cfc.challan.service;

import java.util.Map;

import com.abm.mainet.common.integration.payment.dto.PaymentRequestDTO;

public interface PushToPayService {

	PaymentRequestDTO callPushToPayAPIForPineLab(PaymentRequestDTO paymentRequestDTO);

	Map<String, Object> getTransactionStatus(PaymentRequestDTO paymentRequestDTO);

	Map<String, Object> cancelTransaction(PaymentRequestDTO paymentRequestDTO);
}
