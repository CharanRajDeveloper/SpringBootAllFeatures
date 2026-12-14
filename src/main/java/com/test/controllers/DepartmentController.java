package com.test.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.ResponseEntity.BodyBuilder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.entity.Department;
import com.test.service.DepartmentService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;

@RestController
@RequestMapping("/dept")
@Data
@AllArgsConstructor
public class DepartmentController {
	private final DepartmentService departmentService;

	@PostMapping("/create")
	public ResponseEntity<Department> createDepartment(@Valid @RequestBody Department dept) {
		Department department = departmentService.createDepartment(dept);
		return ResponseEntity.status(HttpStatus.CREATED).body(department);
	}

}
