/**
 * 
 */
package com.abm.mainet.common.repository;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.common.domain.TbReceiptDuplicateEntity;

/**
 * @author sarojkumar.yadav
 *
 */
@Primary
@Repository
public interface DuplicateReceiptRepository extends JpaRepository<TbReceiptDuplicateEntity, Long>{

    @Query("FROM TbReceiptDuplicateEntity r WHERE r.rmRcpId =:reciptId AND r.rmRcpNo =:receiptNo AND r.additionalRefNo=:refNo" )
	TbReceiptDuplicateEntity findByDupRcptByRcptIdAndrcptNoAndRefNo(@Param("reciptId") Long reciptId,@Param("receiptNo") String receiptNo,@Param("refNo") String refNo);

    /*@Query("select r from TbReceiptDuplicateEntity r WHERE r.additionalRefNo=:refNo" )
    List<TbReceiptDuplicateEntity> findDupReceiptByRefNo(@Param("refNo") String refNo);*/    
   
    //Defect. #89208 - cancelled receipt should not display
    @Query(value="(select a.* from tb_dup_receipt a, tb_receipt_mas b where a.RM_RCPTID=b.RM_RCPTID and a.RM_RCPTNO=b.RM_RCPTNO and a.ADDITIONAL_REF_NO=:refNo and b.RECEIPT_DEL_FLAG is null)\r\n" + 
    		"    union\r\n" + 
    		"    (select c.* from tb_dup_receipt c, tb_wt_oldbill_receipt d where c.RM_RCPTID=d.RECEIPT_ID and c.RM_RCPTNO=d.RECEIPT_CODE and c.ADDITIONAL_REF_NO=:refNo and d.ISDELETED='N')\r\n" + 
    		"    order by 1 desc" ,nativeQuery=true)
    List<TbReceiptDuplicateEntity> findDupReceiptByRefNo(@Param("refNo") String refNo);
}
