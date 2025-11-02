package com.abm.mainet.water.repository;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.abm.mainet.water.domain.TbWtProc3i;

public interface Process3BySystemRepository extends
        PagingAndSortingRepository<TbWtProc3i, Long> {

    TbWtProc3i findByAbmIdnno(String applicationId);

}
