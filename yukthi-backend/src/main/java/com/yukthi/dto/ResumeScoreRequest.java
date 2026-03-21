package com.yukthi.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ResumeScoreRequest {

    private String resumeVersion;

    @NotNull(message = "ATS score is required")
    @Min(value = 0, message = "Score must be at least 0")
    @Max(value = 100, message = "Score must be at most 100")
    private Double atsScore;

    private String keywords;
    private String suggestions;
}
