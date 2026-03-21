package com.yukthi.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class StudySessionRequest {

    @NotBlank(message = "Subject is required")
    private String subject;

    @NotNull(message = "Hours studied is required")
    @Min(value = 0, message = "Hours studied cannot be negative")
    private Double hoursStudied;

    @NotNull(message = "Study date is required")
    private LocalDate studyDate;

    private String topic;
    private String notes;
}
