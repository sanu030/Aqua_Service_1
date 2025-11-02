package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.TbWtBinderMapping;

@Repository
public interface BinderMappingRepository extends JpaRepository<TbWtBinderMapping, Long> {

	@Query(value = "SELECT * FROM TB_WT_BINDER_MAPPING WHERE LOC_ID=:locId", nativeQuery = true)
	List<TbWtBinderMapping> getAllBinderMappingByLocId(@Param("locId") Long locId);
	
	@Query(value = "SELECT * FROM TB_WT_BINDER_MAPPING WHERE WATER_SUPPLY_ZONE=:zone and BINDER_NUMBER=:binder and LOC_ID=:locId", nativeQuery = true)
	List<TbWtBinderMapping> getAllBinderMappingListByZoneAndBinder(@Param("zone") String zone,@Param("binder") String binder,@Param("locId") Long locId);
	
	
    @Query(value = "select count(1) from tb_wt_binder_mapping a,designation b where a.DESG_ID=b.DSGID and b.DSGSHORTNAME=:desgShortCode and a.BINDER_NUMBER=:binderNumber", nativeQuery = true)
    Object checkBinderAssignToMs(@Param("desgShortCode") String desgShortCode, @Param("binderNumber") String binderNumber);
    
    @Query(value = "select A.* from tb_wt_binder_mapping a,designation b,employee c where a.MS_DESG_ID=b.DSGID and  A.MS_EMP_ID=c.EMPID and b.DSGSHORTNAME=:desgShortCode and a.BINDER_NUMBER=:binderNumber", nativeQuery = true)
	List<TbWtBinderMapping> checkBinderAssignToMSByBinderNumber(@Param("desgShortCode") String desgShortCode, @Param("binderNumber") String binderNumber);
	
    
    @Query(value = "select count(1) from tb_wt_binder_mapping where ms_emp_id=:msEmpId and mi_emp_id=:miEmpId and binder_number=:binderNumber and WATER_SUPPLY_ZONE=:waterSupplyZone", nativeQuery = true)
    Object isBinderAssignToMsAndMi(@Param("msEmpId") Long msEmpId,@Param("miEmpId") Long miEmpId,@Param("binderNumber") String binderNumber, @Param("waterSupplyZone") String waterSupplyZone);
    

	@Query(value = "SELECT * FROM TB_WT_BINDER_MAPPING WHERE BINDER_MAPPING_ID=:binderId", nativeQuery = true)
	TbWtBinderMapping getBinderMappingDetailsByBinderId(@Param("binderId") Long binderId);

}
