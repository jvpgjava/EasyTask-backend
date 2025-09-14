package com.easytask.notificationservice.entity;

public enum NotificationStatus {
    PENDING("Pendente"),
    SENT("Enviada"),
    DELIVERED("Entregue"),
    FAILED("Falhou"),
    READ("Lida");
    
    private final String displayName;
    
    NotificationStatus(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
