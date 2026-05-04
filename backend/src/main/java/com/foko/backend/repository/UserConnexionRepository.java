package com.foko.backend.repository;

import com.foko.backend.model.UserConnexion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserConnexionRepository extends JpaRepository<UserConnexion, Long> {

    Optional<UserConnexion> findByNumeroUser(String numeroUser);
}