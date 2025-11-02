package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.abm.mainet.water.domain.TbWtAdcrComplianceDetail;

public interface TbWtAdcrComplianceDetailRepository extends JpaRepository<TbWtAdcrComplianceDetail, Long> {

    @Query(value = "SELECT * FROM TB_WT_ADCR_COMPLIANCE_DETAILS WHERE (ABM_ADCR_IDNID=:appId or ABM_ADCR_IDNID=:RefId)", nativeQuery = true)
    List<TbWtAdcrComplianceDetail> getAdcrComplianceDocsByIdnId(@Param("appId") String appId, @Param("RefId") String RefId);
}
