package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.water.domain.BillRejectedEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;

public interface BillRejectedRepository extends
        PagingAndSortingRepository<BillRejectedEntity, Long> {

    @Query("select a from BillRejectedEntity a where  a.billId=:billId ")
    BillRejectedEntity fetchRejectedData(@Param("billId") long bmIdno);

    @Query("select a from TbWtCsmrInfoEntity a where  a.csIdn=:csIdn ")
    TbWtCsmrInfoEntity getCcnForReciptPrinting(@Param("csIdn") Long csIdn);

    @Query("select a.billId,b.bmYear,b.cycleId,b.csIdn,b.bmBillConsumption,b.bmBilldt,a.rejId,a.billForwardTo,a.aewwRemark "
            + " from BillRejectedEntity a,TbWtBillMasEntity b,TbWtCsmrInfoEntity c where c.csIdn=b.csIdn and c.locId=:locId and  a.billId=b.bmIdno and  b.isDeleted='N' ")
    List<Object[]> fetchRejectedBillAll(@Param("locId") Long locId);

}
