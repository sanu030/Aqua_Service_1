package com.abm.mainet.water.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.TbMeterMasEditEntity;

@Repository
public interface EditMeterMasterRepository extends JpaRepository<TbMeterMasEditEntity, Long> {
    
    @Query("select a from TbMeterMasEditEntity a where a.csCcn=:csCcn and a.orgid=:orgId and a.approvalStatus='P' order by a.editMrdId desc")
    TbMeterMasEditEntity getPendingApplicationForApproval(@Param("csCcn")String csCcn,@Param("orgId")Long orgId);
    
    
    TbMeterMasEditEntity findByEditMrdId(Long editMeterId);

}
