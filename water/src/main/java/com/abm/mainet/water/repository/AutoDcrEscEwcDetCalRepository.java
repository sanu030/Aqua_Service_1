package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.TbWtAdcrEscEwcDetEntity;

@Repository
public interface AutoDcrEscEwcDetCalRepository  extends JpaRepository<TbWtAdcrEscEwcDetEntity, Long> {

    @Query(value = "select a from TbWtAdcrEscEwcDetEntity a where a.uid=:uid and a.adcrId=:adcrId and a.isDeleted='N'")
    List<TbWtAdcrEscEwcDetEntity> getEscEwcCalDetailsByUidNAdcrId(@Param("uid") String uid,@Param("adcrId") Long adcrId);
}
