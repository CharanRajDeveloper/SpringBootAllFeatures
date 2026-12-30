package com.test.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/employee")
public class EmployeeHeaderAndMediaVersioning {

	@GetMapping(headers = "X-API-VERSIONV=1")
	public String getEmployeeV1() {
		return "Employee X-API-VERSIONV1";
	}

	@GetMapping(headers = "X-API-VERSIONV=2")
	public String getEmployeeV2() {
		return "Employee X-API-VERSIONV2";
	}

	@GetMapping(produces = "application/vnd.company.v1+json")
	public String getEmployeeMV1() {
		return "Employee API MVersion 1";
	}

	@GetMapping(produces = "application/vnd.company.v2+json")
	public String getEmployeeMV2() {
		return "Employee API MVersion 2";
	}

}
