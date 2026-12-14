package com.test.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class EmployeeRequest {

	@NotBlank(message = "Employee name is required")
	@Pattern(regexp = "^[a-zA-Z]+( [a-zA-Z]+)*$", message = "Name should contain only alphabets")
	private String name;

	@NotNull(message = "Department ID is required")
	private Integer departmentId;
}
