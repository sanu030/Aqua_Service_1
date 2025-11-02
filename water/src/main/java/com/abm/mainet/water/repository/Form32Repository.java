package com.abm.mainet.water.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.Form32Entity;

@Repository
public interface Form32Repository extends JpaRepository<Form32Entity, Long> {

    @Query("select c from Form32Entity c where c.refNo=:refNo and c.csId=:csId and c.isDeleted='N'")
    Form32Entity findByRefNoNCsId(@Param("refNo") String refNo ,@Param("csId") Long csId);

}
