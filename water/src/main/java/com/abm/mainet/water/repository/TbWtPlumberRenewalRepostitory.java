package com.abm.mainet.water.repository;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.abm.mainet.water.domain.PlumberRenewalRegisterMaster;

public interface TbWtPlumberRenewalRepostitory extends
        PagingAndSortingRepository<PlumberRenewalRegisterMaster, Long> {

}
