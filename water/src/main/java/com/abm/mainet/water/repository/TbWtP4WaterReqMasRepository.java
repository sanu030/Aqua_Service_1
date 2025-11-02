package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.abm.mainet.water.domain.TbWtP4WaterReqMas;

public interface TbWtP4WaterReqMasRepository extends
        PagingAndSortingRepository<TbWtP4WaterReqMas, Long> {

    List<TbWtP4WaterReqMas> findByIdnNo(String applicationId);

    List<TbWtP4WaterReqMas> findByCalcuTypeFkid(Long abmProc4iId);

}
