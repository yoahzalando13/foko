package com.foko.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "etat_user")
public class EtatUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_etat_user")
    private Integer idEtatUser;

    @Column(name = "libelle_etat_user", nullable = false, length = 50)
    private String libelleEtatUser;

    public EtatUser() {}

    public Integer getIdEtatUser() {
        return idEtatUser;
    }

    public void setIdEtatUser(Integer idEtatUser) {
        this.idEtatUser = idEtatUser;
    }

    public String getLibelleEtatUser() {
        return libelleEtatUser;
    }

    public void setLibelleEtatUser(String libelleEtatUser) {
        this.libelleEtatUser = libelleEtatUser;
    }
}