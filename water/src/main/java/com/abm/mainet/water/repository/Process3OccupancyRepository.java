package com.abm.mainet.water.repository;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.abm.mainet.water.domain.TbWtP3Occupancy;

public interface Process3OccupancyRepository extends
        PagingAndSortingRepository<TbWtP3Occupancy, Long> {

    TbWtP3Occupancy findByIdnNo(String applicationId);

}
