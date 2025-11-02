package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.water.domain.ComplianceDetailsEntity;

public interface ComplianceDetailFormRepository extends JpaRepository<ComplianceDetailsEntity, Long>{
    
    @Query("SELECT a FROM ComplianceDetailsEntity a WHERE a.refNo=:refNo and a.isDeleted='N'")
    List<ComplianceDetailsEntity> getComplianceDetailsByApplicationId(@Param("refNo") String refNo);

}
