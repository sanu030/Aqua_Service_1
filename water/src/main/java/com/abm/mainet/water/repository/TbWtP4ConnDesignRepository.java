package com.abm.mainet.water.repository;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.abm.mainet.water.domain.TbWtConnDesign;

public interface TbWtP4ConnDesignRepository extends
        PagingAndSortingRepository<TbWtConnDesign, Long> {

    TbWtConnDesign findByIdnNo(String applicationId);

    TbWtConnDesign findByCalcuTypeFkid(Long abmProc4iId);

}
