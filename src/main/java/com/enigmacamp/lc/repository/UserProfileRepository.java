package com.enigmacamp.lc.repository;

import com.enigmacamp.lc.entity.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
    List<UserProfile> findAllByIsDeletedFalse();
    Optional<UserProfile> findByIdAndIsDeletedFalse(Long id);

}
