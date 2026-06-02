package com.example.customer_feedback_service.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "feedback")

//entity class
public class Feedback {
    @Id
    private String id;

    private Integer rating;
    private String feedback;
    private String customer;
    private String product;
    private String vendor;


    public Feedback() {
    }

    public Feedback(Integer rating, String feedback, String customer, String product, String vendor) {
        this.rating = rating;
        this.feedback = feedback;
        this.customer = customer;
        this.product = product;
        this.vendor = vendor;
    }

    public String getId() {
        return id;
    }

    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }

    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }

    public String getCustomer() { return customer; }
    public void setCustomer(String customer) { this.customer = customer; }

    public String getProduct() { return product; }
    public void setProduct(String product) { this.product = product; }

    public String getVendor() { return vendor; }
    public void setVendor(String vendor) { this.vendor = vendor; }


}
