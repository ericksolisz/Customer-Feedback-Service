package com.example.customer_feedback_service.service;

import com.example.customer_feedback_service.dto.CreateFeedbackRequest;
import com.example.customer_feedback_service.dto.GetAllFeedbackResponse;
import com.example.customer_feedback_service.model.Feedback;
import com.example.customer_feedback_service.repository.FeedbackRepository;
import org.springframework.data.domain.*;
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

    public GetAllFeedbackResponse getAllFeedback(int page, int size, Integer rating , String customer, String product, String vendor) {
        //first sanitize the page and size
        page = Math.max(page, 1);
        //min 5 , max 20 , if not between these then = 10
        size= (size < 5 || size>20 ) ? 10 : size;

        Feedback probe = new Feedback();
        if (rating != null){probe.setRating(rating);}
        probe.setCustomer(customer);
        probe.setProduct(product);
        probe.setVendor(vendor);

        System.out.println(probe.getRating());
        System.out.println(probe.getCustomer());
        System.out.println(probe.getProduct());
        System.out.println(probe.getVendor());

        ExampleMatcher matcher = ExampleMatcher.matching()
                .withIgnoreNullValues()
                .withIgnoreCase()
                .withMatcher("rating", ExampleMatcher.GenericPropertyMatchers.exact())
                .withMatcher("customer", ExampleMatcher.GenericPropertyMatchers.contains())
                .withMatcher("product", ExampleMatcher.GenericPropertyMatchers.contains())
                .withMatcher("vendor", ExampleMatcher.GenericPropertyMatchers.contains());

        Example<Feedback> example = Example.of(probe, matcher);


        Pageable pageable = PageRequest.of(page-1,
                size,
                Sort.by(Sort.Direction.DESC, "id"));

        Page<Feedback> feedbackPage=  feedbackRepository.findAll(example,pageable);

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
