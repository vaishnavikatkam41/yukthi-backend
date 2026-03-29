package com.yukthi.repository;

import com.yukthi.entity.ResumeScore;
import com.yukthi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResumeScoreRepository extends JpaRepository<ResumeScore, Long> {

    List<ResumeScore> findByUser(User user);

}