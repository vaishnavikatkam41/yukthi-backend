package com.yukthi.controller;

import com.yukthi.dto.ApiResponse;
import com.yukthi.dto.StudySessionRequest;
import com.yukthi.entity.StudySession;
import com.yukthi.service.StudyTrackerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/study")
@CrossOrigin(origins = "*")
public class StudyTrackerController {

    @Autowired
    private StudyTrackerService studyTrackerService;

    // POST /api/study/session  — Add a study session
    @PostMapping("/session")
    public ResponseEntity<?> addSession(@Valid @RequestBody StudySessionRequest request,
                                        Authentication authentication) {
        try {
            String email = authentication.getName();
            StudySession session = studyTrackerService.addSession(request, email);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse(true, "Study session added!", session));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }

    // GET /api/study/sessions  — Get all study sessions
    @GetMapping("/sessions")
    public ResponseEntity<?> getSessions(Authentication authentication) {
        String email = authentication.getName();
        List<StudySession> sessions = studyTrackerService.getSessionsByUser(email);
        return ResponseEntity.ok(new ApiResponse(true, "Sessions fetched", sessions));
    }

    // GET /api/study/total-hours  — Get total hours studied
    @GetMapping("/total-hours")
    public ResponseEntity<?> getTotalHours(Authentication authentication) {
        String email = authentication.getName();
        Double totalHours = studyTrackerService.getTotalHoursStudied(email);
        return ResponseEntity.ok(new ApiResponse(true, "Total hours fetched",
                Map.of("totalHoursStudied", totalHours)));
    }

    // DELETE /api/study/session/{id}  — Delete a study session
    @DeleteMapping("/session/{id}")
    public ResponseEntity<?> deleteSession(@PathVariable Long id,
                                           Authentication authentication) {
        try {
            String email = authentication.getName();
            studyTrackerService.deleteSession(id, email);
            return ResponseEntity.ok(new ApiResponse(true, "Session deleted"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }
}
