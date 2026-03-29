package com.yukthi.controller;

import com.yukthi.entity.StudySession;
import com.yukthi.service.StudyTrackerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/study")
@CrossOrigin("*")
public class StudyTrackerController {

    @Autowired
    private StudyTrackerService studyService;

    @PostMapping
    public StudySession addSession(@RequestBody StudySession session,
                                  @RequestParam String email) {
        return studyService.addSession(session, email);
    }

    @GetMapping
    public List<StudySession> getSessions(@RequestParam String email) {
        return studyService.getSessions(email);
    }
}