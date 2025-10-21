package com.enigmacamp.lc.entity;

public enum UserRole {
    USER("User"),
    ADMIN("Admin");

    private final String displayName;

    UserRole(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getRoleName(){
        return "ROLE_"+this.name();
    }
}
