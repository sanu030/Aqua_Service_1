package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.water.domain.TbWtExcessAmtDet;

;

public interface TbWtExcessAmtDetJpaRepository extends PagingAndSortingRepository<TbWtExcessAmtDet, Long> {

	@Query("select e from TbWtExcessAmtDet e where e.bmNo in(:bmNo) and e.orgId=:orgId")
	List<TbWtExcessAmtDet> findExcessAmountByBillNoAndOrgId(@Param("bmNo") List<String> bmNo, @Param("orgId") Long orgId);

}
