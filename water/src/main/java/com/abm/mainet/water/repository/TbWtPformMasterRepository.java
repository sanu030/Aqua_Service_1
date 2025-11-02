package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.water.domain.TbWtPformMaster;

public interface TbWtPformMasterRepository extends
        JpaRepository<Employee, Long> {

    @Query("select m from TbWtPformMaster m where m.serviceId=:serviceId and m.connectionType=:connectionType order by m.dispSerialNo asc")
    List<TbWtPformMaster> fetchPformMaster(@Param("serviceId") Long serviceId, @Param("connectionType") Long csCcnCategory1);

    @Query("select m from TbWtPformMaster m where m.serviceId=:serviceId  order by m.dispSerialNo asc")
    List<TbWtPformMaster> fetchPformMaster(@Param("serviceId") Long serviceId);
    
    
	@Query(value="select * from employee e where  e.GM_ID=:gmId and e.ISDELETED='0' and e.LOCID in (\n" + 
			"select distinct p.LOC_UNDER_LOCATION from TB_LOCATION_MAS p \n" + 
			"where (p.LOC_UNDER_LOCATION in(select q.LOC_UNDER_LOCATION from TB_LOCATION_MAS q where (q.LOC_UNDER_LOCATION=:locId or q.LOC_ID=:locId)) \n" + 
			"or p.LOC_ID in(select r.LOC_UNDER_LOCATION from TB_LOCATION_MAS r where (r.LOC_UNDER_LOCATION=:locId or r.LOC_ID=:locId))\n" + 
			")  and  p.LOC_UNDER_LOCATION IS NOT NULL)\n" + 
			"union select * from employee e where  e.GM_ID=:gmId and e.ISDELETED='0' and  e.LOCID=:locId",nativeQuery=true)
	List<Employee> getEmployeeListBygmIdandLocId(@Param("gmId") long gmid, @Param("locId") Long locId);

}
