package com.foko.backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "couple_request")
public class CoupleRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_couple_request")
    private Long idCoupleRequest;

    @ManyToOne
    @JoinColumn(name = "id_demandeur", nullable = false)
    private User demandeur;

    @ManyToOne
    @JoinColumn(name = "id_receveur", nullable = false)
    private User receveur;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut", nullable = false, length = 20)
    private CoupleRequestStatus statut;

    @Column(name = "date_demande")
    private LocalDateTime dateDemande;

    public CoupleRequest() {}

    @PrePersist
    public void prePersist() {
        if (dateDemande == null) {
            dateDemande = LocalDateTime.now();
        }
        if (statut == null) {
            statut = CoupleRequestStatus.EN_ATTENTE;
        }
    }

    public Long getIdCoupleRequest() {
        return idCoupleRequest;
    }

    public void setIdCoupleRequest(Long idCoupleRequest) {
        this.idCoupleRequest = idCoupleRequest;
    }

    public User getDemandeur() {
        return demandeur;
    }

    public void setDemandeur(User demandeur) {
        this.demandeur = demandeur;
    }

    public User getReceveur() {
        return receveur;
    }

    public void setReceveur(User receveur) {
        this.receveur = receveur;
    }

    public CoupleRequestStatus getStatut() {
        return statut;
    }

    public void setStatut(CoupleRequestStatus statut) {
        this.statut = statut;
    }

    public LocalDateTime getDateDemande() {
        return dateDemande;
    }

    public void setDateDemande(LocalDateTime dateDemande) {
        this.dateDemande = dateDemande;
    }
}