package com.abm.mainet.common.integration.payment.service;

import java.util.Map;

public interface CreditNotePaymentService {

    Map<String, String> generateOtpForCreditNote(Map<String, String> responseMap) ;    
    
    Map<String, String> authenticateOtpOfCreditNote(Map<String, String> responseMap) ;
    
    Map<String, String> creditNotePostingToSAP(Map<String, String> responseMap) ;
    
    
}
