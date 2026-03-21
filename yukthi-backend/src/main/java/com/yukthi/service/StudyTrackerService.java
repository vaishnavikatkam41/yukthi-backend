package com.yukthi.service;

import com.yukthi.dto.StudySessionRequest;
import com.yukthi.entity.StudySession;
import com.yukthi.entity.User;
import com.yukthi.repository.StudySessionRepository;
import com.yukthi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudyTrackerService {

    @Autowired
    private StudySessionRepository studySessionRepository;

    @Autowired
    private UserRepository userRepository;

    // Add a new study session
    public StudySession addSession(StudySessionRequest request, String email) {
        User user = getUserByEmail(email);

        StudySession session = new StudySession();
        session.setUser(user);
        session.setSubject(request.getSubject());
        session.setHoursStudied(request.getHoursStudied());
        session.setStudyDate(request.getStudyDate());
        session.setTopic(request.getTopic());
        session.setNotes(request.getNotes());

        return studySessionRepository.save(session);
    }

    // Get all study sessions for a user
    public List<StudySession> getSessionsByUser(String email) {
        User user = getUserByEmail(email);
        return studySessionRepository.findByUserOrderByStudyDateDesc(user);
    }

    // Get total hours studied
    public Double getTotalHoursStudied(String email) {
        User user = getUserByEmail(email);
        Double total = studySessionRepository.sumHoursStudiedByUser(user);
        return total != null ? total : 0.0;
    }

    // Delete a study session
    public void deleteSession(Long sessionId, String email) {
        StudySession session = studySessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Study session not found"));

        if (!session.getUser().getEmail().equals(email)) {
            throw new RuntimeException("Access denied");
        }

        studySessionRepository.delete(session);
    }

    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
