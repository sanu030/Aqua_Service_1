package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.water.domain.TbWtProc2b;

public interface Process3EscRepository extends
        PagingAndSortingRepository<TbWtProc2b, Long> {

    @Query("select sum(buaArea) from TbWtProc2b where idnNo=:applicationId and orgId=:orgId and isDeleted='N' group by idnNo")
    Double fechTotalBuiltUpArea(@Param("applicationId") String idnNo, @Param("orgId") long orgid);

    List<TbWtProc2b> findByIdnNo(String applicationId);

}
