package com.yukthi.controller;

import com.yukthi.dto.ApiResponse;
import com.yukthi.dto.MockTestRequest;
import com.yukthi.entity.MockTest;
import com.yukthi.service.MockTestService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/mocktest")
@CrossOrigin(origins = "*")
public class MockTestController {

    @Autowired
    private MockTestService mockTestService;

    // POST /api/mocktest/add  — Add a new test result
    @PostMapping("/add")
    public ResponseEntity<?> addTest(@Valid @RequestBody MockTestRequest request,
                                     Authentication authentication) {
        try {
            String email = authentication.getName();
            MockTest test = mockTestService.addTest(request, email);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse(true, "Mock test result added!", test));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }

    // GET /api/mocktest/all  — Get all test results
    @GetMapping("/all")
    public ResponseEntity<?> getAllTests(Authentication authentication) {
        String email = authentication.getName();
        List<MockTest> tests = mockTestService.getTestsByUser(email);
        return ResponseEntity.ok(new ApiResponse(true, "Tests fetched", tests));
    }

    // GET /api/mocktest/average  — Get average score
    @GetMapping("/average")
    public ResponseEntity<?> getAverageScore(Authentication authentication) {
        String email = authentication.getName();
        Double avg = mockTestService.getAverageScore(email);
        return ResponseEntity.ok(new ApiResponse(true, "Average score fetched",
                Map.of("averageScore", avg)));
    }

    // DELETE /api/mocktest/{id}  — Delete a test result
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTest(@PathVariable Long id,
                                        Authentication authentication) {
        try {
            String email = authentication.getName();
            mockTestService.deleteTest(id, email);
            return ResponseEntity.ok(new ApiResponse(true, "Test deleted"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }
}
