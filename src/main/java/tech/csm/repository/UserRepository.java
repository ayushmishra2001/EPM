package tech.csm.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import tech.csm.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByUsername(String username);
}
