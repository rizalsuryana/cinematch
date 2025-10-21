package com.enigmacamp.lc.repository;

import com.enigmacamp.lc.entity.UserProfile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
//    boolean existsByUsername(String username);
//    boolean existsByUsernameAndIdNot(String username, Long id);

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);

    List<UserProfile> findAllByIsDeletedFalse();
    Page<UserProfile> findAllByIsDeletedFalse(Pageable pageable);
    Optional<UserProfile> findByIdAndIsDeletedFalse(Long id);

}
