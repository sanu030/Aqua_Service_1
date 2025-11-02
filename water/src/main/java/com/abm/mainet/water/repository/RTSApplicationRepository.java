package com.abm.mainet.water.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.water.domain.RTSApplicationsEntity;

public interface RTSApplicationRepository extends JpaRepository<RTSApplicationsEntity, Long> {
    
    @Query("select c from RTSApplicationsEntity c where c.applicationId=:appId and c.orgId=:orgId and c.isDeleted='N'")
    RTSApplicationsEntity getByApplicationId(@Param("appId") Long appId,@Param("orgId")  Long orgId);
}
