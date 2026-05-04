package com.foko.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "user_detail")
public class UserDetail {

    @Id
    private Long id;

    private String couleurPreferer;
    private String couleurPeau;
    private int taille;
    private int poids;
    private String morphologie;
    private String genre;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id_user")
    private User user;

    public UserDetail() {}

    // getters & setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCouleurPreferer() {
        return couleurPreferer;
    }

    public void setCouleurPreferer(String couleurPreferer) {
        this.couleurPreferer = couleurPreferer;
    }

    public String getCouleurPeau() {
        return couleurPeau;
    }

    public void setCouleurPeau(String couleurPeau) {
        this.couleurPeau = couleurPeau;
    }

    public int getTaille() {
        return taille;
    }

    public void setTaille(int taille) {
        this.taille = taille;
    }

    public int getPoids() {
        return poids;
    }

    public void setPoids(int poids) {
        this.poids = poids;
    }

    public String getMorphologie() {
        return morphologie;
    }

    public void setMorphologie(String morphologie) {
        this.morphologie = morphologie;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}