package com.easytask.kafkaservice.controller;

import com.easytask.kafkaservice.service.KafkaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/kafka")
@Tag(name = "Kafka Controller", description = "Endpoints para gerenciar Kafka")
public class KafkaController {

    @Autowired
    private KafkaService kafkaService;

    @GetMapping("/health")
    @Operation(summary = "Health check do Kafka")
    public ResponseEntity<Map<String, Object>> health() {
        return ResponseEntity.ok(kafkaService.getHealthStatus());
    }

    @GetMapping("/topics")
    @Operation(summary = "Listar tópicos do Kafka")
    public ResponseEntity<Map<String, Object>> listTopics() {
        return ResponseEntity.ok(kafkaService.listTopics());
    }

    @PostMapping("/topics/{topicName}")
    @Operation(summary = "Criar novo tópico")
    public ResponseEntity<Map<String, Object>> createTopic(@PathVariable String topicName) {
        return ResponseEntity.ok(kafkaService.createTopic(topicName));
    }

    @PostMapping("/publish/{topic}")
    @Operation(summary = "Publicar mensagem em tópico")
    public ResponseEntity<Map<String, Object>> publishMessage(
            @PathVariable String topic,
            @RequestBody Map<String, Object> message) {
        return ResponseEntity.ok(kafkaService.publishMessage(topic, message));
    }
}
