package com.abm.mainet.water.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.water.domain.WaterRateChangeMasterEntity;

public interface WaterRateChangeMasterRepository extends
        PagingAndSortingRepository<WaterRateChangeMasterEntity, Long> {

    @Query(value="select RATE_CHANGE_DATE from tb_wt_ratedate_change_master e where (e.RATE_CHANGE_DATE between :fromdate and :todate) and e.RATE_CHRG=:rateChrg and "
    		+ "e.orgid=:orgid and e.isDeleted='N' and e.isActive='A' and e.RATE_CODE=:rateCode order by rate_id desc limit 1",nativeQuery = true)
    Date fetchRateChangeDate(@Param("fromdate") Date mtrdFrom, @Param("todate") Date mtrdTo, @Param("orgid") long orgid,
            @Param("rateChrg") String chargeFor, @Param("rateCode") String rateCode);
    
    @Query("select e.rateChangeDate from WaterRateChangeMasterEntity e where (e.rateChangeDate between :fromdate and :todate) and e.rateChrg=:rateChrg and e.orgid=:orgid and e.isDeleted='N' and e.isActive='A' order by rateId desc")
    Date fetchSewerageRateChangeDate(@Param("fromdate") Date mtrdFrom, @Param("todate") Date mtrdTo, @Param("orgid") long orgid,
            @Param("rateChrg") String chargeFor);

    @Query("select e.rateChangeDate from WaterRateChangeMasterEntity e where  e.rateChrg=:rateChangeFor and e.orgid=:orgid and (e.rateChangeDate between :fromdate and :todate) and e.isDeleted='N' and e.isActive='A' order by e.rateChangeDate asc ")
    List<Date> findFarudOrMisuseRateChange(@Param("rateChangeFor") String rateChangeFor, @Param("orgid") long orgid,
            @Param("fromdate") Date mtrdFrom, @Param("todate") Date mtrdTo);

}