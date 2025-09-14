package com.easytask.kafkaservice.service;

import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.ListTopicsResult;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaAdmin;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;

@Service
public class KafkaService {

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    @Autowired
    private KafkaAdmin kafkaAdmin;

    public Map<String, Object> getHealthStatus() {
        Map<String, Object> status = new HashMap<>();
        try {
            // Verificar se o Kafka está acessível
            AdminClient adminClient = AdminClient.create(kafkaAdmin.getConfigurationProperties());
            adminClient.listTopics().names().get();
            adminClient.close();
            
            status.put("status", "UP");
            status.put("message", "Kafka está funcionando corretamente");
        } catch (Exception e) {
            status.put("status", "DOWN");
            status.put("message", "Erro ao conectar com Kafka: " + e.getMessage());
        }
        return status;
    }

    public Map<String, Object> listTopics() {
        Map<String, Object> result = new HashMap<>();
        try {
            AdminClient adminClient = AdminClient.create(kafkaAdmin.getConfigurationProperties());
            ListTopicsResult topicsResult = adminClient.listTopics();
            Set<String> topicNames = topicsResult.names().get();
            adminClient.close();
            
            result.put("success", true);
            result.put("topics", topicNames);
            result.put("count", topicNames.size());
        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }
        return result;
    }

    public Map<String, Object> createTopic(String topicName) {
        Map<String, Object> result = new HashMap<>();
        try {
            AdminClient adminClient = AdminClient.create(kafkaAdmin.getConfigurationProperties());
            NewTopic newTopic = new NewTopic(topicName, 3, (short) 1);
            adminClient.createTopics(java.util.Collections.singletonList(newTopic)).all().get();
            adminClient.close();
            
            result.put("success", true);
            result.put("message", "Tópico '" + topicName + "' criado com sucesso");
        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }
        return result;
    }

    public Map<String, Object> publishMessage(String topic, Map<String, Object> message) {
        Map<String, Object> result = new HashMap<>();
        try {
            kafkaTemplate.send(topic, message);
            result.put("success", true);
            result.put("message", "Mensagem publicada no tópico '" + topic + "' com sucesso");
        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }
        return result;
    }
}
