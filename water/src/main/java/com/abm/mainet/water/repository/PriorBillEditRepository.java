package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.TbWtPriorBillUpdate;
@Repository
public interface PriorBillEditRepository extends JpaRepository<TbWtPriorBillUpdate, Long>{
	   @Query(value = "select * from tb_wt_priorbill_update WHERE ccn_number=:csCcn and GROUP_REFF=:groupRef and APROVAL_FLAG='P'", nativeQuery = true)
	   List<TbWtPriorBillUpdate> fetchUpdatedPriorTo2001BillDetailsByCsCcn(@Param(value = "csCcn") String csCcn, @Param(value = "groupRef") Long groupRef);
	   
	   @Query(value = "select * from tb_wt_priorbill_update WHERE isbillpaid='N' and APROVAL_FLAG='P' and PRIORBILL_UPDATE_ID  in (:updateBillId)", nativeQuery = true)
	   List<TbWtPriorBillUpdate> fetchBillUpdateByBillId(@Param(value = "updateBillId") List<Long> updateBillId);
	   
	   @Query(value = "select PRIORBILL_UPDATE_ID from tb_wt_priorbill_update order by PRIORBILL_UPDATE_ID desc limit 1 ",nativeQuery = true)
	   Object fetchPriorBillId();
}
