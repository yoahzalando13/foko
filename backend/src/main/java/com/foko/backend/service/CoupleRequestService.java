package com.foko.backend.service;

import com.foko.backend.dto.CoupleRequestResponse;
import com.foko.backend.model.CoupleRequest;
import com.foko.backend.model.CoupleRequestStatus;
import com.foko.backend.model.User;
import com.foko.backend.model.UserConnexion;
import com.foko.backend.repository.CoupleRequestRepository;
import com.foko.backend.repository.UserConnexionRepository;
import com.foko.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoupleRequestService {

    private final CoupleRequestRepository coupleRequestRepository;
    private final UserConnexionRepository userConnexionRepository;
    private final UserRepository userRepository;

    public CoupleRequestService(
            CoupleRequestRepository coupleRequestRepository,
            UserConnexionRepository userConnexionRepository,
            UserRepository userRepository
    ) {
        this.coupleRequestRepository = coupleRequestRepository;
        this.userConnexionRepository = userConnexionRepository;
        this.userRepository = userRepository;
    }

    public CoupleRequestResponse sendRequest(String numero, Long receiverId) {

        User demandeur = getCurrentUser(numero);

        User receveur = userRepository.findById(receiverId)
                .orElseThrow(() -> new RuntimeException("Utilisateur destinataire introuvable"));

        if (demandeur.getId().equals(receveur.getId())) {
            throw new RuntimeException("Vous ne pouvez pas vous envoyer une demande à vous-même");
        }

        coupleRequestRepository
                .findByDemandeurAndReceveurAndStatut(demandeur, receveur, CoupleRequestStatus.EN_ATTENTE)
                .ifPresent(request -> {
                    throw new RuntimeException("Une demande est déjà en attente");
                });

        CoupleRequest request = new CoupleRequest();
        request.setDemandeur(demandeur);
        request.setReceveur(receveur);
        request.setStatut(CoupleRequestStatus.EN_ATTENTE);

        CoupleRequest saved = coupleRequestRepository.save(request);

        return toResponse(saved);
    }

    public List<CoupleRequestResponse> getReceivedRequests(String numero) {

        User receveur = getCurrentUser(numero);

        return coupleRequestRepository
                .findByReceveurAndStatut(receveur, CoupleRequestStatus.EN_ATTENTE)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<CoupleRequestResponse> getSentRequests(String numero) {

        User demandeur = getCurrentUser(numero);

        return coupleRequestRepository
                .findByDemandeur(demandeur)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public CoupleRequestResponse acceptRequest(String numero, Long requestId) {

        User currentUser = getCurrentUser(numero);

        CoupleRequest request = coupleRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Demande introuvable"));

        if (!request.getReceveur().getId().equals(currentUser.getId())) {
            throw new RuntimeException("Vous ne pouvez pas accepter cette demande");
        }

        if (request.getStatut() != CoupleRequestStatus.EN_ATTENTE) {
            throw new RuntimeException("Cette demande n'est plus en attente");
        }

        request.setStatut(CoupleRequestStatus.ACCEPTEE);

        CoupleRequest saved = coupleRequestRepository.save(request);

        return toResponse(saved);
    }

    public CoupleRequestResponse refuseRequest(String numero, Long requestId) {

        User currentUser = getCurrentUser(numero);

        CoupleRequest request = coupleRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Demande introuvable"));

        if (!request.getReceveur().getId().equals(currentUser.getId())) {
            throw new RuntimeException("Vous ne pouvez pas refuser cette demande");
        }

        if (request.getStatut() != CoupleRequestStatus.EN_ATTENTE) {
            throw new RuntimeException("Cette demande n'est plus en attente");
        }

        request.setStatut(CoupleRequestStatus.REFUSEE);

        CoupleRequest saved = coupleRequestRepository.save(request);

        return toResponse(saved);
    }

    private User getCurrentUser(String numero) {
        UserConnexion uc = userConnexionRepository.findByNumeroUser(numero)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        User user = uc.getUser();

        if (user == null) {
            throw new RuntimeException("Profil utilisateur non créé");
        }

        return user;
    }

    private CoupleRequestResponse toResponse(CoupleRequest request) {
        User demandeur = request.getDemandeur();
        User receveur = request.getReceveur();

        return new CoupleRequestResponse(
                request.getIdCoupleRequest(),

                demandeur.getId(),
                demandeur.getNomUser(),
                demandeur.getPrenomUser(),
                demandeur.getAgeUser(),

                receveur.getId(),
                receveur.getNomUser(),
                receveur.getPrenomUser(),
                receveur.getAgeUser(),

                request.getStatut().name(),
                request.getDateDemande()
        );
    }
}