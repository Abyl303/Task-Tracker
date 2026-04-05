package com.example.taskTracker1.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="sprints")
public class Sprint {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskSprint status;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = createdAt;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    @Column
    private LocalDateTime dueDate;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    public Sprint(String name, TaskSprint status){
        setName(name);
        setStatus(status);
    }

    public Sprint(){}

    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public TaskSprint getStatus() {
        return status;
    }
    public LocalDateTime getCreatedAt(){
        return createdAt;
    }
    public LocalDateTime getUpdatedAt(){
        return updatedAt;
    }

    public void setName(String name) {
        if(name==null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Name can't be empty");
        }
        this.name = name;

    }

    public void setStatus(TaskSprint status) {
        if(status==null){
            throw new IllegalArgumentException("status can't be null");
        }
        this.status = status;

    }

    @Override
    public String toString() {
        return "Sprint{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", sprint=" + status +
                '}';
    }
}
