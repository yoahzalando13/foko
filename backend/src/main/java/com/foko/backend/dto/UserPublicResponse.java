package com.foko.backend.dto;

public class UserPublicResponse {

    private Long id;
    private String nomUser;
    private String prenomUser;
    private int ageUser;
    private String etatUser;

    public UserPublicResponse(Long id, String nomUser, String prenomUser, int ageUser, String etatUser) {
        this.id = id;
        this.nomUser = nomUser;
        this.prenomUser = prenomUser;
        this.ageUser = ageUser;
        this.etatUser = etatUser;
    }

    public Long getId() {
        return id;
    }

    public String getNomUser() {
        return nomUser;
    }

    public String getPrenomUser() {
        return prenomUser;
    }

    public int getAgeUser() {
        return ageUser;
    }

    public String getEtatUser() {
        return etatUser;
    }
}
    
