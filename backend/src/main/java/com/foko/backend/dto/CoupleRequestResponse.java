package com.foko.backend.dto;

import java.time.LocalDateTime;

public class CoupleRequestResponse {

    private Long idCoupleRequest;
    private Long idDemandeur;
    private String nomDemandeur;
    private String prenomDemandeur;
    private int ageDemandeur;

    private Long idReceveur;
    private String nomReceveur;
    private String prenomReceveur;
    private int ageReceveur;

    private String statut;
    private LocalDateTime dateDemande;

    public CoupleRequestResponse(
            Long idCoupleRequest,
            Long idDemandeur,
            String nomDemandeur,
            String prenomDemandeur,
            int ageDemandeur,
            Long idReceveur,
            String nomReceveur,
            String prenomReceveur,
            int ageReceveur,
            String statut,
            LocalDateTime dateDemande
    ) {
        this.idCoupleRequest = idCoupleRequest;
        this.idDemandeur = idDemandeur;
        this.nomDemandeur = nomDemandeur;
        this.prenomDemandeur = prenomDemandeur;
        this.ageDemandeur = ageDemandeur;
        this.idReceveur = idReceveur;
        this.nomReceveur = nomReceveur;
        this.prenomReceveur = prenomReceveur;
        this.ageReceveur = ageReceveur;
        this.statut = statut;
        this.dateDemande = dateDemande;
    }

    public Long getIdCoupleRequest() {
        return idCoupleRequest;
    }

    public Long getIdDemandeur() {
        return idDemandeur;
    }

    public String getNomDemandeur() {
        return nomDemandeur;
    }

    public String getPrenomDemandeur() {
        return prenomDemandeur;
    }

    public int getAgeDemandeur() {
        return ageDemandeur;
    }

    public Long getIdReceveur() {
        return idReceveur;
    }

    public String getNomReceveur() {
        return nomReceveur;
    }

    public String getPrenomReceveur() {
        return prenomReceveur;
    }

    public int getAgeReceveur() {
        return ageReceveur;
    }

    public String getStatut() {
        return statut;
    }

    public LocalDateTime getDateDemande() {
        return dateDemande;
    }
}