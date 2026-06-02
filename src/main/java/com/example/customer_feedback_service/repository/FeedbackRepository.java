package com.example.customer_feedback_service.repository;



import com.example.customer_feedback_service.model.Feedback;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FeedbackRepository extends MongoRepository<Feedback, String> {
}