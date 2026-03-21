package com.yukthi.service;

import com.yukthi.dto.MockTestRequest;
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

    // Add a new mock test result
    public MockTest addTest(MockTestRequest request, String email) {
        User user = getUserByEmail(email);

        // Calculate score percentage
        double score = ((double) request.getCorrectAnswers() / request.getTotalQuestions()) * 100;

        MockTest test = new MockTest();
        test.setUser(user);
        test.setTopic(request.getTopic());
        test.setTotalQuestions(request.getTotalQuestions());
        test.setCorrectAnswers(request.getCorrectAnswers());
        test.setScore(Math.round(score * 100.0) / 100.0);
        test.setTestDate(request.getTestDate());
        test.setRemarks(request.getRemarks());

        return mockTestRepository.save(test);
    }

    // Get all test results for a user
    public List<MockTest> getTestsByUser(String email) {
        User user = getUserByEmail(email);
        return mockTestRepository.findByUserOrderByTestDateDesc(user);
    }

    // Get average score for a user
    public Double getAverageScore(String email) {
        User user = getUserByEmail(email);
        Double avg = mockTestRepository.avgScoreByUser(user);
        return avg != null ? Math.round(avg * 100.0) / 100.0 : 0.0;
    }

    // Delete a test
    public void deleteTest(Long testId, String email) {
        MockTest test = mockTestRepository.findById(testId)
                .orElseThrow(() -> new RuntimeException("Mock test not found"));

        if (!test.getUser().getEmail().equals(email)) {
            throw new RuntimeException("Access denied");
        }

        mockTestRepository.delete(test);
    }

    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
