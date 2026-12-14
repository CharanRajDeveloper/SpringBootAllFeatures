package com.test.context;

public class MyCustomEvent {

	private String message;

	public MyCustomEvent(String message) {
		this.message = message;
	}

	public String getMessage() {
		return message;
	}
}
