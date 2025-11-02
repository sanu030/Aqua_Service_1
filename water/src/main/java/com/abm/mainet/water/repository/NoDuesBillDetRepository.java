package com.abm.mainet.water.repository;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.NoDuesBillDetEntity;

@Repository
public interface NoDuesBillDetRepository extends JpaRepository<NoDuesBillDetEntity, Serializable>{

    List<NoDuesBillDetEntity> getByApplicationId(String applicationId);
}
