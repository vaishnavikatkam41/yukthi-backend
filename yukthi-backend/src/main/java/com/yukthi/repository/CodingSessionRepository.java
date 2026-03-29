package com.yukthi.repository;

import com.yukthi.entity.CodingSession;
import com.yukthi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CodingSessionRepository extends JpaRepository<CodingSession, Long> {

    List<CodingSession> findByUserOrderBySessionDateDesc(User user);

    @Query("SELECT SUM(c.problemsSolved) FROM CodingSession c WHERE c.user = :user")
    Integer sumProblemsSolvedByUser(User user);
}