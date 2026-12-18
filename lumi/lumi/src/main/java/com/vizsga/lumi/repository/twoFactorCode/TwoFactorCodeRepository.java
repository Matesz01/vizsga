package com.vizsga.lumi.repository.twoFactorCode;

import com.vizsga.lumi.model.TwoFactorCode;
import org.springframework.data.jpa.repository.JpaRepository;



import java.util.Optional;

public interface TwoFactorCodeRepository extends JpaRepository<TwoFactorCode, Integer> {

    Optional<TwoFactorCode> findByUserIdAndIsDeletedFalse(Integer userId);
}