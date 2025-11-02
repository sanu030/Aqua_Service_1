package com.abm.mainet.water.repository;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.abm.mainet.water.domain.TbWtProc4j;

public interface TbWtP4Proc4jRepository extends
        PagingAndSortingRepository<TbWtProc4j, Long> {

    TbWtProc4j findByIdnNo(String applicationId);

    TbWtProc4j findByAbmConnType(Long abmProc4iId);

}
