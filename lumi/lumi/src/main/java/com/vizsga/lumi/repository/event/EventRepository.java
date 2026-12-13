package com.vizsga.lumi.repository.event;

import com.vizsga.lumi.model.event.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EventRepository extends JpaRepository<Event, Integer> {

    List<Event> findAllByIsDeletedFalse();
    List<Event> findAllByCategory(String category);
    Optional<Event> findByIdAndIsDeletedFalse(Integer id);
}