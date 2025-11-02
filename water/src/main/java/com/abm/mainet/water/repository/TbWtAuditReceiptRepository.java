package com.abm.mainet.water.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.AuditReceiptMaster;
import com.abm.mainet.water.domain.NoticesMaster;

@Repository
public interface TbWtAuditReceiptRepository extends JpaRepository<AuditReceiptMaster, Long> {
	
	@Query(value = "SELECT * FROM TB_WT_AUDIT_RECEIPT WHERE RM_RECEIPT_ID=:rmRcptid", nativeQuery = true)
	List<AuditReceiptMaster> getAuditReceiptByReceiptId(@Param("rmRcptid") Long rmRcptid);
	
	/*@Modifying
	@Query(value = "update tb_wt_notices set REMINDER_LETTER_1=:reminder1 ,UPDATED_BY=:updateBy ,UPDATED_DATE=:updateDate where  NOTICE_NO=:noticeNo", nativeQuery = true)
	void updateNoticeReminder(@Param("reminder1") String reminder1, @Param("updateBy") Long updateBy,@Param("updateDate") Date updateDate,@Param("noticeNo") String noticeNo);*/

}
