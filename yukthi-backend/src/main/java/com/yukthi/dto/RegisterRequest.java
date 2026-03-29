package com.yukthi.dto;

public class RegisterRequest {

    private String name;
    private String email;
    private String password;
    private String college;
    private String branch;
    private Integer graduationYear;

    // GETTERS
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getCollege() { return college; }
    public String getBranch() { return branch; }
    public Integer getGraduationYear() { return graduationYear; }

    // SETTERS
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setCollege(String college) { this.college = college; }
    public void setBranch(String branch) { this.branch = branch; }
    public void setGraduationYear(Integer graduationYear) { this.graduationYear = graduationYear; }
}