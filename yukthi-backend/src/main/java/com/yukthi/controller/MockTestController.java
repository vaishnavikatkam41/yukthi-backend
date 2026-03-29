package com.yukthi.controller;

import com.yukthi.entity.MockTest;
import com.yukthi.service.MockTestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mock")
@CrossOrigin("*")
public class MockTestController {

    @Autowired
    private MockTestService mockTestService;

    // ✅ Save mock test
    @PostMapping
    public MockTest saveTest(@RequestBody MockTest test,
                             @RequestParam String email) {
        return mockTestService.saveMockTest(test, email);
    }

    // ✅ Get all mock tests of user
    @GetMapping
    public List<MockTest> getTests(@RequestParam String email) {
        return mockTestService.getUserTests(email);
    }
}