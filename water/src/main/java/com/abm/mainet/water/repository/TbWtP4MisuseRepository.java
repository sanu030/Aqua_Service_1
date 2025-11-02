package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.abm.mainet.water.domain.TbWtP4Misuse;

public interface TbWtP4MisuseRepository extends
        PagingAndSortingRepository<TbWtP4Misuse, Long> {

    List<TbWtP4Misuse> findByIdnNo(String applicationId);

    List<TbWtP4Misuse> findByCalculationtypefkid(Long abmProc4iId);

}
