package com.test.notificationServiceImpl;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.test.notificationService.NotificationService;

//@Service("emailService")
//@Primary
public class EmailNotification implements NotificationService {

	@Override
	public void sendNotification(String message) {
		System.out.println(message);

	}

}
