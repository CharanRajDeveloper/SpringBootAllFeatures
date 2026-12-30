package com.test.passwordChecker;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordChecker {
	public static void main(String[] args) {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

		String storedPassword = "$2a$10$VwN9MvY8yF7ZYwF6xnyDT./YAdF2Xo4KYsN3kucdsdgXvE6v8Lxha";

		boolean result = encoder.matches("admin123", storedPassword);

		System.out.println(result);
	}
}
