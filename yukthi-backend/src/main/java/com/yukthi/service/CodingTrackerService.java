package com.yukthi.service;

import com.yukthi.dto.CodingSessionRequest;
import com.yukthi.entity.CodingSession;
import com.yukthi.entity.User;
import com.yukthi.repository.CodingSessionRepository;
import com.yukthi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CodingTrackerService {

    @Autowired
    private CodingSessionRepository codingSessionRepository;

    @Autowired
    private UserRepository userRepository;

    public CodingSession addSession(CodingSessionRequest request, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        CodingSession session = new CodingSession();
        session.setUser(user);
        session.setPlatform(request.getPlatform());
        session.setProblemsSolved(request.getProblemsSolved());
        session.setDifficulty(request.getDifficulty());
        session.setSessionDate(request.getSessionDate());
        session.setNotes(request.getNotes());

        return codingSessionRepository.save(session);
    }

    public List<CodingSession> getSessionsByUser(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return codingSessionRepository.findByUserOrderBySessionDateDesc(user);
    }

    public Integer getTotalProblems(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Integer total = codingSessionRepository.sumProblemsSolvedByUser(user);
        return total != null ? total : 0;
    }
}