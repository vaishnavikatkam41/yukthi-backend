package com.yukthi.service;

import com.yukthi.entity.User;
import com.yukthi.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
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

    // Return all dashboard stats for a user
    public Map<String, Object> getDashboardStats(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Collect all stats
        Integer totalProblems = codingSessionRepository.sumProblemsSolvedByUser(user);
        Double avgTestScore = mockTestRepository.avgScoreByUser(user);
        Double totalHours = studySessionRepository.sumHoursStudiedByUser(user);

        // Get latest ATS resume score
        Double latestAtsScore = resumeScoreRepository
                .findTopByUserOrderBySubmittedAtDesc(user)
                .map(r -> r.getAtsScore())
                .orElse(0.0);

        // Calculate placement readiness score (weighted)
        double readinessScore = calculateReadinessScore(
                totalProblems != null ? totalProblems : 0,
                avgTestScore != null ? avgTestScore : 0.0,
                totalHours != null ? totalHours : 0.0,
                latestAtsScore
        );

        // Get motivational message based on score
        String motivation = getMotivationalMessage(readinessScore);

        // Build dashboard response
        Map<String, Object> stats = new HashMap<>();
        stats.put("userName", user.getName());
        stats.put("totalProblemsSolved", totalProblems != null ? totalProblems : 0);
        stats.put("averageTestScore", avgTestScore != null ? Math.round(avgTestScore * 100.0) / 100.0 : 0.0);
        stats.put("totalHoursStudied", totalHours != null ? totalHours : 0.0);
        stats.put("latestAtsScore", latestAtsScore);
        stats.put("placementReadinessScore", readinessScore);
        stats.put("motivationalMessage", motivation);
        stats.put("codingSessionsCount", codingSessionRepository.findByUserOrderBySessionDateDesc(user).size());
        stats.put("mockTestsCount", mockTestRepository.findByUserOrderByTestDateDesc(user).size());

        return stats;
    }

    // Simple weighted formula to compute placement readiness (0 to 100)
    private double calculateReadinessScore(int problems, double avgScore, double hours, double atsScore) {
        double codingScore = Math.min(problems / 2.0, 25);   // max 25 points (50 problems)
        double testScore = avgScore * 0.30;                    // max 30 points
        double studyScore = Math.min(hours / 2.0, 25);        // max 25 points (50 hours)
        double resumeScore = atsScore * 0.20;                  // max 20 points

        double total = codingScore + testScore + studyScore + resumeScore;
        return Math.min(Math.round(total * 100.0) / 100.0, 100.0);
    }

    // Return a motivational message based on score
    private String getMotivationalMessage(double score) {
        if (score >= 80) return "You are placement-ready! Keep up the great work!";
        if (score >= 60) return "Great progress! A few more sessions and you will be there!";
        if (score >= 40) return "You are on track. Stay consistent and keep pushing!";
        if (score >= 20) return "Good start! Focus on coding and mock tests to boost your score.";
        return "Every journey starts with a single step. Begin today!";
    }
}
