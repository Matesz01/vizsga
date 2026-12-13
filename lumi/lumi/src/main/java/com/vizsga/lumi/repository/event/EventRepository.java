package com.vizsga.lumi.repository.event;

import com.vizsga.lumi.model.event.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface EventRepository extends JpaRepository<Event, Integer> {

    List<Event> findAllByIsDeletedFalseOrderByStartTimeAsc();

    Optional<Event> findByIdAndIsDeletedFalse(Integer id);

    List<Event> findAllByCategoryIgnoreCaseAndIsDeletedFalseOrderByStartTimeAsc(String category);


    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("UPDATE Event e SET e.capacityLeft = e.capacityLeft - :count " +
            "WHERE e.id = :id AND e.isDeleted = false AND e.capacityLeft >= :count")
    int decreaseCapacity(@Param("id") Integer id, @Param("count") int count);


    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("UPDATE Event e SET e.capacityLeft = e.capacityLeft + :count " +
            "WHERE e.id = :id AND e.capacityLeft + :count <= e.maxCapacity")
    int increaseCapacity(@Param("id") Integer id, @Param("count") int count);
}