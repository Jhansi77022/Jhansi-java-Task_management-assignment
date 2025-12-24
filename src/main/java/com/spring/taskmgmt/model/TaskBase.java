package com.spring.taskmgmt.model;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@MappedSuperclass
public abstract class TaskBase {

    @NotBlank(message = "Title is required")
    @Column(nullable = false)
    protected String title;

    @Column(nullable = false)
    protected String description;

    @NotNull(message = "Priority is required")
    @Enumerated(EnumType.STRING)
    protected Priority priority;

    @NotNull(message = "Status is required")
    @Enumerated(EnumType.STRING)
    protected Status status;

    @FutureOrPresent(message = "Due date cannot be in the past")
    protected LocalDate dueDate;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}
