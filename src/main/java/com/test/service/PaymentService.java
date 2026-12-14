package com.test.service;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Service
@Lazy
public class PaymentService {

	public PaymentService() {
		System.out.println("Payment service bean initialization");
	}

	public String processPayment() {
		return "Payment processed";
	}

}
