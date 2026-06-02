package com.example.customer_feedback_service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class CustomerFeedbackServiceApplicationTests {

	@Test
	void contextLoads() {
	}

}
