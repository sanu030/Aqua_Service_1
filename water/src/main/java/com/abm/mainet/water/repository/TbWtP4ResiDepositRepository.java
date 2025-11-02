package com.abm.mainet.water.repository;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.abm.mainet.water.domain.TbWtP4ResiDeposit;

public interface TbWtP4ResiDepositRepository extends
        PagingAndSortingRepository<TbWtP4ResiDeposit, Long> {

    TbWtP4ResiDeposit findByIdnNo(String applicationId);

    TbWtP4ResiDeposit findByCalculationtypefkid(Long abmProc4iId);

}
