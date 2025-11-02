package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.water.domain.AutoDCRDocsEntity;

@Primary @Repository
public interface AutoDcrDocsRepository extends JpaRepository<AutoDCRDocsEntity, Long> {
    
    @Query(value = "select a from AutoDCRDocsEntity a where a.adcrId=:adcrId")
    List<AutoDCRDocsEntity> getByAutoDcrId(@Param("adcrId") Long adcrId);
    
    @Query(value = "select * from TB_WT_WATERCONN_IDN_ADCR_DOCS where ADCR_ID in(select ADCR_ID from tb_wt_waterconn_idn_adcr where IDN_ID=:appId)",nativeQuery=true)
    List<AutoDCRDocsEntity> getByApplicationId(@Param("appId") Long appId);

}
