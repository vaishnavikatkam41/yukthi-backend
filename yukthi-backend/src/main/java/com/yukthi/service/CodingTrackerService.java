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

    // Add a new coding session
    public CodingSession addSession(CodingSessionRequest request, String email) {
        User user = getUserByEmail(email);

        CodingSession session = new CodingSession();
        session.setUser(user);
        session.setPlatform(request.getPlatform());
        session.setProblemsSolved(request.getProblemsSolved());
        session.setDifficulty(request.getDifficulty());
        session.setSessionDate(request.getSessionDate());
        session.setNotes(request.getNotes());

        return codingSessionRepository.save(session);
    }

    // Get all sessions for a user
    public List<CodingSession> getSessionsByUser(String email) {
        User user = getUserByEmail(email);
        return codingSessionRepository.findByUserOrderBySessionDateDesc(user);
    }

    // Get total problems solved
    public Integer getTotalProblemsSolved(String email) {
        User user = getUserByEmail(email);
        Integer total = codingSessionRepository.sumProblemsSolvedByUser(user);
        return total != null ? total : 0;
    }

    // Delete a session
    public void deleteSession(Long sessionId, String email) {
        CodingSession session = codingSessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));

        if (!session.getUser().getEmail().equals(email)) {
            throw new RuntimeException("Access denied");
        }

        codingSessionRepository.delete(session);
    }

    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
