package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.TbWtComplianceRejectionRemarkEntity;

@Repository
public interface ComplianceRejectionRemarkRepository extends JpaRepository<TbWtComplianceRejectionRemarkEntity, Long> {
    
    @Query("select c from TbWtComplianceRejectionRemarkEntity c where c.comFormRefNo=:refNo and c.idnId=:idnId and c.isDeleted='N'")
    List<TbWtComplianceRejectionRemarkEntity> findByRefNoNIdnId(@Param("refNo") String refNo ,@Param("idnId") Long idnId);

}
