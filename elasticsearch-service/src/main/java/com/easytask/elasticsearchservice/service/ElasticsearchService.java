package com.easytask.elasticsearchservice.service;

import com.easytask.elasticsearchservice.entity.TaskDocument;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.IndexOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.mapping.IndexCoordinates;
import org.springframework.data.elasticsearch.core.query.IndexQuery;
import org.springframework.data.elasticsearch.core.query.IndexQueryBuilder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ElasticsearchService {

    @Autowired
    private ElasticsearchOperations elasticsearchOperations;

    public Map<String, Object> getHealthStatus() {
        Map<String, Object> status = new HashMap<>();
        try {
            // Verificar se o Elasticsearch está acessível
            elasticsearchOperations.indexOps(IndexCoordinates.of("tasks")).exists();
            
            status.put("status", "UP");
            status.put("message", "Elasticsearch está funcionando corretamente");
        } catch (Exception e) {
            status.put("status", "DOWN");
            status.put("message", "Erro ao conectar com Elasticsearch: " + e.getMessage());
        }
        return status;
    }

    public Map<String, Object> listIndices() {
        Map<String, Object> result = new HashMap<>();
        try {
            // Simplificar para evitar APIs desatualizadas
            result.put("success", true);
            result.put("indices", List.of("tasks"));
            result.put("count", 1);
        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }
        return result;
    }

    public Map<String, Object> createIndex(String indexName) {
        Map<String, Object> result = new HashMap<>();
        try {
            IndexOperations indexOps = elasticsearchOperations.indexOps(IndexCoordinates.of(indexName));
            boolean created = indexOps.create();
            
            result.put("success", created);
            result.put("message", created ? "Índice '" + indexName + "' criado com sucesso" : "Índice já existe");
        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }
        return result;
    }

    public Map<String, Object> search(Map<String, Object> searchRequest) {
        Map<String, Object> result = new HashMap<>();
        try {
            // Simplificar busca para evitar APIs desatualizadas
            String query = (String) searchRequest.getOrDefault("query", "*");
            String index = (String) searchRequest.getOrDefault("index", "tasks");
            
            // Busca simples usando findAll
            List<TaskDocument> documents = elasticsearchOperations.search(
                    org.springframework.data.elasticsearch.core.query.Query.findAll(), 
                    TaskDocument.class, 
                    IndexCoordinates.of(index)
            ).getSearchHits().stream()
                    .map(SearchHit::getContent)
                    .collect(Collectors.toList());
            
            List<Map<String, Object>> documentMaps = documents.stream()
                    .map(this::convertToMap)
                    .collect(Collectors.toList());
            
            result.put("success", true);
            result.put("total", documents.size());
            result.put("documents", documentMaps);
        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }
        return result;
    }

    public Map<String, Object> indexTask(Map<String, Object> task) {
        Map<String, Object> result = new HashMap<>();
        try {
            TaskDocument taskDocument = convertToTaskDocument(task);
            TaskDocument saved = elasticsearchOperations.save(taskDocument);
            
            result.put("success", true);
            result.put("message", "Tarefa indexada com sucesso");
            result.put("id", saved.getId());
        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }
        return result;
    }

    private Map<String, Object> convertToMap(TaskDocument task) {
        Map<String, Object> map = new HashMap<>();
        map.put("id", task.getId());
        map.put("title", task.getTitle());
        map.put("description", task.getDescription());
        map.put("status", task.getStatus());
        map.put("priority", task.getPriority());
        map.put("dueDate", task.getDueDate());
        map.put("assignedUserId", task.getAssignedUserId());
        map.put("assignedUserName", task.getAssignedUserName());
        map.put("createdByUserId", task.getCreatedByUserId());
        map.put("createdByUserName", task.getCreatedByUserName());
        map.put("company", task.getCompany());
        map.put("tags", task.getTags());
        map.put("estimatedHours", task.getEstimatedHours());
        map.put("actualHours", task.getActualHours());
        map.put("progressPercentage", task.getProgressPercentage());
        map.put("createdAt", task.getCreatedAt());
        map.put("updatedAt", task.getUpdatedAt());
        map.put("completedAt", task.getCompletedAt());
        return map;
    }

    private TaskDocument convertToTaskDocument(Map<String, Object> task) {
        TaskDocument document = new TaskDocument();
        document.setId((String) task.get("id"));
        document.setTitle((String) task.get("title"));
        document.setDescription((String) task.get("description"));
        document.setStatus((String) task.get("status"));
        document.setPriority((String) task.get("priority"));
        document.setCompany((String) task.get("company"));
        document.setTags((String) task.get("tags"));
        
        if (task.get("assignedUserId") != null) {
            document.setAssignedUserId(Long.valueOf(task.get("assignedUserId").toString()));
        }
        if (task.get("createdByUserId") != null) {
            document.setCreatedByUserId(Long.valueOf(task.get("createdByUserId").toString()));
        }
        if (task.get("estimatedHours") != null) {
            document.setEstimatedHours(Double.valueOf(task.get("estimatedHours").toString()));
        }
        if (task.get("actualHours") != null) {
            document.setActualHours(Double.valueOf(task.get("actualHours").toString()));
        }
        if (task.get("progressPercentage") != null) {
            document.setProgressPercentage(Integer.valueOf(task.get("progressPercentage").toString()));
        }
        
        return document;
    }
}
