package com.abm.mainet.cfc.objection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.cfc.objection.domain.TbObjectionEntity;

public interface ObjectionMastRepository extends JpaRepository<TbObjectionEntity, Long> {

    @Query("SELECT o from  TbObjectionEntity o WHERE o.orgId=:orgId"
            + " AND o.apmApplicationId=:appId AND o.serviceId=:serviceId")
    TbObjectionEntity getObjectionDetailByAppId(@Param("orgId") Long orgId, @Param("appId") Long appId,
            @Param("serviceId") Long serviceId);

    @Query("SELECT o from  TbObjectionEntity o WHERE o.orgId=:orgId" + " AND o.objectionNumber=:objNo")
    TbObjectionEntity getObjectionDetailByObjNo(@Param("orgId") Long orgId, @Param("objNo") String objNo);

    @Query("SELECT o from  TbObjectionEntity o WHERE o.orgId=:orgId" + " AND o.objectionId=:objectionId")
    TbObjectionEntity getObjectionDetailByObjId(@Param("orgId") Long orgId, @Param("objectionId") Long objectionId);

    @Query("SELECT o from  TbObjectionEntity o WHERE o.orgId=:orgId" + " AND o.billNo=:billNo")
    TbObjectionEntity getObjectionDetailByBillNo(@Param("orgId") Long orgId, @Param("billNo") String billNo);

    @Query("SELECT o from  TbObjectionEntity o WHERE o.objectionStatus='I'")
    List<TbObjectionEntity> getAllInactiveObjectionList();
}
