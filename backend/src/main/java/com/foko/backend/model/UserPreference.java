package com.foko.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "user_preference")
public class UserPreference {

    @Id
    @Column(name = "id_user")
    private Long idUser;

    @Column(name = "age_preference")
    private int agePreference;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id_user")
    private User user;

    public UserPreference() {}

    public Long getIdUser() {
        return idUser;
    }

    public void setIdUser(Long idUser) {
        this.idUser = idUser;
    }

    public int getAgePreference() {
        return agePreference;
    }

    public void setAgePreference(int agePreference) {
        this.agePreference = agePreference;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}