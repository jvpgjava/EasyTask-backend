package com.easytask.notificationservice.repository;

import com.easytask.notificationservice.entity.Notification;
import com.easytask.notificationservice.entity.NotificationStatus;
import com.easytask.notificationservice.entity.NotificationType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    
    /**
     * Busca notificações por usuário destinatário
     */
    List<Notification> findByRecipientUserIdOrderByCreatedAtDesc(Long recipientUserId);
    
    /**
     * Busca notificações por usuário destinatário e status
     */
    List<Notification> findByRecipientUserIdAndStatusOrderByCreatedAtDesc(Long recipientUserId, NotificationStatus status);
    
    /**
     * Busca notificações por usuário destinatário e tipo
     */
    List<Notification> findByRecipientUserIdAndTypeOrderByCreatedAtDesc(Long recipientUserId, NotificationType type);
    
    /**
     * Busca notificações não lidas por usuário
     */
    List<Notification> findByRecipientUserIdAndIsReadFalseOrderByCreatedAtDesc(Long recipientUserId);
    
    /**
     * Busca notificações por tipo
     */
    List<Notification> findByTypeOrderByCreatedAtDesc(NotificationType type);
    
    /**
     * Busca notificações por status
     */
    List<Notification> findByStatusOrderByCreatedAtDesc(NotificationStatus status);
    
    /**
     * Busca notificações por entidade relacionada
     */
    List<Notification> findByRelatedEntityTypeAndRelatedEntityIdOrderByCreatedAtDesc(String relatedEntityType, Long relatedEntityId);
    
    /**
     * Busca notificações vencidas (criadas há mais de X dias)
     */
    @Query("SELECT n FROM Notification n WHERE n.createdAt < :cutoffDate AND n.status = 'PENDING'")
    List<Notification> findOverdueNotifications(@Param("cutoffDate") LocalDateTime cutoffDate);
    
    /**
     * Conta notificações não lidas por usuário
     */
    long countByRecipientUserIdAndIsReadFalse(Long recipientUserId);
    
    /**
     * Conta notificações por usuário
     */
    long countByRecipientUserId(Long recipientUserId);
    
    /**
     * Conta notificações por tipo
     */
    long countByType(NotificationType type);
    
    /**
     * Conta notificações por status
     */
    long countByStatus(NotificationStatus status);
    
    /**
     * Busca notificações por usuário com paginação
     */
    @Query("SELECT n FROM Notification n WHERE n.recipientUserId = :userId ORDER BY n.createdAt DESC")
    List<Notification> findRecentNotificationsByUser(@Param("userId") Long userId, org.springframework.data.domain.Pageable pageable);
}
