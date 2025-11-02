package com.abm.mainet.water.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.TbWtAdcrEscEwcMasEntity;

@Repository
public interface AutoDcrEscEwcCalMasRepository extends JpaRepository<TbWtAdcrEscEwcMasEntity, Long> {

    
    @Query(value = "select a from TbWtAdcrEscEwcMasEntity a where a.uid=:uid and a.mode=:mode and a.isDeleted='N'")
    TbWtAdcrEscEwcMasEntity getByUid(@Param("uid") String uid,@Param("mode") String mode);  
    
   
}
