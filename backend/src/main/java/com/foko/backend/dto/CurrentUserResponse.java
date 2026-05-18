package com.foko.backend.dto;

public class CurrentUserResponse {

    private Long id;
    private String numeroUser;
    private String nomUser;
    private String prenomUser;
    private int ageUser;

    public CurrentUserResponse() {}

    public CurrentUserResponse(Long id, String numeroUser, String nomUser, String prenomUser, int ageUser) {
        this.id = id;
        this.numeroUser = numeroUser;
        this.nomUser = nomUser;
        this.prenomUser = prenomUser;
        this.ageUser = ageUser;
    }

    public Long getId() {
        return id;
    }

    public String getNumeroUser() {
        return numeroUser;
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
}