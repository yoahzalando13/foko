package com.foko.backend.dto;

public class UserPreferenceRequest {

    private int agePreference;

    public UserPreferenceRequest() {}

    public int getAgePreference() {
        return agePreference;
    }

    public void setAgePreference(int agePreference) {
        this.agePreference = agePreference;
    }
}