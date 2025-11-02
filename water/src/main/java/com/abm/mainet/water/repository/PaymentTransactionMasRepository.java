package com.abm.mainet.water.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.common.integration.payment.entity.PaymentTransactionMas;

public interface PaymentTransactionMasRepository extends
        PagingAndSortingRepository<PaymentTransactionMas, Long> {

    @Query("select b from PaymentTransactionMas b where b.tranCmId=:txnId")
    PaymentTransactionMas getTransactionBGyTxnId(
            @Param("txnId") Long txnId);

}
