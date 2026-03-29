package com.yukthi.service;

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

    public StudySession addSession(StudySession session, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        session.setUser(user);
        return studySessionRepository.save(session);
    }

    public List<StudySession> getSessions(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return studySessionRepository.findAll();
    }
}