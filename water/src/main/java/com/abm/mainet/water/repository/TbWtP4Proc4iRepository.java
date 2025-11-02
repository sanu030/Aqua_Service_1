package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.abm.mainet.water.domain.TbWtProc4i;

public interface TbWtP4Proc4iRepository extends
        PagingAndSortingRepository<TbWtProc4i, Long> {

    List<TbWtProc4i> findByIdnNo(String applicationId);

}
