package com.easytask.taskservice.controller;

import com.easytask.taskservice.dto.TaskCreateRequest;
import com.easytask.taskservice.dto.TaskResponse;
import com.easytask.taskservice.dto.TaskStatsResponse;
import com.easytask.taskservice.entity.TaskPriority;
import com.easytask.taskservice.entity.TaskStatus;
import com.easytask.taskservice.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@Tag(name = "Task Management", description = "APIs para gerenciamento de tarefas")
@CrossOrigin(origins = "*")
public class TaskController {
    
    @Autowired
    private TaskService taskService;
    
    @PostMapping
    @Operation(summary = "Criar tarefa", description = "Cria uma nova tarefa no sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Tarefa criada com sucesso",
            content = @Content(schema = @Schema(implementation = TaskResponse.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos")
    })
    public ResponseEntity<TaskResponse> createTask(
            @Parameter(description = "Dados da tarefa", required = true)
            @Valid @RequestBody TaskCreateRequest request) {
        try {
            TaskResponse task = taskService.createTask(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(task);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Buscar tarefa por ID", description = "Retorna uma tarefa específica pelo ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Tarefa encontrada",
            content = @Content(schema = @Schema(implementation = TaskResponse.class))),
        @ApiResponse(responseCode = "404", description = "Tarefa não encontrada")
    })
    public ResponseEntity<TaskResponse> getTaskById(
            @Parameter(description = "ID da tarefa", required = true)
            @PathVariable Long id) {
        return taskService.getTaskById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping
    @Operation(summary = "Listar tarefas", description = "Retorna lista de todas as tarefas")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de tarefas retornada com sucesso",
            content = @Content(schema = @Schema(implementation = TaskResponse.class)))
    })
    public ResponseEntity<List<TaskResponse>> getAllTasks() {
        List<TaskResponse> tasks = taskService.getAllTasks();
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/status/{status}")
    @Operation(summary = "Listar tarefas por status", description = "Retorna lista de tarefas com um status específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de tarefas retornada com sucesso",
            content = @Content(schema = @Schema(implementation = TaskResponse.class)))
    })
    public ResponseEntity<List<TaskResponse>> getTasksByStatus(
            @Parameter(description = "Status das tarefas", required = true)
            @PathVariable TaskStatus status) {
        List<TaskResponse> tasks = taskService.getTasksByStatus(status);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/priority/{priority}")
    @Operation(summary = "Listar tarefas por prioridade", description = "Retorna lista de tarefas com uma prioridade específica")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de tarefas retornada com sucesso",
            content = @Content(schema = @Schema(implementation = TaskResponse.class)))
    })
    public ResponseEntity<List<TaskResponse>> getTasksByPriority(
            @Parameter(description = "Prioridade das tarefas", required = true)
            @PathVariable TaskPriority priority) {
        List<TaskResponse> tasks = taskService.getTasksByPriority(priority);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/assigned/{userId}")
    @Operation(summary = "Listar tarefas por usuário responsável", description = "Retorna lista de tarefas atribuídas a um usuário específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de tarefas retornada com sucesso",
            content = @Content(schema = @Schema(implementation = TaskResponse.class)))
    })
    public ResponseEntity<List<TaskResponse>> getTasksByAssignedUser(
            @Parameter(description = "ID do usuário responsável", required = true)
            @PathVariable Long userId) {
        List<TaskResponse> tasks = taskService.getTasksByAssignedUser(userId);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/company/{company}")
    @Operation(summary = "Listar tarefas por empresa", description = "Retorna lista de tarefas de uma empresa específica")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de tarefas retornada com sucesso",
            content = @Content(schema = @Schema(implementation = TaskResponse.class)))
    })
    public ResponseEntity<List<TaskResponse>> getTasksByCompany(
            @Parameter(description = "Nome da empresa", required = true)
            @PathVariable String company) {
        List<TaskResponse> tasks = taskService.getTasksByCompany(company);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/overdue")
    @Operation(summary = "Listar tarefas vencidas", description = "Retorna lista de tarefas que estão vencidas")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de tarefas vencidas retornada com sucesso",
            content = @Content(schema = @Schema(implementation = TaskResponse.class)))
    })
    public ResponseEntity<List<TaskResponse>> getOverdueTasks() {
        List<TaskResponse> tasks = taskService.getOverdueTasks();
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/due-today")
    @Operation(summary = "Listar tarefas vencendo hoje", description = "Retorna lista de tarefas que vencem hoje")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de tarefas retornada com sucesso",
            content = @Content(schema = @Schema(implementation = TaskResponse.class)))
    })
    public ResponseEntity<List<TaskResponse>> getTasksDueToday() {
        List<TaskResponse> tasks = taskService.getTasksDueToday();
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/due-next-week")
    @Operation(summary = "Listar tarefas vencendo na próxima semana", description = "Retorna lista de tarefas que vencem na próxima semana")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de tarefas retornada com sucesso",
            content = @Content(schema = @Schema(implementation = TaskResponse.class)))
    })
    public ResponseEntity<List<TaskResponse>> getTasksDueNextWeek() {
        List<TaskResponse> tasks = taskService.getTasksDueNextWeek();
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/search/title")
    @Operation(summary = "Buscar tarefas por título", description = "Busca tarefas cujo título contenha o termo informado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Busca realizada com sucesso",
            content = @Content(schema = @Schema(implementation = TaskResponse.class)))
    })
    public ResponseEntity<List<TaskResponse>> searchTasksByTitle(
            @Parameter(description = "Termo para busca no título", required = true)
            @RequestParam String title) {
        List<TaskResponse> tasks = taskService.searchTasksByTitle(title);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/search/tags")
    @Operation(summary = "Buscar tarefas por tags", description = "Busca tarefas que contenham a tag informada")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Busca realizada com sucesso",
            content = @Content(schema = @Schema(implementation = TaskResponse.class)))
    })
    public ResponseEntity<List<TaskResponse>> searchTasksByTags(
            @Parameter(description = "Tag para busca", required = true)
            @RequestParam String tag) {
        List<TaskResponse> tasks = taskService.searchTasksByTags(tag);
        return ResponseEntity.ok(tasks);
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar tarefa", description = "Atualiza dados de uma tarefa existente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Tarefa atualizada com sucesso",
            content = @Content(schema = @Schema(implementation = TaskResponse.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "404", description = "Tarefa não encontrada")
    })
    public ResponseEntity<TaskResponse> updateTask(
            @Parameter(description = "ID da tarefa", required = true)
            @PathVariable Long id,
            @Parameter(description = "Dados atualizados da tarefa", required = true)
            @Valid @RequestBody TaskCreateRequest request) {
        try {
            TaskResponse task = taskService.updateTask(id, request);
            return ResponseEntity.ok(task);
        } catch (RuntimeException e) {
            if (e.getMessage().contains("Tarefa não encontrada")) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}/status")
    @Operation(summary = "Atualizar status da tarefa", description = "Atualiza apenas o status de uma tarefa")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Status atualizado com sucesso",
            content = @Content(schema = @Schema(implementation = TaskResponse.class))),
        @ApiResponse(responseCode = "404", description = "Tarefa não encontrada")
    })
    public ResponseEntity<TaskResponse> updateTaskStatus(
            @Parameter(description = "ID da tarefa", required = true)
            @PathVariable Long id,
            @Parameter(description = "Novo status", required = true)
            @RequestParam TaskStatus status) {
        try {
            TaskResponse task = taskService.updateTaskStatus(id, status);
            return ResponseEntity.ok(task);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PutMapping("/{id}/progress")
    @Operation(summary = "Atualizar progresso da tarefa", description = "Atualiza o progresso de uma tarefa")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Progresso atualizado com sucesso",
            content = @Content(schema = @Schema(implementation = TaskResponse.class))),
        @ApiResponse(responseCode = "400", description = "Progresso inválido"),
        @ApiResponse(responseCode = "404", description = "Tarefa não encontrada")
    })
    public ResponseEntity<TaskResponse> updateTaskProgress(
            @Parameter(description = "ID da tarefa", required = true)
            @PathVariable Long id,
            @Parameter(description = "Percentual de progresso (0-100)", required = true)
            @RequestParam Integer progressPercentage) {
        try {
            TaskResponse task = taskService.updateTaskProgress(id, progressPercentage);
            return ResponseEntity.ok(task);
        } catch (RuntimeException e) {
            if (e.getMessage().contains("Tarefa não encontrada")) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.badRequest().build();
        }
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar tarefa", description = "Remove uma tarefa do sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Tarefa deletada com sucesso"),
        @ApiResponse(responseCode = "404", description = "Tarefa não encontrada")
    })
    public ResponseEntity<Void> deleteTask(
            @Parameter(description = "ID da tarefa", required = true)
            @PathVariable Long id) {
        try {
            taskService.deleteTask(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/stats")
    @Operation(summary = "Obter estatísticas das tarefas", description = "Retorna estatísticas gerais das tarefas")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Estatísticas retornadas com sucesso",
            content = @Content(schema = @Schema(implementation = TaskStatsResponse.class)))
    })
    public ResponseEntity<TaskStatsResponse> getTaskStats(
            @Parameter(description = "Empresa para filtrar estatísticas (opcional)")
            @RequestParam(required = false) String company) {
        TaskStatsResponse stats = taskService.getTaskStats(company);
        return ResponseEntity.ok(stats);
    }
}
