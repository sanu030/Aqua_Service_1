package com.abm.mainet.water.repository;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.abm.mainet.water.domain.TbWtEscewcBlkPeriod;

public interface Process3BlockPeriodRepository extends
        PagingAndSortingRepository<TbWtEscewcBlkPeriod, Long> {

    TbWtEscewcBlkPeriod findByIdnNo(String applicationId);

}
