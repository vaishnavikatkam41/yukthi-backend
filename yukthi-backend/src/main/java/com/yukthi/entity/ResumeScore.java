package com.yukthi.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "resume_scores")
public class ResumeScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "resume_version")
    private String resumeVersion;

    @Column(name = "ats_score", nullable = false)
    private Double atsScore;

    @Column(length = 1000)
    private String keywords;

    // 🔥 ADD THIS
    @Column(length = 1000)
    private String skills;

    // 🔥 ADD THIS
    @Column(length = 2000)
    private String projects;

    @Column(length = 2000)
    private String suggestions;

    @Column(name = "submitted_at")
    private LocalDateTime submittedAt;

    @PrePersist
    public void prePersist() {
        this.submittedAt = LocalDateTime.now();
    }

    // ✅ GETTERS

    public Long getId() { return id; }

    public User getUser() { return user; }

    public String getResumeVersion() { return resumeVersion; }

    public Double getAtsScore() { return atsScore; }

    public String getKeywords() { return keywords; }

    public String getSkills() { return skills; }

    public String getProjects() { return projects; }

    public String getSuggestions() { return suggestions; }

    public LocalDateTime getSubmittedAt() { return submittedAt; }

    // ✅ SETTERS

    public void setId(Long id) { this.id = id; }

    public void setUser(User user) { this.user = user; }

    public void setResumeVersion(String resumeVersion) { this.resumeVersion = resumeVersion; }

    public void setAtsScore(Double atsScore) { this.atsScore = atsScore; }

    public void setKeywords(String keywords) { this.keywords = keywords; }

    public void setSkills(String skills) { this.skills = skills; }

    public void setProjects(String projects) { this.projects = projects; }

    public void setSuggestions(String suggestions) { this.suggestions = suggestions; }

    public void setSubmittedAt(LocalDateTime submittedAt) { this.submittedAt = submittedAt; }
}