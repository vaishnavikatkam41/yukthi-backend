package com.yukthi.service;

import com.yukthi.entity.User;
import com.yukthi.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CodingSessionRepository codingSessionRepository;

    @Autowired
    private MockTestRepository mockTestRepository;

    @Autowired
    private ResumeScoreRepository resumeScoreRepository;

    @Autowired
    private StudySessionRepository studySessionRepository;

    public Map<String, Object> getDashboardStats(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 🔥 SIMPLE WORKING DATA (NO ERROR METHODS)
        int totalProblems = codingSessionRepository.findByUserOrderBySessionDateDesc(user).size();
        int totalMockTests = mockTestRepository.findByUserOrderByTestDateDesc(user).size();
        int totalStudySessions = studySessionRepository.findByUserOrderByStudyDateDesc(user).size();
        int totalResumes = resumeScoreRepository.findByUser(user).size();

        // 🔥 SIMPLE SCORE CALCULATION
        double readinessScore = (totalProblems * 2)
                + (totalMockTests * 5)
                + (totalStudySessions * 3)
                + (totalResumes * 5);

        readinessScore = Math.min(readinessScore, 100);

        Map<String, Object> stats = new HashMap<>();

        stats.put("userName", user.getName());
        stats.put("totalProblemsSolved", totalProblems);
        stats.put("mockTestsCount", totalMockTests);
        stats.put("studySessionsCount", totalStudySessions);
        stats.put("resumeUploads", totalResumes);
        stats.put("placementReadinessScore", readinessScore);

        return stats;
    }
}