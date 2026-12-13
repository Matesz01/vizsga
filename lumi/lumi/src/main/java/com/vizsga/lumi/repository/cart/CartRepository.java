package com.vizsga.lumi.repository.cart;

import com.vizsga.lumi.model.cart.Cart;
import com.vizsga.lumi.model.cart.TableSize;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Integer> {

    @EntityGraph(attributePaths = {"event", "user"})
    Optional<Cart> findByIdAndIsDeletedFalse(Integer id);

    @EntityGraph(attributePaths = "event")
    List<Cart> findAllByIsDeletedFalseOrderByIdDesc();

    @EntityGraph(attributePaths = "event")
    List<Cart> findAllByUser_IdAndIsDeletedFalseOrderByIdDesc(Integer userId);

    @EntityGraph(attributePaths = "event")
    List<Cart> findAllByUser_IdAndIsReservedAndIsDeletedFalseOrderByIdDesc(Integer userId, Boolean isReserved);

    @EntityGraph(attributePaths = "event")
    List<Cart> findAllByTableSizeAndIsDeletedFalseOrderByIdDesc(TableSize tableSize);

    boolean existsByUser_IdAndEvent_IdAndIsDeletedFalse(Integer userId, Integer eventId);


    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("UPDATE Cart c SET c.isReserved = true " +
            "WHERE c.id = :id AND c.quantity = :quantity AND c.isReserved = false AND c.isDeleted = false")
    int markReserved(@Param("id") Integer id, @Param("quantity") int quantity);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("UPDATE Cart c SET c.isReserved = false " +
            "WHERE c.id = :id AND c.quantity = :quantity AND c.isReserved = true AND c.isDeleted = false")
    int markUnreserved(@Param("id") Integer id, @Param("quantity") int quantity);


    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("UPDATE Cart c SET c.quantity = :newQuantity " +
            "WHERE c.id = :id AND c.quantity = :oldQuantity AND c.isReserved = :reserved AND c.isDeleted = false")
    int updateQuantity(@Param("id") Integer id,
                       @Param("oldQuantity") int oldQuantity,
                       @Param("newQuantity") int newQuantity,
                       @Param("reserved") boolean reserved);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("UPDATE Cart c SET c.isDeleted = true, c.deletedAt = :now, c.isReserved = false " +
            "WHERE c.id = :id AND c.quantity = :quantity AND c.isReserved = :reserved AND c.isDeleted = false")
    int markDeleted(@Param("id") Integer id,
                    @Param("quantity") int quantity,
                    @Param("reserved") boolean reserved,
                    @Param("now") LocalDateTime now);
}