package com.abm.mainet.water.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.TbWtBulletinBoard;
import com.abm.mainet.water.domain.TbWtSulmMember;

@Repository
public interface UpdationInCCNSlumMembersRepository extends JpaRepository<TbWtSulmMember,Long>{
	
	
	@Query(value = "select * from TB_WT_SLUM_MEMBER where ISDELETED='N' and ABM_MEM_CCN_NO=:csCcn ORDER BY 1 DESC", nativeQuery = true)
	List<TbWtSulmMember> getSlumMember(@Param("csCcn") String csCcn);

}
