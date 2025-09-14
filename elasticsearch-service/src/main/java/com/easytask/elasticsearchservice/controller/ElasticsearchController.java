package com.easytask.elasticsearchservice.controller;

import com.easytask.elasticsearchservice.service.ElasticsearchService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/elasticsearch")
@Tag(name = "Elasticsearch Controller", description = "Endpoints para gerenciar Elasticsearch")
public class ElasticsearchController {

    @Autowired
    private ElasticsearchService elasticsearchService;

    @GetMapping("/health")
    @Operation(summary = "Health check do Elasticsearch")
    public ResponseEntity<Map<String, Object>> health() {
        return ResponseEntity.ok(elasticsearchService.getHealthStatus());
    }

    @GetMapping("/indices")
    @Operation(summary = "Listar índices do Elasticsearch")
    public ResponseEntity<Map<String, Object>> listIndices() {
        return ResponseEntity.ok(elasticsearchService.listIndices());
    }

    @PostMapping("/indices/{indexName}")
    @Operation(summary = "Criar novo índice")
    public ResponseEntity<Map<String, Object>> createIndex(@PathVariable String indexName) {
        return ResponseEntity.ok(elasticsearchService.createIndex(indexName));
    }

    @PostMapping("/search")
    @Operation(summary = "Buscar documentos")
    public ResponseEntity<Map<String, Object>> search(@RequestBody Map<String, Object> searchRequest) {
        return ResponseEntity.ok(elasticsearchService.search(searchRequest));
    }

    @PostMapping("/tasks")
    @Operation(summary = "Indexar tarefa")
    public ResponseEntity<Map<String, Object>> indexTask(@RequestBody Map<String, Object> task) {
        return ResponseEntity.ok(elasticsearchService.indexTask(task));
    }
}
