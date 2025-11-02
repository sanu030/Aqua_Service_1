package com.abm.mainet.water.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.water.domain.ComplaintWaterPressureEntity;

public interface ComplaintWaterPressureRpository extends JpaRepository<ComplaintWaterPressureEntity, Long> {
    
    @Query("select c from ComplaintWaterPressureEntity c where c.applicationId=:appId and c.orgId=:orgId and c.isDeleted='N'")
    ComplaintWaterPressureEntity getByApplicationId(@Param("appId") Long appId,@Param("orgId")  Long orgId);

}
