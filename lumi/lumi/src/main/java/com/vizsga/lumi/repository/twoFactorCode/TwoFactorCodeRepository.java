package com.vizsga.lumi.repository.twoFactorCode;

import com.vizsga.lumi.model.TwoFactorCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Optional;

public interface TwoFactorCodeRepository extends JpaRepository<TwoFactorCode, Integer> {

    Optional<TwoFactorCode> findFirstByUser_IdAndIsDeletedFalseOrderByIdDesc(Integer userId);

    // a felhasználó összes még aktív kódját érvényteleníti (új kód kérésekor)
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("UPDATE TwoFactorCode c SET c.isDeleted = true, c.deletedAt = :now " +
            "WHERE c.user.id = :userId AND c.isDeleted = false")
    void invalidateActiveCodes(@Param("userId") Integer userId, @Param("now") LocalDateTime now);
}