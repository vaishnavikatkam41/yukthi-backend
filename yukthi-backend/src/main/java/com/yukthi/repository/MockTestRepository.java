package com.yukthi.repository;

import com.yukthi.entity.MockTest;
import com.yukthi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MockTestRepository extends JpaRepository<MockTest, Long> {

    List<MockTest> findByUserOrderByTestDateDesc(User user);

    @Query("SELECT AVG(m.score) FROM MockTest m WHERE m.user = ?1")
    Double avgScoreByUser(User user);
}
