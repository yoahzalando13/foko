package com.foko.backend.repository;

import com.foko.backend.model.EtatUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtatUserRepository extends JpaRepository<EtatUser, Integer> {
}