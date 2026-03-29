package com.yukthi.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "mock_tests")
public class MockTest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String topic;

    @Column(name = "total_questions", nullable = false)
    private Integer totalQuestions;

    @Column(name = "correct_answers", nullable = false)
    private Integer correctAnswers;

    @Column(nullable = false)
    private Double score;

    @Column(name = "test_date", nullable = false)
    private LocalDate testDate;

    @Column
    private String remarks;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    // 🔥 GETTERS

    public Long getId() { return id; }

    public User getUser() { return user; }

    public String getTopic() { return topic; }

    public Integer getTotalQuestions() { return totalQuestions; }

    public Integer getCorrectAnswers() { return correctAnswers; }

    public Double getScore() { return score; }

    public LocalDate getTestDate() { return testDate; }

    public String getRemarks() { return remarks; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    // 🔥 SETTERS

    public void setId(Long id) { this.id = id; }

    public void setUser(User user) { this.user = user; }

    public void setTopic(String topic) { this.topic = topic; }

    public void setTotalQuestions(Integer totalQuestions) { this.totalQuestions = totalQuestions; }

    public void setCorrectAnswers(Integer correctAnswers) { this.correctAnswers = correctAnswers; }

    public void setScore(Double score) { this.score = score; }

    public void setTestDate(LocalDate testDate) { this.testDate = testDate; }

    public void setRemarks(String remarks) { this.remarks = remarks; }

    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}