package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.water.domain.TelescopicStructureEntity;

public interface TelescopicStructureRepository extends JpaRepository<TelescopicStructureEntity, Long>  {

	@Modifying
	@Query("update TelescopicStructureEntity set isdeleted='Y' where mtrId in(:meterIdList)" )
	void inActiveOldTelescopicEntryByMeterId(@Param("meterIdList")List<Long> meterIdList);
	
}
