package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.water.domain.TbWtEscewc;

public interface Process3EscEwcReposiory extends
        PagingAndSortingRepository<TbWtEscewc, Long> {

    @Query("select sum(totalBuaArea) from TbWtEscewc where idnNo=:applicationId and orgId=:orgId and isDeleted='N' group by idnNo")
    Double fechTotalBuiltUpArea(@Param("applicationId") String applicationId, @Param("orgId") long orgid);

    List<TbWtEscewc> findByIdnNo(String applicationId);

}
