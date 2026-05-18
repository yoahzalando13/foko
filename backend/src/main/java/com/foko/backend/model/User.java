package com.foko.backend.model;

import jakarta.persistence.*;
import com.foko.backend.model.UserConnexion;

@Entity
@Table(name = "user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomUser;
    private String prenomUser;
    private int ageUser;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private UserConnexion userConnexion;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private UserPreference userPreference;

    @ManyToOne
    @JoinColumn(name = "id_etat_user", nullable = false)
    private EtatUser etatUser;


    public User() {}

    // getters & setters ici
    public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getNomUser() {
    return nomUser;
}

public void setNomUser(String nomUser) {
    this.nomUser = nomUser;
}

public String getPrenomUser() {
    return prenomUser;
}

public void setPrenomUser(String prenomUser) {
    this.prenomUser = prenomUser;
}

public int getAgeUser() {
    return ageUser;
}

public void setAgeUser(int ageUser) {
    this.ageUser = ageUser;
}

public UserConnexion getUserConnexion() {
    return userConnexion;
}

public void setUserConnexion(UserConnexion userConnexion) {
    this.userConnexion = userConnexion;
}
public UserPreference getUserPreference() {
    return userPreference;
}

public void setUserPreference(UserPreference userPreference) {
    this.userPreference = userPreference;
}

public EtatUser getEtatUser() {
    return etatUser;
}

public void setEtatUser(EtatUser etatUser) {
    this.etatUser = etatUser;
}

}