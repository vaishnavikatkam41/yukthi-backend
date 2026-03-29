package com.yukthi.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column
    private String college;

    @Column
    private String branch;

    @Column(name = "graduation_year")
    private Integer graduationYear;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    // 🔥 GETTERS

    public Long getId() { return id; }

    public String getName() { return name; }

    public String getEmail() { return email; }

    public String getPassword() { return password; }

    public String getCollege() { return college; }

    public String getBranch() { return branch; }

    public Integer getGraduationYear() { return graduationYear; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    // 🔥 SETTERS

    public void setId(Long id) { this.id = id; }

    public void setName(String name) { this.name = name; }

    public void setEmail(String email) { this.email = email; }

    public void setPassword(String password) { this.password = password; }

    public void setCollege(String college) { this.college = college; }

    public void setBranch(String branch) { this.branch = branch; }

    public void setGraduationYear(Integer graduationYear) { this.graduationYear = graduationYear; }

    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}