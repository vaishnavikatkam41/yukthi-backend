package com.yukthi.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CodingSessionRequest {

    @NotBlank(message = "Platform is required")
    private String platform;

    @NotNull(message = "Problems solved is required")
    @Min(value = 0, message = "Problems solved cannot be negative")
    private Integer problemsSolved;

    private String difficulty;

    @NotNull(message = "Session date is required")
    private LocalDate sessionDate;

    private String notes;
}
