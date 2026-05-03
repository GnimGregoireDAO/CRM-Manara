package com.manara.tkeg.authentification.model;

public enum Role {
    ADMIN,
    PARENT,
    ANIMATEUR;

    public String getAuthority() {
        return this.name();
    }
}
