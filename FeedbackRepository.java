package com.example.feedbackbackend.repository;

import com.example.feedbackbackend.model.Feedback;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FeedbackRepository extends MongoRepository<Feedback, String> {
}
