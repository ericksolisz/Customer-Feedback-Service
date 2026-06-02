package com.example.customer_feedback_service.dto;

public record CreateFeedbackRequest(
        int rating,
        String feedback,
        String customer,
        String product,
        String vendor
) {
}