package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.abm.mainet.water.domain.TbWtProc2c;

public interface Process3ProRataRepository extends
        PagingAndSortingRepository<TbWtProc2c, Long> {

    List<TbWtProc2c> findByIdnNo(String applicationId);

}
