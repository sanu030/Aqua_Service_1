package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.NoDuesPriorOutstandingEntity;

@Repository
public interface NoDuesPriorOutstandingRepository extends JpaRepository<NoDuesPriorOutstandingEntity, Long> {

    List<NoDuesPriorOutstandingEntity> getByApplicationId(String applicationId);
    
    @Query(value="select CCN_NUMBER ,sum(TOTAL_AMOUNT - PAIDAMOUNT) total_outstanding, sum(PAIDAMOUNT) paid_amount, sum(WATER_CHARGES - PAID_WATER_CHARGE) as water, sum(SEWERAGE_CHARGES - PAID_SEW_CHARGE) sew, \r\n" + 
            "sum(METER_RENT - PAID_MRENT_CHARGE) mrent, sum(ADDITIONAL_CHARGE - PAID_ADD_CHARGE) addcharge from \r\n" + 
            "tb_wt_priorbill where ISBILLPAID='N' and ISDELETED='N' and ORGID=:orgId and CCN_NUMBER=:csCCn GROUP BY CCN_NUMBER",nativeQuery=true)
    Object[] getPriorOutStandingByCcnNo(@Param("csCCn")String csCcn ,@Param("orgId")Long orgId);

}
