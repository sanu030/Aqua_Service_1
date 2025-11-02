package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.TbWtPriorbill;

@Repository
public interface PriorBillRepository extends JpaRepository<TbWtPriorbill, Long>{

	 @Query(value = "select * from tb_wt_priorbill where isbillpaid='N' and isdeleted='N' and priorbill_id in (:billIdList)", nativeQuery = true)
	   List<TbWtPriorbill> fetchPriorTo2001BillByBillId(@Param(value = "billIdList") List<Long> billIdList);
}
