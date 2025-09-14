package com.easytask.notificationservice.entity;

public enum NotificationType {
    INFO("Informação"),
    WARNING("Aviso"),
    ERROR("Erro"),
    SUCCESS("Sucesso"),
    TASK_ASSIGNED("Tarefa Atribuída"),
    TASK_COMPLETED("Tarefa Concluída"),
    TASK_OVERDUE("Tarefa Vencida"),
    REMINDER("Lembrete");
    
    private final String displayName;
    
    NotificationType(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
