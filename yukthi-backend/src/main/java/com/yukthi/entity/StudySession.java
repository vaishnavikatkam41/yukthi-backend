package com.yukthi.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "study_sessions")
public class StudySession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String subject;

    @Column(name = "hours_studied", nullable = false)
    private Double hoursStudied;

    @Column(name = "study_date", nullable = false)
    private LocalDate studyDate;

    @Column
    private String topic;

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

    public String getSubject() { return subject; }

    public Double getHoursStudied() { return hoursStudied; }

    public LocalDate getStudyDate() { return studyDate; }

    public String getTopic() { return topic; }

    public String getNotes() { return notes; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    // 🔥 SETTERS

    public void setId(Long id) { this.id = id; }

    public void setUser(User user) { this.user = user; }

    public void setSubject(String subject) { this.subject = subject; }

    public void setHoursStudied(Double hoursStudied) { this.hoursStudied = hoursStudied; }

    public void setStudyDate(LocalDate studyDate) { this.studyDate = studyDate; }

    public void setTopic(String topic) { this.topic = topic; }

    public void setNotes(String notes) { this.notes = notes; }

    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}