package com.easytask.notificationservice.dto;

import com.easytask.notificationservice.entity.NotificationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class NotificationCreateRequest {
    
    @NotBlank(message = "Título é obrigatório")
    private String title;
    
    @NotBlank(message = "Mensagem é obrigatória")
    private String message;
    
    @NotNull(message = "Tipo é obrigatório")
    private NotificationType type = NotificationType.INFO;
    
    @NotNull(message = "ID do usuário destinatário é obrigatório")
    private Long recipientUserId;
    
    private String recipientEmail;
    private Long senderUserId;
    private String senderName;
    private String relatedEntityType;
    private Long relatedEntityId;
    
    // Construtores
    public NotificationCreateRequest() {}
    
    public NotificationCreateRequest(String title, String message, Long recipientUserId, NotificationType type) {
        this.title = title;
        this.message = message;
        this.recipientUserId = recipientUserId;
        this.type = type;
    }
    
    // Getters e Setters
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public NotificationType getType() {
        return type;
    }
    
    public void setType(NotificationType type) {
        this.type = type;
    }
    
    public Long getRecipientUserId() {
        return recipientUserId;
    }
    
    public void setRecipientUserId(Long recipientUserId) {
        this.recipientUserId = recipientUserId;
    }
    
    public String getRecipientEmail() {
        return recipientEmail;
    }
    
    public void setRecipientEmail(String recipientEmail) {
        this.recipientEmail = recipientEmail;
    }
    
    public Long getSenderUserId() {
        return senderUserId;
    }
    
    public void setSenderUserId(Long senderUserId) {
        this.senderUserId = senderUserId;
    }
    
    public String getSenderName() {
        return senderName;
    }
    
    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }
    
    public String getRelatedEntityType() {
        return relatedEntityType;
    }
    
    public void setRelatedEntityType(String relatedEntityType) {
        this.relatedEntityType = relatedEntityType;
    }
    
    public Long getRelatedEntityId() {
        return relatedEntityId;
    }
    
    public void setRelatedEntityId(Long relatedEntityId) {
        this.relatedEntityId = relatedEntityId;
    }
}
