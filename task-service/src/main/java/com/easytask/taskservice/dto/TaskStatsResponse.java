package com.easytask.taskservice.dto;

public class TaskStatsResponse {
    
    private Long totalTasks;
    private Long completedTasks;
    private Long pendingTasks;
    private Long inProgressTasks;
    private Long overdueTasks;
    private Double completionRate;
    private Double averageProgress;
    
    // Construtores
    public TaskStatsResponse() {}
    
    public TaskStatsResponse(Long totalTasks, Long completedTasks, Long pendingTasks, Long inProgressTasks) {
        this.totalTasks = totalTasks;
        this.completedTasks = completedTasks;
        this.pendingTasks = pendingTasks;
        this.inProgressTasks = inProgressTasks;
        this.calculateMetrics();
    }
    
    // Métodos privados
    private void calculateMetrics() {
        if (totalTasks != null && totalTasks > 0) {
            this.completionRate = (double) completedTasks / totalTasks * 100;
        }
    }
    
    // Getters e Setters
    public Long getTotalTasks() {
        return totalTasks;
    }
    
    public void setTotalTasks(Long totalTasks) {
        this.totalTasks = totalTasks;
    }
    
    public Long getCompletedTasks() {
        return completedTasks;
    }
    
    public void setCompletedTasks(Long completedTasks) {
        this.completedTasks = completedTasks;
    }
    
    public Long getPendingTasks() {
        return pendingTasks;
    }
    
    public void setPendingTasks(Long pendingTasks) {
        this.pendingTasks = pendingTasks;
    }
    
    public Long getInProgressTasks() {
        return inProgressTasks;
    }
    
    public void setInProgressTasks(Long inProgressTasks) {
        this.inProgressTasks = inProgressTasks;
    }
    
    public Long getOverdueTasks() {
        return overdueTasks;
    }
    
    public void setOverdueTasks(Long overdueTasks) {
        this.overdueTasks = overdueTasks;
    }
    
    public Double getCompletionRate() {
        return completionRate;
    }
    
    public void setCompletionRate(Double completionRate) {
        this.completionRate = completionRate;
    }
    
    public Double getAverageProgress() {
        return averageProgress;
    }
    
    public void setAverageProgress(Double averageProgress) {
        this.averageProgress = averageProgress;
    }
}
