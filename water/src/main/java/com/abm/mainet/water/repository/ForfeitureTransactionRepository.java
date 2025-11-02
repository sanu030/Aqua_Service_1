package com.abm.mainet.water.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.abm.mainet.water.domain.ForfeitureTransEntity;
import org.springframework.context.annotation.Primary;

@Primary @Repository
public interface ForfeitureTransactionRepository extends JpaRepository<ForfeitureTransEntity, Long> {

}
