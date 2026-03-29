package com.yukthi.service;

import com.yukthi.entity.MockTest;
import com.yukthi.entity.User;
import com.yukthi.repository.MockTestRepository;
import com.yukthi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MockTestService {

    @Autowired
    private MockTestRepository mockTestRepository;

    @Autowired
    private UserRepository userRepository;

    public MockTest saveMockTest(MockTest test, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        test.setUser(user);

        // calculate score automatically
        if (test.getTotalQuestions() != null && test.getCorrectAnswers() != null) {
            double score = (test.getCorrectAnswers() * 100.0) / test.getTotalQuestions();
            test.setScore(score);
        }

        return mockTestRepository.save(test);
    }

    public List<MockTest> getUserTests(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return mockTestRepository.findByUserOrderByTestDateDesc(user);
    }
}