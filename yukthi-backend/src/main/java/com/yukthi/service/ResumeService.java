package com.yukthi.service;

import com.yukthi.dto.ResumeScoreRequest;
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

    // Submit an ATS score for user's resume
    public ResumeScore submitScore(ResumeScoreRequest request, String email) {
        User user = getUserByEmail(email);

        ResumeScore score = new ResumeScore();
        score.setUser(user);
        score.setResumeVersion(request.getResumeVersion());
        score.setAtsScore(request.getAtsScore());
        score.setKeywords(request.getKeywords());
        score.setSuggestions(request.getSuggestions());

        return resumeScoreRepository.save(score);
    }

    // Get all resume scores for a user
    public List<ResumeScore> getScoresByUser(String email) {
        User user = getUserByEmail(email);
        return resumeScoreRepository.findByUserOrderBySubmittedAtDesc(user);
    }

    // Get the latest resume score
    public ResumeScore getLatestScore(String email) {
        User user = getUserByEmail(email);
        return resumeScoreRepository.findTopByUserOrderBySubmittedAtDesc(user)
                .orElseThrow(() -> new RuntimeException("No resume score found"));
    }

    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
