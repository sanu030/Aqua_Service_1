package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.abm.mainet.water.domain.ProcessTwoDetEntity;

public interface ProcesssTwoDetRepository extends
        PagingAndSortingRepository<ProcessTwoDetEntity, Long> {

    List<ProcessTwoDetEntity> findByIdnNo(String applicationId);

}
