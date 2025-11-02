package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.common.domain.Employee;

public interface AquaEmployeeRepository extends JpaRepository<Employee, Long>{

	@Query(value="select * from employee e where  e.GM_ID=:gmId and e.ISDELETED='0' and e.LOCID in (\n" + 
			"select distinct p.LOC_UNDER_LOCATION from TB_LOCATION_MAS p \n" + 
			"where (p.LOC_UNDER_LOCATION in(select q.LOC_UNDER_LOCATION from TB_LOCATION_MAS q where (q.LOC_UNDER_LOCATION=:locId or q.LOC_ID=:locId)) \n" + 
			"or p.LOC_ID in(select r.LOC_UNDER_LOCATION from TB_LOCATION_MAS r where (r.LOC_UNDER_LOCATION=:locId or r.LOC_ID=:locId))\n" + 
			")  and  p.LOC_UNDER_LOCATION IS NOT NULL)\n" + 
			"union select * from employee e where  e.GM_ID=:gmId and e.ISDELETED='0' and  e.LOCID=:locId",nativeQuery=true)
	List<Employee> getEmployeeListBygmIdandLocId(@Param("gmId") long gmid, @Param("locId") Long locId);
	
}
