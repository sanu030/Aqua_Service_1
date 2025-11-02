package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.abm.mainet.water.domain.TbWtP4CommDeposit;

public interface TbWtP4CommDepositRepository extends
        PagingAndSortingRepository<TbWtP4CommDeposit, Long> {

    List<TbWtP4CommDeposit> findByIdnNo(String applicationId);

    List<TbWtP4CommDeposit> findByCalculationtypefkid(Long abmProc4iId);

}
