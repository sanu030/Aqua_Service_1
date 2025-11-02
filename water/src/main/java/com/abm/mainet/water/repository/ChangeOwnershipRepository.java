package com.abm.mainet.water.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.water.domain.ChangeOwnershipEntity;

public interface ChangeOwnershipRepository extends JpaRepository<ChangeOwnershipEntity, Long> {
    
    @Query("select c from ChangeOwnershipEntity c where c.applicationId=:appId and c.orgId=:orgId and c.isDeleted='N'")
    ChangeOwnershipEntity getByApplicationId(@Param("appId") Long appId,@Param("orgId")  Long orgId);


}
