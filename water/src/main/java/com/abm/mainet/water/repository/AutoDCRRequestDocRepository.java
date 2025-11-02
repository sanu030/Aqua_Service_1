package com.abm.mainet.water.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abm.mainet.water.domain.AutoDCRRequestDocEntity;

public interface AutoDCRRequestDocRepository extends JpaRepository<AutoDCRRequestDocEntity, Long> { 

    
    AutoDCRRequestDocEntity findByAppIdAndUid(Long appId, String uid);
}
