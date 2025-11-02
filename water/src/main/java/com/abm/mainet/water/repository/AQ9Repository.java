package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.TbWtCcnAq9Reading;

@Primary @Repository
public interface AQ9Repository extends
        PagingAndSortingRepository<TbWtCcnAq9Reading, Long> {

    @Query("select  d from TbWtCcnAq9Reading d where d.aqBillId=:aqBillId and d.isDeleted='N'")
    TbWtCcnAq9Reading findByAqBillId(@Param("aqBillId") long aqBillId);
    
    @Query("select  d from TbWtCcnAq9Reading d where d.aqCmrId=:aqCmrId and d.isDeleted='N'")
    TbWtCcnAq9Reading findByAqCmrId(@Param("aqCmrId") long aqCmrId);
    
    @Modifying
    @Query("update TbWtCcnAq9Reading d set d.isDeleted ='Y' where d.aqId=:aqId")
    void updateAq9ForRejetion(@Param("aqId") long aqId);
    
    @Query("select  d from TbWtCcnAq9Reading d where d.aqCmrId=:aqCmrId and d.isDeleted='N' order by d.createdDate desc")
    List<TbWtCcnAq9Reading> findByAqCmrIdOrderBycreatedDate(@Param("aqCmrId") long aqCmrId);

}
