package com.easytask.taskservice.repository;

import com.easytask.taskservice.entity.Task;
import com.easytask.taskservice.entity.TaskPriority;
import com.easytask.taskservice.entity.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
    /**
     * Busca tarefas por status
     */
    List<Task> findByStatus(TaskStatus status);
    
    /**
     * Busca tarefas por prioridade
     */
    List<Task> findByPriority(TaskPriority priority);
    
    /**
     * Busca tarefas por usuário responsável
     */
    List<Task> findByAssignedUserId(Long assignedUserId);
    
    /**
     * Busca tarefas por usuário criador
     */
    List<Task> findByCreatedByUserId(Long createdByUserId);
    
    /**
     * Busca tarefas por empresa
     */
    List<Task> findByCompany(String company);
    
    /**
     * Busca tarefas por status e empresa
     */
    List<Task> findByStatusAndCompany(TaskStatus status, String company);
    
    /**
     * Busca tarefas por prioridade e empresa
     */
    List<Task> findByPriorityAndCompany(TaskPriority priority, String company);
    
    /**
     * Busca tarefas vencidas
     */
    @Query("SELECT t FROM Task t WHERE t.dueDate < :today AND t.status != 'COMPLETED' AND t.status != 'CANCELLED'")
    List<Task> findOverdueTasks(@Param("today") LocalDate today);
    
    /**
     * Busca tarefas vencendo hoje
     */
    @Query("SELECT t FROM Task t WHERE t.dueDate = :today AND t.status != 'COMPLETED' AND t.status != 'CANCELLED'")
    List<Task> findTasksDueToday(@Param("today") LocalDate today);
    
    /**
     * Busca tarefas vencendo na próxima semana
     */
    @Query("SELECT t FROM Task t WHERE t.dueDate BETWEEN :startDate AND :endDate AND t.status != 'COMPLETED' AND t.status != 'CANCELLED'")
    List<Task> findTasksDueNextWeek(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    
    /**
     * Busca tarefas por título (contendo)
     */
    @Query("SELECT t FROM Task t WHERE t.title LIKE %:title%")
    List<Task> findByTitleContaining(@Param("title") String title);
    
    /**
     * Busca tarefas por tags (contendo)
     */
    @Query("SELECT t FROM Task t WHERE t.tags LIKE %:tag%")
    List<Task> findByTagsContaining(@Param("tag") String tag);
    
    /**
     * Conta tarefas por status
     */
    long countByStatus(TaskStatus status);
    
    /**
     * Conta tarefas por empresa
     */
    long countByCompany(String company);
    
    /**
     * Conta tarefas por status e empresa
     */
    long countByStatusAndCompany(TaskStatus status, String company);
    
    /**
     * Conta tarefas por prioridade e empresa
     */
    long countByPriorityAndCompany(TaskPriority priority, String company);
    
    /**
     * Conta tarefas vencidas por empresa
     */
    @Query("SELECT COUNT(t) FROM Task t WHERE t.dueDate < :today AND t.status != 'COMPLETED' AND t.status != 'CANCELLED' AND t.company = :company")
    long countOverdueTasksByCompany(@Param("today") LocalDate today, @Param("company") String company);
    
    /**
     * Busca tarefas por múltiplos status
     */
    @Query("SELECT t FROM Task t WHERE t.status IN :statuses")
    List<Task> findByStatusIn(@Param("statuses") List<TaskStatus> statuses);
    
    /**
     * Busca tarefas por múltiplos status e empresa
     */
    @Query("SELECT t FROM Task t WHERE t.status IN :statuses AND t.company = :company")
    List<Task> findByStatusInAndCompany(@Param("statuses") List<TaskStatus> statuses, @Param("company") String company);
}
