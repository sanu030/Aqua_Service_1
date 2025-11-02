package com.abm.mainet.water.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.water.domain.TbWtRefundDepositMasterEntity;

@Primary @Repository
public interface RefundDepositMasterRepository extends JpaRepository<TbWtRefundDepositMasterEntity, Long> {

}
