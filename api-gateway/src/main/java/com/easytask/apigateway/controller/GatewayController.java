package com.easytask.apigateway.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/gateway")
@CrossOrigin(origins = "*")
@Tag(name = "API Gateway", description = "Endpoints de controle e status do Gateway")
public class GatewayController {
    
    @Autowired
    private DiscoveryClient discoveryClient;
    
    /**
     * Status do Gateway
     */
    @GetMapping("/status")
    @Operation(summary = "Status do Gateway", description = "Retorna o status atual do API Gateway")
    public ResponseEntity<Map<String, Object>> getGatewayStatus() {
        Map<String, Object> status = new HashMap<>();
        status.put("status", "UP");
        status.put("timestamp", System.currentTimeMillis());
        status.put("gateway", "EasyTask API Gateway");
        status.put("version", "1.0.0");
        
        return ResponseEntity.ok(status);
    }
    
    /**
     * Lista serviços registrados
     */
    @GetMapping("/services")
    @Operation(summary = "Serviços Registrados", description = "Lista todos os serviços registrados no Eureka")
    public ResponseEntity<Map<String, Object>> getRegisteredServices() {
        List<String> services = discoveryClient.getServices();
        
        Map<String, Object> response = new HashMap<>();
        response.put("totalServices", services.size());
        response.put("services", services);
        
        // Detalhes de cada serviço
        Map<String, Object> serviceDetails = new HashMap<>();
        for (String service : services) {
            List<Map<String, Object>> instances = discoveryClient.getInstances(service)
                    .stream()
                                            .map(instance -> {
                            Map<String, Object> instanceInfo = new HashMap<>();
                            instanceInfo.put("instanceId", instance.getInstanceId());
                            instanceInfo.put("host", instance.getHost());
                            instanceInfo.put("port", instance.getPort());
                            instanceInfo.put("uri", instance.getUri());
                            instanceInfo.put("status", "UP"); // Status padrão
                            return instanceInfo;
                        })
                    .collect(Collectors.toList());
            
            serviceDetails.put(service, instances);
        }
        
        response.put("serviceDetails", serviceDetails);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Health check do Gateway
     */
    @GetMapping("/health")
    @Operation(summary = "Health Check", description = "Verifica a saúde do API Gateway")
    public ResponseEntity<Map<String, Object>> healthCheck() {
        Map<String, Object> health = new HashMap<>();
        health.put("status", "HEALTHY");
        health.put("gateway", "UP");
        health.put("timestamp", System.currentTimeMillis());
        
        return ResponseEntity.ok(health);
    }
    
    /**
     * Informações de roteamento
     */
    @GetMapping("/routes")
    @Operation(summary = "Rotas Disponíveis", description = "Lista as rotas configuradas no Gateway")
    public ResponseEntity<Map<String, Object>> getRoutes() {
        Map<String, Object> routes = new HashMap<>();
        
        // Rotas para User Service
        routes.put("user-service", Map.of(
            "baseUrl", "http://localhost:8083",
            "endpoints", List.of(
                "GET /api/users",
                "GET /api/users/{id}",
                "POST /api/users",
                "PUT /api/users/{id}",
                "DELETE /api/users/{id}"
            )
        ));
        
        // Rotas para Task Service
        routes.put("task-service", Map.of(
            "baseUrl", "http://localhost:8082",
            "endpoints", List.of(
                "GET /api/tasks",
                "GET /api/tasks/{id}",
                "POST /api/tasks",
                "PUT /api/tasks/{id}",
                "DELETE /api/tasks/{id}",
                "GET /api/tasks/stats"
            )
        ));
        
        // Rotas para Notification Service
        routes.put("notification-service", Map.of(
            "baseUrl", "http://localhost:8084",
            "endpoints", List.of(
                "GET /api/notifications",
                "GET /api/notifications/{id}",
                "POST /api/notifications",
                "PUT /api/notifications/{id}",
                "DELETE /api/notifications/{id}",
                "GET /api/notifications/stats"
            )
        ));
        
        return ResponseEntity.ok(routes);
    }
}
