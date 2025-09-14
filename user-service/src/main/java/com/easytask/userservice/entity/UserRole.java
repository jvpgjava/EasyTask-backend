package com.easytask.userservice.entity;

public enum UserRole {
    USER("Usuário"),
    MANAGER("Gerente"),
    ADMIN("Administrador");
    
    private final String displayName;
    
    UserRole(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
