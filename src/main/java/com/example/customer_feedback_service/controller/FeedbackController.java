package com.example.customer_feedback_service.controller;

import com.example.customer_feedback_service.dto.CreateFeedbackRequest;
import com.example.customer_feedback_service.dto.GetAllFeedbackResponse;
import com.example.customer_feedback_service.model.Feedback;
import com.example.customer_feedback_service.service.FeedbackService;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/feedback")
public class FeedbackController {

    private final FeedbackService feedbackService ;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @GetMapping
    public ResponseEntity<GetAllFeedbackResponse> getAllFeedback(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int perPage,
            @RequestParam (required = false)Integer rating,
            @RequestParam (required = false)String customer,
            @RequestParam (required = false)String product,
            @RequestParam (required = false)String vendor
    ) {

        return ResponseEntity
                .status(200)
                .body(feedbackService.getAllFeedback(page, perPage, rating, customer, product, vendor));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Feedback> getFeedbackById(@PathVariable String id) {

        return feedbackService.getFeedbackById(id)
                .map(ResponseEntity::ok)// transform the optional to response entity
                .orElse(ResponseEntity.notFound().build());

    }

    @PostMapping
    public ResponseEntity<Feedback> postFeedback(@RequestBody CreateFeedbackRequest request) {

        Feedback savedFeedback = feedbackService.createFeedback(request);

        //read from database and get the id
        String mongoId = savedFeedback.getId();

        return ResponseEntity
                .status(201)
                .header("Location", "/feedback/"+mongoId)
                .body(savedFeedback);
    }

}