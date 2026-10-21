package com.vizsga.lumi.repository;

import com.vizsga.lumi.model.TwoFactorCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface TwoFactorCodeRepository extends JpaRepository<TwoFactorCode, Integer> {

    Optional<TwoFactorCode> findFirstByUser_IdAndUsedFalseAndIsDeletedFalseOrderByIdDesc(Integer userId);

    @Modifying
    @Query("update TwoFactorCode c set c.used = true where c.user.id = :userId and c.used = false")
    void invalidateActiveCodes(@Param("userId") Integer userId);
}