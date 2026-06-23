package br.com.oluizfernando.tasktracker;

import java.time.LocalDateTime;

public class Task {
    private int id;
    private String description;
    private TaskStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // constructor
    public Task(int id, String description, TaskStatus status) {
        this.id = id;
        this.description = description;
        this.status = status;

        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // getters
    public int getId() { return this.id; }
    public String getDescription() { return this.description; }
    public TaskStatus getStatus() { return this.status; }
    public LocalDateTime getCreatedAt() { return this.createdAt; }
    public LocalDateTime getUpdatedAt() { return this.updatedAt; }

    // setters
    public void setDescription(String newDescription) {
        this.description = newDescription;
        this.updatedAt = LocalDateTime.now();
    }
    public void setStatus(TaskStatus newStatus) {
        this.status = newStatus;
        this.updatedAt = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return String.format("[%d] %s\n    Status: %s\n    Created at: %s\n    Updated at: %s",
                id, description, status, createdAt, updatedAt);
    }
}
