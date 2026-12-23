package com.jovana.campbook.repository;

import com.jovana.campbook.entity.Campsite;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CampsiteRepository extends JpaRepository<Campsite, Long> {
    boolean existsByName(String name);
}
