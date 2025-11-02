package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.TbWtAdcrEscDetEntity;

@Repository
public interface AutoDcrEscCalDetRepository extends JpaRepository<TbWtAdcrEscDetEntity, Long> {

    
    @Query(value = "select a from TbWtAdcrEscDetEntity a where a.uid=:uid and a.adcrId=:adcrId and a.isDeleted='N'")
    List<TbWtAdcrEscDetEntity> getEscCalDetailsByUidNAdcrId(@Param("uid") String uid,@Param("adcrId") Long adcrId);  
}
