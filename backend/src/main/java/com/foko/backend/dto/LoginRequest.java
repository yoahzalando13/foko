package com.foko.backend.dto;

public class LoginRequest {

    private String numeroUser;
    private String mdpUser;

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
}