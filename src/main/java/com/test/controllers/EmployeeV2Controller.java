package com.test.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v2/employees")
public class EmployeeV2Controller {
	@GetMapping
	public ResponseEntity<String> getEmployees(){
		return ResponseEntity.ok("Employee API version 2");
	}

}
