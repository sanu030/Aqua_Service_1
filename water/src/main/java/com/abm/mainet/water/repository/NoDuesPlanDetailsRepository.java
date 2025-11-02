package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.water.domain.NoDuesPlanDetailsEntity;

public interface NoDuesPlanDetailsRepository extends JpaRepository<NoDuesPlanDetailsEntity, Long> {

    
    @Query("select c from NoDuesPlanDetailsEntity c where c.applicationId=:appId and c.orgId=:orgId and c.isDeleted='N'")
    List<NoDuesPlanDetailsEntity> getPlanDetailsByAppId(@Param("appId") String appId,@Param("orgId") Long orgId);

}
