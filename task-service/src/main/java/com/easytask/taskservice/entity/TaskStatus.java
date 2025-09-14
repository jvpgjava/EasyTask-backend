package com.easytask.taskservice.entity;

public enum TaskStatus {
    PENDING("Pendente"),
    IN_PROGRESS("Em Progresso"),
    COMPLETED("Concluída"),
    CANCELLED("Cancelada"),
    ON_HOLD("Em Espera");
    
    private final String displayName;
    
    TaskStatus(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
