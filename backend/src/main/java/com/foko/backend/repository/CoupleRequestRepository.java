package com.foko.backend.repository;

import com.foko.backend.model.CoupleRequest;
import com.foko.backend.model.CoupleRequestStatus;
import com.foko.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CoupleRequestRepository extends JpaRepository<CoupleRequest, Long> {

    List<CoupleRequest> findByReceveurAndStatut(User receveur, CoupleRequestStatus statut);

    List<CoupleRequest> findByDemandeur(User demandeur);

    Optional<CoupleRequest> findByDemandeurAndReceveurAndStatut(
            User demandeur,
            User receveur,
            CoupleRequestStatus statut
    );
}