package com.test.health;

import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class PaymentServiceHealthIndicator implements HealthIndicator {

	@Override
	public Health health() {
		boolean isServiceAvailable = checkPaymentService();
		if (isServiceAvailable) {
			return Health.up().withDetail("Payment Service", "Available").build();
		} else {
			return Health.down().withDetail("Payment Service", "Not available").build();
		}

	}

	public boolean checkPaymentService() {
		return true;
	}

}