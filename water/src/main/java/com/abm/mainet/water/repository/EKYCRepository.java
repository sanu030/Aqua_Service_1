package com.abm.mainet.water.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.water.domain.EKYCUpdateEntity;

public interface EKYCRepository extends JpaRepository<EKYCUpdateEntity, Long> {
    
    @Query("select c from EKYCUpdateEntity c where c.applicationId=:appId and c.orgId=:orgId and c.isDeleted='N'")
    EKYCUpdateEntity getByApplicationId(@Param("appId") Long appId,@Param("orgId")  Long orgId);
}

