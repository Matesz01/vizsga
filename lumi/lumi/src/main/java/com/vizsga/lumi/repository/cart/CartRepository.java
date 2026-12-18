package com.vizsga.lumi.repository.cart;

import com.vizsga.lumi.model.cart.Cart;
import com.vizsga.lumi.model.cart.TableSize;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;
import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Integer> {

    @EntityGraph(attributePaths = {"event", "user"})
    Optional<Cart> findByIdAndIsDeletedFalse(Integer id);

    @EntityGraph(attributePaths = "event")
    List<Cart> findAllByIsDeletedFalse();

    @EntityGraph(attributePaths = "event")
    List<Cart> findAllByUser_IdAndIsDeletedFalse(Integer userId);

    @EntityGraph(attributePaths = "event")
    List<Cart> findAllByUser_IdAndIsReservedAndIsDeletedFalse(Integer userId, Boolean isReserved);

    @EntityGraph(attributePaths = "event")
    List<Cart> findAllByTableSizeAndIsDeletedFalse(TableSize tableSize);

    boolean existsByUser_IdAndEvent_IdAndIsDeletedFalse(Integer userId, Integer eventId);

}