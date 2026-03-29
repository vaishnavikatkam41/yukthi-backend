package com.yukthi.controller;

import com.yukthi.entity.ResumeScore;
import com.yukthi.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resume")
@CrossOrigin("*")
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    // 🔥 SAVE RESUME
    @PostMapping
    public ResumeScore saveResume(@RequestBody ResumeScore resume,
                                  @RequestParam String email) {

        return resumeService.saveResume(resume, email);
    }

    // 🔥 GET ALL RESUMES
    @GetMapping
    public List<ResumeScore> getResumes(@RequestParam String email) {

        return resumeService.getResumes(email);
    }
}