package com.yukthi.dto;

import java.time.LocalDate;

public class CodingSessionRequest {

    private String platform;
    private Integer problemsSolved;
    private String difficulty;
    private LocalDate sessionDate;
    private String notes;

    public String getPlatform() { return platform; }
    public Integer getProblemsSolved() { return problemsSolved; }
    public String getDifficulty() { return difficulty; }
    public LocalDate getSessionDate() { return sessionDate; }
    public String getNotes() { return notes; }

    public void setPlatform(String platform) { this.platform = platform; }
    public void setProblemsSolved(Integer problemsSolved) { this.problemsSolved = problemsSolved; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
    public void setSessionDate(LocalDate sessionDate) { this.sessionDate = sessionDate; }
    public void setNotes(String notes) { this.notes = notes; }
}