package com.abm.mainet.water.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.TbWtBinderMapping;
import com.abm.mainet.water.domain.TbWtBulletinBoard;

@Repository
public interface BulletinBoardRepository  extends JpaRepository<TbWtBulletinBoard,Long>{
	
	@Query(value = "SELECT * FROM TB_WT_BULLETON_BOARD WHERE BB_ISSUE_DATE <=:issueDate ORDER BY BB_ISSUE_DATE DESC", nativeQuery = true)
	List<TbWtBulletinBoard> getBulletinBoardByIssueDate(@Param("issueDate") Date issueDate);
	
	@Query(value = "SELECT * FROM TB_WT_BULLETON_BOARD WHERE BB_BULLETON_ID=:bulletinNo", nativeQuery = true)
	List<TbWtBulletinBoard> getBulletinBoardByBulletinNo(@Param("bulletinNo") long bulletinNo);
	
	
	

}
