package com.yukthi.controller;

import com.yukthi.dto.ApiResponse;
import com.yukthi.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    // GET /api/dashboard/stats  — Get full dashboard summary
    @GetMapping("/stats")
    public ResponseEntity<?> getDashboardStats(Authentication authentication) {
        try {
            String email = authentication.getName();
            Map<String, Object> stats = dashboardService.getDashboardStats(email);
            return ResponseEntity.ok(new ApiResponse(true, "Dashboard stats fetched", stats));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }
}
