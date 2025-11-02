package com.abm.mainet.water.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.water.domain.ConnectionRestorationEntity;

public interface ConnectionRestorationRepository extends JpaRepository<ConnectionRestorationEntity, Long> {
    
    @Query("select c from ConnectionRestorationEntity c where c.applicationId=:appId and c.orgId=:orgId and c.isDeleted='N'")
    ConnectionRestorationEntity getByApplicationId(@Param("appId") Long appId,@Param("orgId")  Long orgId);


}
    
    

