package com.example.taskTracker1.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
public class Tasks {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = true, fetch = FetchType.LAZY)
    @JoinColumn(name ="user_id", nullable = true)
    private User user;

    @ManyToOne(optional = true, fetch = FetchType.LAZY)
    @JoinColumn(name ="sprint_id", nullable = true)
    private Sprint sprint;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskPriority priority;

    @Column(nullable = false)
    private int points;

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

    public Tasks(String name, String description, TaskStatus status, TaskPriority priority, int points) {
        setName(name);
        setDescription(description);
        setStatus(status);
        setPriority(priority);
        setPoints(points);

    }

    public Tasks(){}


    public User getUser() {
        return user;
    }
    public Sprint getSprint() {
        return sprint;
    }
    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getDescription() {
        return description;
    }
    public TaskStatus getStatus() {
        return status;
    }
    public TaskPriority getPriority() {
        return priority;
    }
    public int getPoints() {
        return points;
    }
    public LocalDateTime getDueDate() {
        return dueDate;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }


    public void setUser(User user) {
        if (user == null) throw new IllegalArgumentException("User can't be null");
        this.user = user;
    }

    public void setSprint(Sprint sprint) {
        if (sprint == null) throw new IllegalArgumentException("Sprint can't be null");
        this.sprint = sprint;
    }

    public void setName(String name) {
        if(name==null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Name can't be empty");
        }
        this.name = name;
    }

    public void setDescription(String description) {
        if(description==null || description.trim().isEmpty()){
            throw new IllegalArgumentException("description can't be empty");
        }
        this.description = description;
    }

    public void setStatus(TaskStatus status) {
        if(status==null){
            throw new IllegalArgumentException("status can't be empty");
        }
        this.status = status;
    }

    public void setPriority(TaskPriority priority) {
        if(priority==null){
            throw new IllegalArgumentException("priority can't be empty");
        }
        this.priority = priority;
    }

    public void setPoints(int points) {
        if(points<0){
            throw new IllegalArgumentException("Points can't be negative");
        }
        this.points = points;
    }

    public void setDueDate(LocalDateTime dueDate) {
        if (dueDate != null && dueDate.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("dueDate can't be in the past");
        }
        this.dueDate = dueDate;
    }

    @Override
    public String toString() {
        return "Tasks{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", status=" + status +
                ", priority=" + priority +
                ", points=" + points +
                ", dueDate=" + dueDate +
                ", user=" + (user != null ? user.getId() : null) +
                ", sprint=" + (sprint != null ? sprint.getId() : null) +
                '}';
    }
}
