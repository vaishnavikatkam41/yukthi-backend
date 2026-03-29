package com.yukthi.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "coding_sessions")
public class CodingSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String platform;

    @Column(name = "problems_solved", nullable = false)
    private Integer problemsSolved;

    @Column
    private String difficulty;

    @Column(name = "session_date", nullable = false)
    private LocalDate sessionDate;

    @Column
    private String notes;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    // 🔥 GETTERS

    public Long getId() { return id; }

    public User getUser() { return user; }

    public String getPlatform() { return platform; }

    public Integer getProblemsSolved() { return problemsSolved; }

    public String getDifficulty() { return difficulty; }

    public LocalDate getSessionDate() { return sessionDate; }

    public String getNotes() { return notes; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    // 🔥 SETTERS

    public void setId(Long id) { this.id = id; }

    public void setUser(User user) { this.user = user; }

    public void setPlatform(String platform) { this.platform = platform; }

    public void setProblemsSolved(Integer problemsSolved) { this.problemsSolved = problemsSolved; }

    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }

    public void setSessionDate(LocalDate sessionDate) { this.sessionDate = sessionDate; }

    public void setNotes(String notes) { this.notes = notes; }

    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}