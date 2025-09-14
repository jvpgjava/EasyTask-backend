package com.easytask.taskservice.service;

import com.easytask.taskservice.dto.TaskCreateRequest;
import com.easytask.taskservice.dto.TaskResponse;
import com.easytask.taskservice.dto.TaskStatsResponse;
import com.easytask.taskservice.entity.Task;
import com.easytask.taskservice.entity.TaskPriority;
import com.easytask.taskservice.entity.TaskStatus;
import com.easytask.taskservice.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class TaskService {
    
    @Autowired
    private TaskRepository taskRepository;
    
    /**
     * Cria uma nova tarefa
     */
    public TaskResponse createTask(TaskCreateRequest request) {
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setDueDate(request.getDueDate());
        task.setPriority(request.getPriority());
        task.setStatus(request.getStatus());
        task.setAssignedUserId(request.getAssignedUserId());
        task.setAssignedUserName(request.getAssignedUserName());
        task.setCreatedByUserId(request.getCreatedByUserId());
        task.setCreatedByUserName(request.getCreatedByUserName());
        task.setCompany(request.getCompany());
        task.setTags(request.getTags());
        task.setEstimatedHours(request.getEstimatedHours());
        task.setActualHours(request.getActualHours());
        task.setProgressPercentage(request.getProgressPercentage());
        task.setCreatedAt(LocalDateTime.now());
        
        Task savedTask = taskRepository.save(task);
        return convertToResponse(savedTask);
    }
    
    /**
     * Busca tarefa por ID
     */
    @Transactional(readOnly = true)
    public Optional<TaskResponse> getTaskById(Long id) {
        return taskRepository.findById(id)
                .map(this::convertToResponse);
    }
    
    /**
     * Lista todas as tarefas
     */
    @Transactional(readOnly = true)
    public List<TaskResponse> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Lista tarefas por status
     */
    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Lista tarefas por prioridade
     */
    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksByPriority(TaskPriority priority) {
        return taskRepository.findByPriority(priority)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Lista tarefas por usuário responsável
     */
    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksByAssignedUser(Long userId) {
        return taskRepository.findByAssignedUserId(userId)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Lista tarefas por empresa
     */
    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksByCompany(String company) {
        return taskRepository.findByCompany(company)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Lista tarefas vencidas
     */
    @Transactional(readOnly = true)
    public List<TaskResponse> getOverdueTasks() {
        return taskRepository.findOverdueTasks(LocalDate.now())
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Lista tarefas vencendo hoje
     */
    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksDueToday() {
        return taskRepository.findTasksDueToday(LocalDate.now())
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Lista tarefas vencendo na próxima semana
     */
    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksDueNextWeek() {
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusDays(7);
        return taskRepository.findTasksDueNextWeek(startDate, endDate)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Busca tarefas por título
     */
    @Transactional(readOnly = true)
    public List<TaskResponse> searchTasksByTitle(String title) {
        return taskRepository.findByTitleContaining(title)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Busca tarefas por tags
     */
    @Transactional(readOnly = true)
    public List<TaskResponse> searchTasksByTags(String tag) {
        return taskRepository.findByTagsContaining(tag)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Atualiza tarefa
     */
    public TaskResponse updateTask(Long id, TaskCreateRequest request) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada: " + id));
        
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setDueDate(request.getDueDate());
        task.setPriority(request.getPriority());
        task.setStatus(request.getStatus());
        task.setAssignedUserId(request.getAssignedUserId());
        task.setAssignedUserName(request.getAssignedUserName());
        task.setCompany(request.getCompany());
        task.setTags(request.getTags());
        task.setEstimatedHours(request.getEstimatedHours());
        task.setActualHours(request.getActualHours());
        task.setProgressPercentage(request.getProgressPercentage());
        task.setUpdatedAt(LocalDateTime.now());
        
        // Se a tarefa foi marcada como concluída, define a data de conclusão
        if (request.getStatus() == TaskStatus.COMPLETED && task.getCompletedAt() == null) {
            task.setCompletedAt(LocalDateTime.now());
        }
        
        Task savedTask = taskRepository.save(task);
        return convertToResponse(savedTask);
    }
    
    /**
     * Atualiza status da tarefa
     */
    public TaskResponse updateTaskStatus(Long id, TaskStatus status) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada: " + id));
        
        task.setStatus(status);
        task.setUpdatedAt(LocalDateTime.now());
        
        if (status == TaskStatus.COMPLETED && task.getCompletedAt() == null) {
            task.setCompletedAt(LocalDateTime.now());
        }
        
        Task savedTask = taskRepository.save(task);
        return convertToResponse(savedTask);
    }
    
    /**
     * Atualiza progresso da tarefa
     */
    public TaskResponse updateTaskProgress(Long id, Integer progressPercentage) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada: " + id));
        
        if (progressPercentage < 0 || progressPercentage > 100) {
            throw new RuntimeException("Progresso deve estar entre 0 e 100");
        }
        
        task.setProgressPercentage(progressPercentage);
        task.setUpdatedAt(LocalDateTime.now());
        
        // Se chegou a 100%, marca como concluída
        if (progressPercentage == 100 && task.getStatus() != TaskStatus.COMPLETED) {
            task.setStatus(TaskStatus.COMPLETED);
            task.setCompletedAt(LocalDateTime.now());
        }
        
        Task savedTask = taskRepository.save(task);
        return convertToResponse(savedTask);
    }
    
    /**
     * Deleta tarefa
     */
    public void deleteTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada: " + id));
        
        taskRepository.delete(task);
    }
    
    /**
     * Obtém estatísticas das tarefas
     */
    @Transactional(readOnly = true)
    public TaskStatsResponse getTaskStats(String company) {
        long totalTasks = company != null ? 
            taskRepository.countByCompany(company) : taskRepository.count();
        
        long completedTasks = company != null ?
            taskRepository.countByStatusAndCompany(TaskStatus.COMPLETED, company) :
            taskRepository.countByStatus(TaskStatus.COMPLETED);
        
        long pendingTasks = company != null ?
            taskRepository.countByStatusAndCompany(TaskStatus.PENDING, company) :
            taskRepository.countByStatus(TaskStatus.PENDING);
        
        long inProgressTasks = company != null ?
            taskRepository.countByStatusAndCompany(TaskStatus.IN_PROGRESS, company) :
            taskRepository.countByStatus(TaskStatus.IN_PROGRESS);
        
        long overdueTasks = company != null ?
            taskRepository.countOverdueTasksByCompany(LocalDate.now(), company) :
            taskRepository.findOverdueTasks(LocalDate.now()).size();
        
        return new TaskStatsResponse(totalTasks, completedTasks, pendingTasks, inProgressTasks);
    }
    
    /**
     * Converte entidade para DTO de resposta
     */
    private TaskResponse convertToResponse(Task task) {
        TaskResponse response = new TaskResponse();
        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setStatus(task.getStatus());
        response.setPriority(task.getPriority());
        response.setDueDate(task.getDueDate());
        response.setAssignedUserId(task.getAssignedUserId());
        response.setAssignedUserName(task.getAssignedUserName());
        response.setCreatedByUserId(task.getCreatedByUserId());
        response.setCreatedByUserName(task.getCreatedByUserName());
        response.setCompany(task.getCompany());
        response.setTags(task.getTags());
        response.setEstimatedHours(task.getEstimatedHours());
        response.setActualHours(task.getActualHours());
        response.setProgressPercentage(task.getProgressPercentage());
        response.setCreatedAt(task.getCreatedAt());
        response.setUpdatedAt(task.getUpdatedAt());
        response.setCompletedAt(task.getCompletedAt());
        return response;
    }
}
