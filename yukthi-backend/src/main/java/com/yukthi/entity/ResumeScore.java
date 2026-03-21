package com.yukthi.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "resume_scores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResumeScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "resume_version")
    private String resumeVersion;   // e.g. v1, v2

    @Column(name = "ats_score", nullable = false)
    private Double atsScore;        // 0 to 100

    @Column
    private String keywords;        // matched keywords (comma-separated)

    @Column
    private String suggestions;     // improvement suggestions

    @Column(name = "submitted_at")
    private LocalDateTime submittedAt;

    @PrePersist
    public void prePersist() {
        this.submittedAt = LocalDateTime.now();
    }
}
