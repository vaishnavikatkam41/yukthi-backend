package com.yukthi.repository;

import com.yukthi.entity.StudySession;
import com.yukthi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudySessionRepository extends JpaRepository<StudySession, Long> {

    List<StudySession> findByUserOrderByStudyDateDesc(User user);

    @Query("SELECT SUM(s.hoursStudied) FROM StudySession s WHERE s.user = ?1")
    Double sumHoursStudiedByUser(User user);
}
