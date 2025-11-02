package com.abm.mainet.water.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.water.domain.AbmDisputeEntity;

public interface AbmDisputeRepository extends JpaRepository<AbmDisputeEntity, Long> {
	
	@Query("select  d from AbmDisputeEntity d where d.dispCaseN=?1 and d.isdeleted='N' and dispCrDrId is null and dispId in ( select billDispId from ReceivableDemandEntry)")
	AbmDisputeEntity findByDispCaseN(String dispCaseN);	
	
	@Modifying
	@Query("update  AbmDisputeEntity d set d.dispCrDrId =:crDrId where d.dispId=:dispId")
	void updateAbmDisputeDispCrDrIdByDispId(@Param("dispId")Long dispId,@Param("crDrId")Long crDrId);	
	
	
}


