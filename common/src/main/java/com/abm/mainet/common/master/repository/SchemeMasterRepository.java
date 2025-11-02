package com.abm.mainet.common.master.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.common.domain.SchemeMasterEntity;

public interface SchemeMasterRepository extends JpaRepository<SchemeMasterEntity, Long> {

    List<SchemeMasterEntity> findByOrgIdAndActive(Long orgId, String active);

    SchemeMasterEntity findBySchemeMasIdAndOrgId(Long schemeId, Long orgId);
    
    
    @Query("select count(1) from SchemeMasterEntity s where s.fromDate<= :date and  s.toDate>= :date "
    		+ " and s.schemeCode=:schemeCode and s.orgId=:orgId and s.active='A'  ")
    int isSchemeActiveByASchemeCodeAndDate(@Param("date")Date date,@Param("schemeCode") String schemeCode,@Param("orgId") Long orgId);

  
    @Query("select s from SchemeMasterEntity s where s.fromDate<= :date and  s.toDate>= :date " + 
    		"  and s.schemeCode=:schemeCode and s.orgId=:orgId and s.active='A' ")
    SchemeMasterEntity getSchemeActiveByASchemeCodeAndDate(@Param("date")Date date,@Param("schemeCode") String schemeCode,@Param("orgId") Long orgId);
    
    
}
