package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.NoDuesConnDetailsEntity;

@Repository
public interface NoDuesConnDetailsRepository extends JpaRepository<NoDuesConnDetailsEntity, Long> {
    

    @Query("select c from NoDuesConnDetailsEntity c where c.applicationId=:appId and c.orgId=:orgId and c.isDeleted='N'")
    List<NoDuesConnDetailsEntity> getConnDetailsByAppId(@Param("appId") String appId,@Param("orgId")  Long orgId); 
        

  

}
