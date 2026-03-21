package com.yukthi.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "coding_sessions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CodingSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String platform;   // e.g. LeetCode, HackerRank, CodeChef

    @Column(name = "problems_solved", nullable = false)
    private Integer problemsSolved;

    @Column
    private String difficulty;  // Easy, Medium, Hard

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
}
