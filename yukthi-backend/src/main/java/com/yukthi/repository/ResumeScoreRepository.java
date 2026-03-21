package com.yukthi.repository;

import com.yukthi.entity.ResumeScore;
import com.yukthi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ResumeScoreRepository extends JpaRepository<ResumeScore, Long> {

    List<ResumeScore> findByUserOrderBySubmittedAtDesc(User user);

    Optional<ResumeScore> findTopByUserOrderBySubmittedAtDesc(User user);
}
