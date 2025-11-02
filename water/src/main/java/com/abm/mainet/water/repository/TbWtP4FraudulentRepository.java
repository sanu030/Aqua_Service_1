package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.abm.mainet.water.domain.TbWtP4Fraudulent;

public interface TbWtP4FraudulentRepository extends
        PagingAndSortingRepository<TbWtP4Fraudulent, Long> {

    List<TbWtP4Fraudulent> findByIdnNo(String applicationId);

    List<TbWtP4Fraudulent> findByCalculationtypefkid(Long abmProc4iId);

}
