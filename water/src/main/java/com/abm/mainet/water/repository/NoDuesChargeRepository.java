package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.NoDuesChargesEntity;

@Repository
public interface NoDuesChargeRepository extends JpaRepository<NoDuesChargesEntity, Long> {

    List<NoDuesChargesEntity> getByApplicationId(String applicationId);

}
