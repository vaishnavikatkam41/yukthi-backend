package com.yukthi.controller;

import com.yukthi.dto.ApiResponse;
import com.yukthi.dto.CodingSessionRequest;
import com.yukthi.entity.CodingSession;
import com.yukthi.service.CodingTrackerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/coding")
@CrossOrigin(origins = "*")
public class CodingTrackerController {

    @Autowired
    private CodingTrackerService codingTrackerService;

    // POST /api/coding/session  — Add a new coding session
    @PostMapping("/session")
    public ResponseEntity<?> addSession(@Valid @RequestBody CodingSessionRequest request,
                                        Authentication authentication) {
        try {
            String email = authentication.getName();
            CodingSession session = codingTrackerService.addSession(request, email);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse(true, "Coding session added!", session));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }

    // GET /api/coding/sessions  — Get all sessions for logged-in user
    @GetMapping("/sessions")
    public ResponseEntity<?> getSessions(Authentication authentication) {
        String email = authentication.getName();
        List<CodingSession> sessions = codingTrackerService.getSessionsByUser(email);
        return ResponseEntity.ok(new ApiResponse(true, "Sessions fetched", sessions));
    }

    // GET /api/coding/total  — Get total problems solved
    @GetMapping("/total")
    public ResponseEntity<?> getTotalProblems(Authentication authentication) {
        String email = authentication.getName();
        Integer total = codingTrackerService.getTotalProblemsSolved(email);
        return ResponseEntity.ok(new ApiResponse(true, "Total problems fetched",
                Map.of("totalProblemsSolved", total)));
    }

    // DELETE /api/coding/session/{id}  — Delete a session
    @DeleteMapping("/session/{id}")
    public ResponseEntity<?> deleteSession(@PathVariable Long id,
                                           Authentication authentication) {
        try {
            String email = authentication.getName();
            codingTrackerService.deleteSession(id, email);
            return ResponseEntity.ok(new ApiResponse(true, "Session deleted"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }
}
