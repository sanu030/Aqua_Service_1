/**
 * 
 */
package com.abm.mainet.common.integration.payment.service;

import com.abm.mainet.common.dto.CommonChallanDTO;

/**
 * @author sarojkumar.yadav
 *
 */
public interface IPostPaymentService {

    /**
     * method use to do task after payment gets success
     * 
     * @param PostPaymentDTO
     */
    public void postPaymentSuccess(final CommonChallanDTO CommonChallanDTO);

    /**
     * method use to do task after payment gets fail
     * 
     * @param PostPaymentDTO
     */
    public void postPaymentFailure(final CommonChallanDTO CommonChallanDTO);

}
