package com.yukthi.service;

import com.yukthi.entity.ResumeScore;
import com.yukthi.entity.User;
import com.yukthi.repository.ResumeScoreRepository;
import com.yukthi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResumeService {

    @Autowired
    private ResumeScoreRepository resumeScoreRepository;

    @Autowired
    private UserRepository userRepository;

    public ResumeScore saveResume(ResumeScore resume, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        resume.setUser(user);
        resume.setAtsScore(75.0);

        if (resume.getSuggestions() == null || resume.getSuggestions().isEmpty()) {
            resume.setSuggestions("Improve resume with better keywords");
        }

        return resumeScoreRepository.save(resume);
    }

    public List<ResumeScore> getResumes(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return resumeScoreRepository.findByUser(user);
    }
}