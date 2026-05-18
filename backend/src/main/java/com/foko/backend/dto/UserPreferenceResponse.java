package com.foko.backend.dto;

public class UserPreferenceResponse {

    private Long idUser;
    private int agePreference;

    public UserPreferenceResponse(Long idUser, int agePreference) {
        this.idUser = idUser;
        this.agePreference = agePreference;
    }

    public Long getIdUser() {
        return idUser;
    }

    public int getAgePreference() {
        return agePreference;
    }
}