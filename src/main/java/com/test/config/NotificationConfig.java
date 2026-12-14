package com.test.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import com.test.notificationService.NotificationService;
import com.test.notificationServiceImpl.EmailNotification;
import com.test.notificationServiceImpl.SMSNotification;

@Configuration
public class NotificationConfig {

	@Bean
	@Primary
	public NotificationService emailService() {
		return new EmailNotification();
	}
	
	@Bean
	public NotificationService smsService() {
		return new SMSNotification();
	}
}
