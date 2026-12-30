package com.test.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.test.config.AppConfig;
import com.test.entity.Employee;
import com.test.exception.ResourceNotFoundException;
import com.test.notificationService.NotificationService;
import com.test.repository.EmployeeRepository;

class EmployeeServiceTest {

	private EmployeeRepository employeeRepository;
	private NotificationService notificationService;
	private EmployeeService employeeService;

	@BeforeEach
	void setUp() {
		employeeRepository = mock(EmployeeRepository.class);
		notificationService = mock(NotificationService.class);
		employeeService = new EmployeeService(employeeRepository, notificationService, mock(AppConfig.class));
	}

	@Test
	void deleteEmployeeByIdDeletesExistingEmployee() {
		Employee employee = Employee.builder().id(10).name("Charan").build();
		when(employeeRepository.findById(10)).thenReturn(Optional.of(employee));

		employeeService.deleteEmployeeById(10);

		verify(employeeRepository).delete(employee);
	}

	@Test
	void deleteEmployeeByIdThrowsWhenEmployeeDoesNotExist() {
		when(employeeRepository.findById(99)).thenReturn(Optional.empty());

		ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
				() -> employeeService.deleteEmployeeById(99));

		assertEquals("Employee not present with ID:99", exception.getMessage());
	}
}
