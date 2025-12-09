package com.mourad511.auth_service.repository;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mourad511.auth_service.module.UserEntity;

@Repository
public interface AuthJPARepository extends JpaRepository<UserEntity, UUID> {
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    UserEntity findByUsernameOrEmail(String username, String email);
}
