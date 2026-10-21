package com.vizsga.lumi.repository;

import com.vizsga.lumi.model.TicketType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TicketTypeRepository extends JpaRepository<TicketType, Integer> {

    List<TicketType> findAllByIsDeletedFalse();

    Optional<TicketType> findByIdAndIsDeletedFalse(Integer id);

    List<TicketType> findAllByEvent_IdAndIsDeletedFalse(Integer eventId);
}