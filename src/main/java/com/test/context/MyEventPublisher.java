package com.test.context;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class MyEventPublisher {
	@Autowired
	private ApplicationEventPublisher publisher;

	public void publishEvent() {
		MyCustomEvent event = new MyCustomEvent("Order placed successfully");
		publisher.publishEvent(event);
	}
}
