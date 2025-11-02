package com.abm.mainet.water.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.water.domain.NoDuesRemarkEntity;

public interface NoDuesRemarkRepository extends JpaRepository<NoDuesRemarkEntity, Long> {
    
    @Query(value="select * from TB_WT_ND_REMARKS where APPLICATIONID=:applicationId order by 1 desc limit 1",nativeQuery=true)
    NoDuesRemarkEntity getByApplicationId(@Param("applicationId") String applicationId);

}
