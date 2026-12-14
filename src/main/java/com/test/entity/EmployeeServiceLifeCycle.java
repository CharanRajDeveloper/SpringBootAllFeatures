package com.test.entity;

import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Service
public class EmployeeServiceLifeCycle {
	public EmployeeServiceLifeCycle() {
		System.out.println("EmployeeService constructor called");
	}

// Initialization callback
	@PostConstruct
	public void init() {

		System.out.println("Initializing EmployeeService...");

		// Load application configuration
		System.out.println("Loading employee configuration...");

		// Initialize required resources
		System.out.println("Employee resources initialized");
	}

	public void getEmployees() {
		System.out.println("Fetching employee details...");
	}

// Destruction callback
	@PreDestroy
	public void cleanup() {

		System.out.println("Cleaning up EmployeeService...");

		// Release resources
		System.out.println("Closing employee resources...");

		System.out.println("EmployeeService cleanup completed");
	}
}
