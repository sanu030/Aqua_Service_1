package com.abm.mainet.water.repository;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.abm.mainet.water.domain.TbWtP3Eligibility;

public interface Process3EligibilityRepository extends
        PagingAndSortingRepository<TbWtP3Eligibility, Long> {

    TbWtP3Eligibility findByIdnNo(String applicationId);

}
