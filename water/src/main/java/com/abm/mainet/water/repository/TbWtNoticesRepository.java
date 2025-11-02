package com.abm.mainet.water.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.NoticesMaster;
import com.abm.mainet.water.domain.TbWtBulletinBoard;

@Repository
public interface TbWtNoticesRepository extends JpaRepository<NoticesMaster, Long> {
	
	
	@Query(value = "SELECT * FROM TB_WT_NOTICES WHERE CS_CCN=:csCcn And FLAG=:reportType", nativeQuery = true)
	List<NoticesMaster> getNoticesByCcnNoAndReportType(@Param("csCcn") String ccnNo,@Param("reportType") String reportType);
	
	@Query(value = "SELECT * FROM TB_WT_NOTICES WHERE CS_CCN=:csCcn", nativeQuery = true)
	List<NoticesMaster> getAllNoticesByCcnNo(@Param("csCcn") String ccnNo);
	
	
	@Query(value = "SELECT * FROM TB_WT_NOTICES WHERE NOTICE_NO=:noticeNo", nativeQuery = true)
	List<NoticesMaster> getNoticesByNoticeNo(@Param("noticeNo") String noticeNo);
	
	@Modifying
	@Query(value = "update tb_wt_notices set REMINDER_LETTER_1=:reminder1 ,UPDATED_BY=:updateBy ,UPDATED_DATE=:updateDate where  NOTICE_NO=:noticeNo", nativeQuery = true)
	void updateNoticeReminder(@Param("reminder1") String reminder1, @Param("updateBy") Long updateBy,@Param("updateDate") Date updateDate,@Param("noticeNo") String noticeNo);

}
