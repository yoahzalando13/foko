package com.foko.backend.repository;

import com.foko.backend.model.User;
import com.foko.backend.model.UserConnexion;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUserConnexion(UserConnexion userConnexion);
}