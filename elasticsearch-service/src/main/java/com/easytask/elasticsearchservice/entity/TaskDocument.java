package com.easytask.elasticsearchservice.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Document(indexName = "tasks")
public class TaskDocument {

    @Id
    private String id;

    @Field(type = FieldType.Text)
    private String title;

    @Field(type = FieldType.Text)
    private String description;

    @Field(type = FieldType.Keyword)
    private String status;

    @Field(type = FieldType.Keyword)
    private String priority;

    @Field(type = FieldType.Date)
    private LocalDate dueDate;

    @Field(type = FieldType.Long)
    private Long assignedUserId;

    @Field(type = FieldType.Text)
    private String assignedUserName;

    @Field(type = FieldType.Long)
    private Long createdByUserId;

    @Field(type = FieldType.Text)
    private String createdByUserName;

    @Field(type = FieldType.Keyword)
    private String company;

    @Field(type = FieldType.Text)
    private String tags;

    @Field(type = FieldType.Double)
    private Double estimatedHours;

    @Field(type = FieldType.Double)
    private Double actualHours;

    @Field(type = FieldType.Integer)
    private Integer progressPercentage;

    @Field(type = FieldType.Date)
    private LocalDateTime createdAt;

    @Field(type = FieldType.Date)
    private LocalDateTime updatedAt;

    @Field(type = FieldType.Date)
    private LocalDateTime completedAt;

    // Constructors
    public TaskDocument() {}

    public TaskDocument(String id, String title, String description, String status, String priority, 
                       LocalDate dueDate, Long assignedUserId, String assignedUserName, 
                       Long createdByUserId, String createdByUserName, String company, 
                       String tags, Double estimatedHours, Double actualHours, 
                       Integer progressPercentage, LocalDateTime createdAt, 
                       LocalDateTime updatedAt, LocalDateTime completedAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.dueDate = dueDate;
        this.assignedUserId = assignedUserId;
        this.assignedUserName = assignedUserName;
        this.createdByUserId = createdByUserId;
        this.createdByUserName = createdByUserName;
        this.company = company;
        this.tags = tags;
        this.estimatedHours = estimatedHours;
        this.actualHours = actualHours;
        this.progressPercentage = progressPercentage;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.completedAt = completedAt;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public Long getAssignedUserId() { return assignedUserId; }
    public void setAssignedUserId(Long assignedUserId) { this.assignedUserId = assignedUserId; }

    public String getAssignedUserName() { return assignedUserName; }
    public void setAssignedUserName(String assignedUserName) { this.assignedUserName = assignedUserName; }

    public Long getCreatedByUserId() { return createdByUserId; }
    public void setCreatedByUserId(Long createdByUserId) { this.createdByUserId = createdByUserId; }

    public String getCreatedByUserName() { return createdByUserName; }
    public void setCreatedByUserName(String createdByUserName) { this.createdByUserName = createdByUserName; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }

    public Double getEstimatedHours() { return estimatedHours; }
    public void setEstimatedHours(Double estimatedHours) { this.estimatedHours = estimatedHours; }

    public Double getActualHours() { return actualHours; }
    public void setActualHours(Double actualHours) { this.actualHours = actualHours; }

    public Integer getProgressPercentage() { return progressPercentage; }
    public void setProgressPercentage(Integer progressPercentage) { this.progressPercentage = progressPercentage; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }
}
