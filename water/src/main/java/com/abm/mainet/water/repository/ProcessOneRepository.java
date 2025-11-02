package com.abm.mainet.water.repository;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.water.domain.ProcessOneEntity;

@Primary @Repository
public interface ProcessOneRepository extends
        PagingAndSortingRepository<ProcessOneEntity, Long> {

    ProcessOneEntity findByIdnNo(String applicationId);

}
