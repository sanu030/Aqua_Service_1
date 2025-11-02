package com.abm.mainet.water.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.water.domain.PlumberMaster;

/**
 * Repository : PlumberMaster.
 */
@Primary @Repository
public interface PlumberMasterRepository extends CrudRepository<PlumberMaster, Long> {
    @Query("SELECT m.plumId FROM PlumberMaster m "
            + " WHERE m.plumLicNo =:plumLicNo AND ( :today  BETWEEN m.plumLicFromDate AND m.plumLicToDate OR "
            + " m.plumId in ( select r.plum_id from PlumberRenewalRegisterMaster r where :today between r.rn_fromdate AND r.rn_todate )) ")
    Long validatePlumberLicenceOutSideULB(@Param("plumLicNo") String plumLicNo, @Param("today") Date today);

    @Query("SELECT m.plumLicNo FROM PlumberMaster m  WHERE m.plumId=:plumbId ")
    String getPlumberLicenceNumber(@Param("plumbId") Long plumbId);

    @Query("SELECT m  FROM PlumberMaster m  WHERE m.orgid=:orgid ")
    List<PlumberMaster> getAllPlumber(@Param("orgid") Long orgid);

}
