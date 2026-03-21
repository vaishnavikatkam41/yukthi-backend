package com.yukthi.controller;

import com.yukthi.dto.ApiResponse;
import com.yukthi.dto.ResumeScoreRequest;
import com.yukthi.entity.ResumeScore;
import com.yukthi.service.ResumeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resume")
@CrossOrigin(origins = "*")
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    // POST /api/resume/submit  — Submit ATS score
    @PostMapping("/submit")
    public ResponseEntity<?> submitScore(@Valid @RequestBody ResumeScoreRequest request,
                                         Authentication authentication) {
        try {
            String email = authentication.getName();
            ResumeScore score = resumeService.submitScore(request, email);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse(true, "Resume ATS score submitted!", score));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }

    // GET /api/resume/all  — Get all scores
    @GetMapping("/all")
    public ResponseEntity<?> getAllScores(Authentication authentication) {
        String email = authentication.getName();
        List<ResumeScore> scores = resumeService.getScoresByUser(email);
        return ResponseEntity.ok(new ApiResponse(true, "Scores fetched", scores));
    }

    // GET /api/resume/latest  — Get latest ATS score
    @GetMapping("/latest")
    public ResponseEntity<?> getLatestScore(Authentication authentication) {
        try {
            String email = authentication.getName();
            ResumeScore score = resumeService.getLatestScore(email);
            return ResponseEntity.ok(new ApiResponse(true, "Latest score fetched", score));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }
}
