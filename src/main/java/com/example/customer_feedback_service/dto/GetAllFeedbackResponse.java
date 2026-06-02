package com.example.customer_feedback_service.dto;

import com.example.customer_feedback_service.model.Feedback;

import java.util.List;

public record GetAllFeedbackResponse(
        long total_documents,
        boolean is_first_page,
        boolean is_last_page,
        List<Feedback> documents) {
}
