package com.example.customer_feedback_service;

import org.springframework.boot.SpringApplication;

public class TestCustomerFeedbackServiceApplication {

	public static void main(String[] args) {
		SpringApplication.from(CustomerFeedbackServiceApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
