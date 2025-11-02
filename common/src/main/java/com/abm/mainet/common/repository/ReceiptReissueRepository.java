package com.abm.mainet.common.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.abm.mainet.common.domain.ReceiptReissueEntity;


@Repository
public interface ReceiptReissueRepository extends JpaRepository<ReceiptReissueEntity, Long>{

}

