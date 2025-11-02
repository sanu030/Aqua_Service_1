package com.abm.mainet.water.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abm.mainet.water.domain.AutoDCRReceiptEntity;

public interface AutoDCRReceiptRepository extends JpaRepository<AutoDCRReceiptEntity, Long> { 
    
    AutoDCRReceiptEntity findByReceiptNo(String receiptNo);

	AutoDCRReceiptEntity findByChallanNumber(String challanNo);
}
