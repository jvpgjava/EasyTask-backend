package com.easytask.notificationservice.controller;

import com.easytask.notificationservice.dto.NotificationCreateRequest;
import com.easytask.notificationservice.dto.NotificationResponse;
import com.easytask.notificationservice.entity.NotificationStatus;
import com.easytask.notificationservice.entity.NotificationType;
import com.easytask.notificationservice.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "*")
@Tag(name = "Notification", description = "API para gerenciamento de notificações")
public class NotificationController {
    
    @Autowired
    private NotificationService notificationService;
    
    /**
     * Cria uma nova notificação
     */
    @PostMapping
    @Operation(summary = "Criar notificação", description = "Cria uma nova notificação no sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Notificação criada com sucesso",
                    content = @Content(schema = @Schema(implementation = NotificationResponse.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<NotificationResponse> createNotification(@RequestBody NotificationCreateRequest request) {
        NotificationResponse response = notificationService.createNotification(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    /**
     * Busca notificação por ID
     */
    @GetMapping("/{id}")
    @Operation(summary = "Buscar notificação por ID", description = "Retorna uma notificação específica pelo seu ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Notificação encontrada",
                    content = @Content(schema = @Schema(implementation = NotificationResponse.class))),
        @ApiResponse(responseCode = "404", description = "Notificação não encontrada")
    })
    public ResponseEntity<NotificationResponse> getNotificationById(
            @Parameter(description = "ID da notificação") @PathVariable Long id) {
        return notificationService.getNotificationById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * Lista todas as notificações
     */
    @GetMapping
    @Operation(summary = "Listar todas as notificações", description = "Retorna todas as notificações do sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de notificações retornada com sucesso",
                    content = @Content(schema = @Schema(implementation = NotificationResponse.class)))
    })
    public ResponseEntity<List<NotificationResponse>> getAllNotifications() {
        List<NotificationResponse> notifications = notificationService.getAllNotifications();
        return ResponseEntity.ok(notifications);
    }
    
    /**
     * Lista notificações por usuário destinatário
     */
    @GetMapping("/recipient/{recipientUserId}")
    @Operation(summary = "Listar notificações por usuário", description = "Retorna todas as notificações de um usuário específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de notificações retornada com sucesso",
                    content = @Content(schema = @Schema(implementation = NotificationResponse.class)))
    })
    public ResponseEntity<List<NotificationResponse>> getNotificationsByRecipient(
            @Parameter(description = "ID do usuário destinatário") @PathVariable Long recipientUserId) {
        List<NotificationResponse> notifications = notificationService.getNotificationsByRecipient(recipientUserId);
        return ResponseEntity.ok(notifications);
    }
    
    /**
     * Lista notificações não lidas por usuário
     */
    @GetMapping("/recipient/{recipientUserId}/unread")
    @Operation(summary = "Listar notificações não lidas", description = "Retorna todas as notificações não lidas de um usuário")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de notificações não lidas retornada com sucesso",
                    content = @Content(schema = @Schema(implementation = NotificationResponse.class)))
    })
    public ResponseEntity<List<NotificationResponse>> getUnreadNotificationsByUser(
            @Parameter(description = "ID do usuário destinatário") @PathVariable Long recipientUserId) {
        List<NotificationResponse> notifications = notificationService.getUnreadNotificationsByUser(recipientUserId);
        return ResponseEntity.ok(notifications);
    }
    
    /**
     * Lista notificações por tipo
     */
    @GetMapping("/type/{type}")
    @Operation(summary = "Listar notificações por tipo", description = "Retorna todas as notificações de um tipo específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de notificações retornada com sucesso",
                    content = @Content(schema = @Schema(implementation = NotificationResponse.class)))
    })
    public ResponseEntity<List<NotificationResponse>> getNotificationsByType(
            @Parameter(description = "Tipo da notificação") @PathVariable NotificationType type) {
        List<NotificationResponse> notifications = notificationService.getNotificationsByType(type);
        return ResponseEntity.ok(notifications);
    }
    
    /**
     * Lista notificações por status
     */
    @GetMapping("/status/{status}")
    @Operation(summary = "Listar notificações por status", description = "Retorna todas as notificações de um status específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de notificações retornada com sucesso",
                    content = @Content(schema = @Schema(implementation = NotificationResponse.class)))
    })
    public ResponseEntity<List<NotificationResponse>> getNotificationsByStatus(
            @Parameter(description = "Status da notificação") @PathVariable NotificationStatus status) {
        List<NotificationResponse> notifications = notificationService.getNotificationsByStatus(status);
        return ResponseEntity.ok(notifications);
    }
    
    /**
     * Lista notificações por entidade relacionada
     */
    @GetMapping("/related/{entityType}/{entityId}")
    @Operation(summary = "Listar notificações por entidade", description = "Retorna todas as notificações relacionadas a uma entidade específica")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de notificações retornada com sucesso",
                    content = @Content(schema = @Schema(implementation = NotificationResponse.class)))
    })
    public ResponseEntity<List<NotificationResponse>> getNotificationsByRelatedEntity(
            @Parameter(description = "Tipo da entidade") @PathVariable String entityType,
            @Parameter(description = "ID da entidade") @PathVariable Long entityId) {
        List<NotificationResponse> notifications = notificationService.getNotificationsByRelatedEntity(entityType, entityId);
        return ResponseEntity.ok(notifications);
    }
    
    /**
     * Marca notificação como lida
     */
    @PutMapping("/{id}/read")
    @Operation(summary = "Marcar como lida", description = "Marca uma notificação como lida")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Notificação marcada como lida com sucesso",
                    content = @Content(schema = @Schema(implementation = NotificationResponse.class))),
        @ApiResponse(responseCode = "404", description = "Notificação não encontrada")
    })
    public ResponseEntity<NotificationResponse> markAsRead(
            @Parameter(description = "ID da notificação") @PathVariable Long id) {
        try {
            NotificationResponse response = notificationService.markAsRead(id);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Marca notificação como enviada por email
     */
    @PutMapping("/{id}/email-sent")
    @Operation(summary = "Marcar email como enviado", description = "Marca uma notificação como enviada por email")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Notificação marcada como enviada com sucesso",
                    content = @Content(schema = @Schema(implementation = NotificationResponse.class))),
        @ApiResponse(responseCode = "404", description = "Notificação não encontrada")
    })
    public ResponseEntity<NotificationResponse> markAsEmailSent(
            @Parameter(description = "ID da notificação") @PathVariable Long id) {
        try {
            NotificationResponse response = notificationService.markAsEmailSent(id);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Atualiza status da notificação
     */
    @PutMapping("/{id}/status")
    @Operation(summary = "Atualizar status", description = "Atualiza o status de uma notificação")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Status atualizado com sucesso",
                    content = @Content(schema = @Schema(implementation = NotificationResponse.class))),
        @ApiResponse(responseCode = "404", description = "Notificação não encontrada")
    })
    public ResponseEntity<NotificationResponse> updateNotificationStatus(
            @Parameter(description = "ID da notificação") @PathVariable Long id,
            @Parameter(description = "Novo status") @RequestParam NotificationStatus status) {
        try {
            NotificationResponse response = notificationService.updateNotificationStatus(id, status);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Deleta notificação
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar notificação", description = "Remove uma notificação do sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Notificação deletada com sucesso"),
        @ApiResponse(responseCode = "404", description = "Notificação não encontrada")
    })
    public ResponseEntity<Void> deleteNotification(
            @Parameter(description = "ID da notificação") @PathVariable Long id) {
        try {
            notificationService.deleteNotification(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Obtém estatísticas das notificações
     */
    @GetMapping("/stats")
    @Operation(summary = "Obter estatísticas", description = "Retorna estatísticas das notificações")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Estatísticas retornadas com sucesso",
                    content = @Content(schema = @Schema(implementation = NotificationService.NotificationStatsResponse.class)))
    })
    public ResponseEntity<NotificationService.NotificationStatsResponse> getNotificationStats(
            @Parameter(description = "ID do usuário (opcional)") @RequestParam(required = false) Long userId) {
        NotificationService.NotificationStatsResponse stats = notificationService.getNotificationStats(userId);
        return ResponseEntity.ok(stats);
    }
}
