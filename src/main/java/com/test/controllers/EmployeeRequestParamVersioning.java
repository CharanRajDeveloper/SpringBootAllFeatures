package com.test.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/employee")
public class EmployeeRequestParamVersioning {

	@GetMapping(params = "version=1")
	public String getEmployee1() {
		return "Employee API version 1";
	}

	@GetMapping(params = "version=2")
	public String getEmployee2() {
		return "Employee API version 2";
	}

}
