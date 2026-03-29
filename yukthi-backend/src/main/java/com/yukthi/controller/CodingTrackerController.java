package com.yukthi.controller;

import com.yukthi.dto.CodingSessionRequest;
import com.yukthi.entity.CodingSession;
import com.yukthi.service.CodingTrackerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/coding")
@CrossOrigin("*")
public class CodingTrackerController {

    @Autowired
    private CodingTrackerService codingService;

    @PostMapping
    public CodingSession addSession(@RequestBody CodingSessionRequest request,
                                    @RequestParam String email) {
        return codingService.addSession(request, email);
    }

    @GetMapping
    public List<CodingSession> getSessions(@RequestParam String email) {
        return codingService.getSessionsByUser(email);
    }

    @GetMapping("/total")
    public Integer total(@RequestParam String email) {
        return codingService.getTotalProblems(email);
    }
}