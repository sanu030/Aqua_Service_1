package com.abm.mainet.water.repository;

import java.util.Optional;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.abm.mainet.water.domain.ProcessTwoMasEntity;

public interface ProcessTwoMasRepository extends
        PagingAndSortingRepository<ProcessTwoMasEntity, Long> {

    Optional<ProcessTwoMasEntity> findByIdnNo(String applicationId);

}
