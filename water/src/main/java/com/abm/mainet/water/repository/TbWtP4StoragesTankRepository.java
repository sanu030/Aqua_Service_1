package com.abm.mainet.water.repository;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.abm.mainet.water.domain.TbWtStoragesTank;

public interface TbWtP4StoragesTankRepository extends
        PagingAndSortingRepository<TbWtStoragesTank, Long> {

    TbWtStoragesTank findByIdnNo(String applicationId);

    TbWtStoragesTank findByCalcuTypeFkid(Long abmProc4iId);

}
