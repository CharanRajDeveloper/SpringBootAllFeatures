package com.test.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.entity.EmployeeServiceLifeCycle;

@RestController
public class EmployeeControllerLifeCycle {

	private final EmployeeServiceLifeCycle employeeService;

    public EmployeeControllerLifeCycle(EmployeeServiceLifeCycle employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/employees")
    public String getEmployees() {

        employeeService.getEmployees();

        return "Employee details fetched successfully";
    }

}
