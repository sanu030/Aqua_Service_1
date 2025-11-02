package com.abm.mainet.water.repository;

import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.DBDMeterInfoEntity;

@Primary
@Repository
public interface DBDMeterInfoRepository extends JpaRepository<DBDMeterInfoEntity, Long> {

}
