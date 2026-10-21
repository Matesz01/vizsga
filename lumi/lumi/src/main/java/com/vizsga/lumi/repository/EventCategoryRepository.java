package com.vizsga.lumi.repository;

import com.vizsga.lumi.model.EventCategories;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventCategoryRepository extends JpaRepository<EventCategories, Integer> {

    boolean existsByName(String name);
}