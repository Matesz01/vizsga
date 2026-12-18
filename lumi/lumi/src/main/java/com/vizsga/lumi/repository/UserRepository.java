package com.vizsga.lumi.repository;

import com.vizsga.lumi.model.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
    boolean existsByPhoneNumber(String phoneNumber);

    Optional<User> findByEmail(String email);

    List<User> findAllByIsDeletedFalse();
    Optional<User> findByIdAndIsDeletedFalse(Integer id);
    Optional<User> findByUsername(String username);
}