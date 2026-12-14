package com.test.notificationServiceImpl;

import org.springframework.stereotype.Service;

import com.test.notificationService.NotificationService;

//@Service("smsService")
public class SMSNotification implements NotificationService {

	@Override
	public void sendNotification(String message) {
		System.out.println(message);

	}

}
