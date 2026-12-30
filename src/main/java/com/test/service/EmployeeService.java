package com.test.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.test.config.AppConfig;
import com.test.context.RequestContext;
import com.test.entity.Department;
import com.test.entity.Employee;
import com.test.exception.IllegalArgumentExceptionforFile;
import com.test.exception.ResourceNotFoundException;
import com.test.notificationService.NotificationService;
import com.test.repository.EmployeeRepository;
import com.test.response.EmployeeResponse;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.unit.DataSize;

@Service
@CacheConfig(cacheNames = "employees")
@Slf4j
public class EmployeeService {

	private final EmployeeRepository employeeRepository;
	private final NotificationService notificationService;
	//@Value("${app.file.min-size}")
	//private DataSize minFileSize;
	//@Value("${app.file.max-size}")
	//private DataSize maxFileSize;
	private final AppConfig appConfig;

	public EmployeeService(EmployeeRepository employeeRepository,
			@Qualifier("smsService") NotificationService notificationService,AppConfig appConfig) {
		this.employeeRepository = employeeRepository;
		this.notificationService = notificationService;
		this.appConfig = appConfig;
	}

	@Transactional(propagation = Propagation.REQUIRED)
	@CacheEvict(value = "allEmployees", allEntries = true)
	public Employee saveEmployee(Employee emp) {
		Employee save = employeeRepository.saveAndFlush(emp);
		if (save != null) {
			System.out.println();
			notificationService.sendNotification(
					"Employee created successfully via " + notificationService.getClass().getSimpleName());
		}
		return save;
	}

	@Cacheable(key = "#id")
	public Employee getEmployeeById(int id) {
		System.out.println("fetching from database");
		System.out.println("Controller Request ID: " + RequestContext.getRequestId());
		return employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not present with ID:" + id));
	}

	@CachePut(key = "#id")
	@CacheEvict(value = "allEmployees", allEntries = true)
	public Employee updateEmployeeByID(int id, Employee emp) {
		Employee existingEmployee = employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not present with ID:" + id));
		if (emp.getName() != null) {
			existingEmployee.setName(emp.getName());
		}

		/*if (emp.getDeptName() != null) {
			existingEmployee.setDeptName(emp.getDeptName());
		}*/
		return employeeRepository.save(existingEmployee);
	}

	@Caching(evict = { @CacheEvict(value = "employees", key = "#id"),
			@CacheEvict(value = "allEmployees", allEntries = true) })
	@Transactional
	public void deleteEmployeeById(int id) {
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not present with ID:" + id));
		employeeRepository.delete(employee);
		log.info("Deleted employee with ID: {}", id);
	}

	public Employee patchEmployeeByID(int id, Employee employee) {
		Employee existingEmployee = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found: " + id));
		if (employee.getName() != null) {
			existingEmployee.setName(employee.getName());
		}
		/*
		 * if (employee.getDeptName() != null) {
		 * existingEmployee.setDeptName(employee.getDeptName()); }
		 */
		return employeeRepository.save(existingEmployee);
	}

	@Async("employeeTaskExecutor")
	public void processEmployee() {
		System.out.println("Processing Employee:" + Thread.currentThread().getName());
		System.out.println("Processing employee...");
	}

	
	/*public Page<Page<EmployeeResponse> getAllEmployess(int page, int size, String sortBy, String direction) {
		System.out.println("Fetching from database");
		Sort sort = direction.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
		Pageable pageResult = PageRequest.of(page, size, sort);
		Page<Employee> employeesByPageNo = employeeRepository.findAll(pageResult);
		for (Employee employee : employeesByPageNo.getContent()) {
			System.out.println(employee.getName());
			System.out.println("Department Name: "
					+ (employee.getDepartment() != null ? employee.getDepartment().getDepartmentName()
							: "No Department"));
		}
		return employeesByPageNo;
	}*/
	@Cacheable(value = "allEmployees")
public Page<EmployeeResponse> getAllEmployess(int page, int size, String sortBy, String direction) {
	System.out.println("Fetching employees from database");
	Sort sort = direction.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
	Pageable pageable = PageRequest.of(page, size, sort);
	// Fetch employees only
	Page<Employee> employees = employeeRepository.fetchAllwithDepartment(pageable);
	// Access lazy-loaded department
	return employees.map(employee -> {
		Department department = employee.getDepartment();

		System.out.println("Employee Name: " + employee.getName());

		System.out
				.println("Department Name: " + (department != null ? department.getDepartmentName() : "No Department"));

		return new EmployeeResponse(employee.getId(), employee.getName(),
				department != null ? department.getId() : null,
				department != null ? department.getDepartmentName() : null, employee.getProfileImagePath());
	});
}


	@Caching(evict = { @CacheEvict(value = "employees", key = "#id"),
			@CacheEvict(value = "allEmployees", allEntries = true) })
	@Transactional
	public Employee uploadEmployeeImage(int id, MultipartFile file) {
		// 1. Validate file
		validateFile(file);

		// 3. Validate content type
		String contentType = file.getContentType();

		if (contentType == null || !(contentType.equals("image/jpeg") || contentType.equals("image/png"))) {
			throw new IllegalArgumentExceptionforFile("Only JPG and PNG images are allowed");
		}

		// 4. Check employee exists
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + id));

		try {
			// 5. Generate unique filename
			String extension = contentType.equals("image/png") ? ".png" : ".jpg";
			String fileName = UUID.randomUUID() + extension;
			// 6. Create uploads directory
			String fileUploadDir = appConfig.getFileUploadPath();
			Path uploadDir = null;
			if(fileUploadDir!=null) {
              uploadDir = Paths.get(fileUploadDir).toAbsolutePath().normalize();
			}
			Files.createDirectories(uploadDir);
			// 7. Save image
			Path filePath = uploadDir.resolve(fileName);
			file.transferTo(filePath);
			// 8. Update employee image path
			employee.setProfileImagePath(fileName);
			return employeeRepository.save(employee);
		} catch (IOException e) {
			throw new RuntimeException("Unable to upload employee image", e);
		}
	}

	public void validateFile(MultipartFile file) {
		if (file.isEmpty() || file == null) {
			throw new IllegalArgumentExceptionforFile("File can't be Empty/null");
		}
		long fileSize = file.getSize();
		long minFileSize = appConfig.getMinFileSize().toBytes();
		if (fileSize < minFileSize) {
			throw new IllegalArgumentExceptionforFile("Minimum file size should be " + minFileSize);
		}
		long maxFileSize = appConfig.getMaxFileSize().toBytes();
		if(fileSize>maxFileSize) {
			throw new IllegalArgumentExceptionforFile("Maximum file size should be " + maxFileSize);
		}
	}
	
	public void updateEmployeeDepartmentById(int id, String deptName) {
		System.out.println("fetching from database");
		Employee emp = employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not present with ID:" + id));
		if (emp != null) {
			//employeeRepository.updateDepartment(deptName, id);
		}
	}
	
	@Transactional(readOnly = true)
	public void testLazyLoading(int id) {
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found"));
		System.out.println("Employee Name: " + employee.getName());
		System.out.println("Fetching Department...");
		System.out.println("Department: " + employee.getDepartment().getDepartmentName());
	}

}
