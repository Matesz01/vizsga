package com.vizsga.lumi.repository;

import com.vizsga.lumi.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EventRepository extends JpaRepository<Event, Integer> {

    List<Event> findAllByIsDeletedFalse();

    Optional<Event> findByIdAndIsDeletedFalse(Integer id);

}
