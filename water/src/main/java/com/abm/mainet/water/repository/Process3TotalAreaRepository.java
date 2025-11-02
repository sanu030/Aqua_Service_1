package com.abm.mainet.water.repository;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.abm.mainet.water.domain.TbWtProc2b1;

public interface Process3TotalAreaRepository extends
        PagingAndSortingRepository<TbWtProc2b1, Long> {

    TbWtProc2b1 findByIdnNo(String applicationId);

}
