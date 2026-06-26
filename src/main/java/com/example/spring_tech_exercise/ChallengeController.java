package com.example.spring_tech_exercise;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ChallengeController {

    private final ChallengeRepository repository;

    public ChallengeController(ChallengeRepository repository) {
        this.repository = repository;
    }

    // READ data from database
    @GetMapping("/challenges")
    public List<Challenge> getChallenges() {
        return repository.findAll();
    }

    // ADD data (MODIFY database)
    @GetMapping("/add")
    public String addChallenge(@RequestParam String name) {
        repository.save(new Challenge(name));
        return "Added: " + name;
    }
}