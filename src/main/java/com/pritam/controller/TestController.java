package com.pritam.controller;


import org.springframework.web.bind.annotation.*;

import com.pritam.entity.TestEntity;
import com.pritam.repository.TestRepository;

import java.util.List;

@RestController
@RequestMapping("/api/test")
public class TestController {

    private final TestRepository testRepository;

    public TestController(TestRepository testRepository) {
        this.testRepository = testRepository;
    }

    @PostMapping
    public TestEntity create(@RequestBody TestEntity entity) {
        return testRepository.save(entity);
    }

    @GetMapping
    public List<TestEntity> getAll() {
        return testRepository.findAll();
    }
}
