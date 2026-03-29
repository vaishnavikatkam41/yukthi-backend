package com.yukthi.repository;

import com.yukthi.entity.StudySession;
import com.yukthi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface StudySessionRepository extends JpaRepository<StudySession, Long> {

    @Query("SELECT SUM(s.hoursStudied) FROM StudySession s WHERE s.user = :user")
    Double sumHoursStudiedByUser(User user);
}