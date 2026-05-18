package com.foko.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "user_connexion")
public class UserConnexion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(mappedBy = "userConnexion")
    private User user;
    
    @Column(name = "numero_user", nullable = false, unique = true, length = 15)
    private String numeroUser;

    @Column(name = "mdp_user", nullable = false)
    private String mdpUser;

    // Constructeur vide (obligatoire JPA)
    public UserConnexion() {}

    // Constructeur complet
    public UserConnexion(Long id, String numeroUser, String mdpUser) {
        this.id = id;
        this.numeroUser = numeroUser;
        this.mdpUser = mdpUser;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroUser() {
        return numeroUser;
    }

    public void setNumeroUser(String numeroUser) {
        this.numeroUser = numeroUser;
    }

    public String getMdpUser() {
        return mdpUser;
    }

    public void setMdpUser(String mdpUser) {
        this.mdpUser = mdpUser;
    }

    public User getUser() {
    return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}