/**
 *
 */
package com.abm.mainet.common.integration.payment.dao;

import java.util.List;
import java.util.Map;

import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.integration.payment.entity.PGBankDetail;
import com.abm.mainet.common.integration.payment.entity.PGBankParameter;
import com.abm.mainet.common.integration.payment.entity.PaymentTransactionMas;

/**
 * @author umashanker.kanaujiya
 *
 */
public interface PaymentDAO {

    /**
     * @return Long
     */
    Long genrateTrackId();

    /**
     * @param paymentTransactionMas
     */
    void savePaymentTransaction(PaymentTransactionMas paymentTransactionMas);

    /**
     * @param cbBankid
     * @param orgId
     * @return List<PGBankParameter>
     */
    List<PGBankParameter> getMerchantMasterParamByBankId(Long cbBankid, long orgId);

    /**
     * @param cbBankid
     * @param orgId
     * @return ViewBankMaster
     */
    PGBankDetail getBankDetailByBankId(Long cbBankid, Long orgId);

    /**
     * @param txnid
     * @return PaymentTransactionMas
     */
    PaymentTransactionMas getOnlineTransactionMasByTrackId(Long txnid);

    /**
     * @param paymentTransactionMas
     */
    PaymentTransactionMas updateOnlineTransactionMas(PaymentTransactionMas paymentTransactionMas);

    /**
     * @param orgid
     * @return Map<Long, String>
     */
    Map<Long, String> getAllPgBank(Long orgid);

    /**
     * @param smServiceId
     * @param orgid
     * @return String
     */
    String getServiceShortName(Long smServiceId, Long orgid);

    /**
     * @param serviceShortName
     * @param orgId
     * @return ServiceMaster
     */
    ServiceMaster getServiceName(String serviceShortName, Long orgId);

    
    /**
     * @param cbBankName
     * @param orgId
     * @return ViewBankMaster
     */
    PGBankDetail getBankDetailByBankName(final String cbBankName, final Long orgId);

	List<PaymentTransactionMas> getPaymentMasterListById(Long tranCmId);

    PaymentTransactionMas getTransactionBGyTxnId(
            Long txnId);
    
    public PGBankDetail getBankDetailByMerchantId(String merchantId, Long orgId);

    public long getCountByTransactionId(String recvMihpayid, Long orgId);

    public void saveTranscationBeforeResponse(PaymentTransactionMas paymentTransactionMas);

	public PaymentTransactionMas getTransMasByMihpayId(String recvMihpayid);

    /*
     * Object[] getPgBankList(String bankName); List<Object[]> getpgBankParamList(Long pgId);
     */
	public String getCsmrInfoByCsId(Long csId);

    List<Object[]> getcreditNoteCsvDataBytxnId(Long txnId);
}
