package com.test.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {
	@Autowired
	@Lazy
	private PaymentService paymentService;

	Logger logger = LoggerFactory.getLogger(PaymentController.class);

	@GetMapping("/process")
	public String processPayment() {
		logger.info("processPayment:Info");
		logger.trace("processPayment:trace");
		logger.debug("processPayment:debug");
		logger.error("processPayment:error");
		logger.warn("processPayment:warn");
		return paymentService.processPayment();
	}
}
