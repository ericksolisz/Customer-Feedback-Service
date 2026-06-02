package com.example.customer_feedback_service.service;

import com.example.customer_feedback_service.dto.CreateFeedbackRequest;
import com.example.customer_feedback_service.dto.GetAllFeedbackResponse;
import com.example.customer_feedback_service.model.Feedback;
import com.example.customer_feedback_service.repository.FeedbackRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


import java.util.Optional;

@Service
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;

    public FeedbackService(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    public Feedback createFeedback(CreateFeedbackRequest request) {

        //create feedback object
        Feedback feedback = new Feedback(
                request.rating(),
                request.feedback(),
                request.customer(),
                request.product(),
                request.vendor());

        return feedbackRepository.save(feedback);
    }

    public GetAllFeedbackResponse getAllFeedback(int page, int size) {
        //first sanitize the page and size
        page = Math.max(page, 1);

        //min 5 , max 20 , if not between these then = 10
        size= (size < 5 || size>20 ) ? 10 : size;

        Pageable pageable = PageRequest.of(page-1,
                size,
                Sort.by(Sort.Direction.DESC, "id"));

        Page<Feedback> feedbackPage=  feedbackRepository.findAll(pageable);

        //build dto response and return it

        return new GetAllFeedbackResponse(
                feedbackPage.getTotalElements(),
                feedbackPage.isFirst(),
                feedbackPage.isLast(),
                feedbackPage.getContent());
    }

    public Optional<Feedback> getFeedbackById(String id){
        return feedbackRepository.findById(id);
    }


}
