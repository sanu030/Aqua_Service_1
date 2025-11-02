package com.abm.mainet.water.repository;

import java.util.Date;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.water.domain.TbWtMinChargeEntity;

public interface TbWtMinChargeRepository extends JpaRepository<TbWtMinChargeEntity, Long>{

	
    @Query(value = "select a from TbWtMinChargeEntity a where a.meterSize=:meterSize and a.ccnCategory=:ccnCategory and a.minChargeFromDate=:minChargeFromDate and a.minChargeAmt=:minChargeAmt")
    TbWtMinChargeEntity getMinimumChargesByMtrSizeAndCcnCatAndFromDate(@Param("meterSize") Long meterSize,@Param("ccnCategory") Long ccnCategory,@Param("minChargeFromDate") Date minChargeFromDate,@Param("minChargeAmt") Double minChargeAmt);

    @Query(value = "select a from TbWtMinChargeEntity a where a.meterSize=:meterSize and a.ccnCategory=:ccnCategory and a.minChargeToDate is null")
    TbWtMinChargeEntity getMinimumChargesByMtrSizeAndCcnCat(@Param("meterSize") Long meterSize,@Param("ccnCategory") Long ccnCategory);
}
