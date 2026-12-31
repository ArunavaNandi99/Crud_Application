//package com.example.oauthcrud.task;
//
//import jakarta.persistence.*;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.Size;
//import java.time.Instant;
//
//@Entity
//@Table(name = "tasks", indexes = @Index(name = "idx_tasks_owner", columnList = "owner_subject"))
//public class Task {
//    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @NotBlank @Size(max = 160)
//    private String title;
//
//    @Size(max = 2000)
//    private String description;
//
//    private boolean completed;
//
//    @Column(name = "owner_subject", nullable = false, length = 255)
//    private String ownerSubject;
//
//    private Instant createdAt = Instant.now();
//
//    protected Task() {}
//
//    public Task(String title, String description, String ownerSubject) {
//        this.title = title;
//        this.description = description;
//        this.ownerSubject = ownerSubject;
//    }
//
//    public Long getId() { return id; }
//    public String getTitle() { return title; }
//    public void setTitle(String title) { this.title = title; }
//    public String getDescription() { return description; }
//    public void setDescription(String description) { this.description = description; }
//    public boolean isCompleted() { return completed; }
//    public void setCompleted(boolean completed) { this.completed = completed; }
//    public String getOwnerSubject() { return ownerSubject; }
//    public Instant getCreatedAt() { return createdAt; }
//}
