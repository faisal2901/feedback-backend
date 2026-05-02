package com.example.feedbackbackend.controller;

import com.example.feedbackbackend.model.Feedback;
import com.example.feedbackbackend.repository.FeedbackRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/feedback")
@CrossOrigin(origins = "*")
public class FeedbackController {

    private final FeedbackRepository feedbackRepository;

    public FeedbackController(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    @GetMapping
    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }

    @PostMapping
    public Feedback saveFeedback(@RequestBody Feedback feedback) {
        feedback.setCreatedAt(LocalDateTime.now().toString());
        return feedbackRepository.save(feedback);
    }
}
