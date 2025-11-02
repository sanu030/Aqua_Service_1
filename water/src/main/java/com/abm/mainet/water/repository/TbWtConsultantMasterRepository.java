package com.abm.mainet.water.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.ConsultantMaster;
@Repository
public interface TbWtConsultantMasterRepository extends JpaRepository<ConsultantMaster,Long> {

}
