package com.spring.taskmgmt.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tasks")
public class Task extends TaskBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public Task() {
    }

    // Getters & setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void updateFromRequest(com.spring.taskmgmt.dto.BaseTaskRequest dto) {
        this.title = dto.getTitle();
        this.description = dto.getDescription();
        this.priority = dto.getPriority();
        this.status = dto.getStatus();
        this.dueDate = dto.getDueDate();
    }
}