package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.NoDuesAuditNoteEntity;

@Repository
public interface NoDuesAuditNoteRepository extends JpaRepository<NoDuesAuditNoteEntity, Long> {

    List<NoDuesAuditNoteEntity> getByApplicationId(String applicationId);

}
