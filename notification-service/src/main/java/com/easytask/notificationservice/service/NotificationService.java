package com.easytask.notificationservice.service;

import com.easytask.notificationservice.dto.NotificationCreateRequest;
import com.easytask.notificationservice.dto.NotificationResponse;
import com.easytask.notificationservice.entity.Notification;
import com.easytask.notificationservice.entity.NotificationStatus;
import com.easytask.notificationservice.entity.NotificationType;
import com.easytask.notificationservice.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class NotificationService {
    
    @Autowired
    private NotificationRepository notificationRepository;
    
    /**
     * Cria uma nova notificação
     */
    public NotificationResponse createNotification(NotificationCreateRequest request) {
        Notification notification = new Notification();
        notification.setTitle(request.getTitle());
        notification.setMessage(request.getMessage());
        notification.setType(request.getType());
        notification.setStatus(NotificationStatus.PENDING);
        notification.setRecipientUserId(request.getRecipientUserId());
        notification.setRecipientEmail(request.getRecipientEmail());
        notification.setSenderUserId(request.getSenderUserId());
        notification.setSenderName(request.getSenderName());
        notification.setRelatedEntityType(request.getRelatedEntityType());
        notification.setRelatedEntityId(request.getRelatedEntityId());
        notification.setIsRead(false);
        notification.setEmailSent(false);
        notification.setCreatedAt(LocalDateTime.now());
        
        Notification savedNotification = notificationRepository.save(notification);
        return convertToResponse(savedNotification);
    }
    
    /**
     * Busca notificação por ID
     */
    @Transactional(readOnly = true)
    public Optional<NotificationResponse> getNotificationById(Long id) {
        return notificationRepository.findById(id)
                .map(this::convertToResponse);
    }
    
    /**
     * Lista todas as notificações
     */
    @Transactional(readOnly = true)
    public List<NotificationResponse> getAllNotifications() {
        return notificationRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Lista notificações por usuário destinatário
     */
    @Transactional(readOnly = true)
    public List<NotificationResponse> getNotificationsByRecipient(Long recipientUserId) {
        return notificationRepository.findByRecipientUserIdOrderByCreatedAtDesc(recipientUserId)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Lista notificações não lidas por usuário
     */
    @Transactional(readOnly = true)
    public List<NotificationResponse> getUnreadNotificationsByUser(Long recipientUserId) {
        return notificationRepository.findByRecipientUserIdAndIsReadFalseOrderByCreatedAtDesc(recipientUserId)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Lista notificações por tipo
     */
    @Transactional(readOnly = true)
    public List<NotificationResponse> getNotificationsByType(NotificationType type) {
        return notificationRepository.findByTypeOrderByCreatedAtDesc(type)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Lista notificações por status
     */
    @Transactional(readOnly = true)
    public List<NotificationResponse> getNotificationsByStatus(NotificationStatus status) {
        return notificationRepository.findByStatusOrderByCreatedAtDesc(status)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Lista notificações por entidade relacionada
     */
    @Transactional(readOnly = true)
    public List<NotificationResponse> getNotificationsByRelatedEntity(String entityType, Long entityId) {
        return notificationRepository.findByRelatedEntityTypeAndRelatedEntityIdOrderByCreatedAtDesc(entityType, entityId)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Marca notificação como lida
     */
    public NotificationResponse markAsRead(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notificação não encontrada: " + id));
        
        notification.setIsRead(true);
        notification.setReadAt(LocalDateTime.now());
        notification.setUpdatedAt(LocalDateTime.now());
        
        Notification savedNotification = notificationRepository.save(notification);
        return convertToResponse(savedNotification);
    }
    
    /**
     * Marca notificação como enviada por email
     */
    public NotificationResponse markAsEmailSent(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notificação não encontrada: " + id));
        
        notification.setEmailSent(true);
        notification.setSentAt(LocalDateTime.now());
        notification.setUpdatedAt(LocalDateTime.now());
        
        Notification savedNotification = notificationRepository.save(notification);
        return convertToResponse(savedNotification);
    }
    
    /**
     * Atualiza status da notificação
     */
    public NotificationResponse updateNotificationStatus(Long id, NotificationStatus status) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notificação não encontrada: " + id));
        
        notification.setStatus(status);
        notification.setUpdatedAt(LocalDateTime.now());
        
        Notification savedNotification = notificationRepository.save(notification);
        return convertToResponse(savedNotification);
    }
    
    /**
     * Deleta notificação
     */
    public void deleteNotification(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notificação não encontrada: " + id));
        
        notificationRepository.delete(notification);
    }
    
    /**
     * Obtém estatísticas das notificações
     */
    @Transactional(readOnly = true)
    public NotificationStatsResponse getNotificationStats(Long userId) {
        long totalNotifications = userId != null ? 
            notificationRepository.countByRecipientUserId(userId) : notificationRepository.count();
        
        long unreadNotifications = userId != null ?
            notificationRepository.countByRecipientUserIdAndIsReadFalse(userId) : 0;
        
        long pendingNotifications = notificationRepository.countByStatus(NotificationStatus.PENDING);
        long sentNotifications = notificationRepository.countByStatus(NotificationStatus.SENT);
        long deliveredNotifications = notificationRepository.countByStatus(NotificationStatus.DELIVERED);
        
        return new NotificationStatsResponse(totalNotifications, unreadNotifications, pendingNotifications, sentNotifications, deliveredNotifications);
    }
    
    /**
     * Converte entidade para DTO de resposta
     */
    private NotificationResponse convertToResponse(Notification notification) {
        NotificationResponse response = new NotificationResponse();
        response.setId(notification.getId());
        response.setTitle(notification.getTitle());
        response.setMessage(notification.getMessage());
        response.setType(notification.getType());
        response.setStatus(notification.getStatus());
        response.setRecipientUserId(notification.getRecipientUserId());
        response.setRecipientEmail(notification.getRecipientEmail());
        response.setSenderUserId(notification.getSenderUserId());
        response.setSenderName(notification.getSenderName());
        response.setRelatedEntityType(notification.getRelatedEntityType());
        response.setRelatedEntityId(notification.getRelatedEntityId());
        response.setIsRead(notification.getIsRead());
        response.setEmailSent(notification.getEmailSent());
        response.setCreatedAt(notification.getCreatedAt());
        response.setUpdatedAt(notification.getUpdatedAt());
        response.setReadAt(notification.getReadAt());
        response.setSentAt(notification.getSentAt());
        return response;
    }
    
    /**
     * DTO para estatísticas das notificações
     */
    public static class NotificationStatsResponse {
        private long totalNotifications;
        private long unreadNotifications;
        private long pendingNotifications;
        private long sentNotifications;
        private long deliveredNotifications;
        
        public NotificationStatsResponse(long totalNotifications, long unreadNotifications, 
                                      long pendingNotifications, long sentNotifications, long deliveredNotifications) {
            this.totalNotifications = totalNotifications;
            this.unreadNotifications = unreadNotifications;
            this.pendingNotifications = pendingNotifications;
            this.sentNotifications = sentNotifications;
            this.deliveredNotifications = deliveredNotifications;
        }
        
        // Getters
        public long getTotalNotifications() { return totalNotifications; }
        public long getUnreadNotifications() { return unreadNotifications; }
        public long getPendingNotifications() { return pendingNotifications; }
        public long getSentNotifications() { return sentNotifications; }
        public long getDeliveredNotifications() { return deliveredNotifications; }
    }
}
