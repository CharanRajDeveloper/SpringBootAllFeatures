package com.test.controllers;

import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.test.config.AppConfig;
import com.test.context.RequestContext;
import com.test.entity.Employee;
import com.test.response.EmployeeResponse;
import com.test.service.EmployeeService;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/employee")
@AllArgsConstructor
@Slf4j
public class EmployeeController {

	private final EmployeeService employeeService;
//	@org.springframework.beans.factory.annotation.Value("${com.username}")
//	private String fetchValue;
	private AppConfig appConfig;

	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/create")
	@Transactional
	public ResponseEntity<Employee> createEmployee(@Valid @RequestBody Employee emp) {
		System.out.println("Properties Value1:" + appConfig.getQa().getUsername() + ":" + appConfig.getProgram());
		System.out.println("Properties Value2:" + appConfig.getDev().getUsername());
		Employee saveEmployee = employeeService.saveEmployee(emp);
		return ResponseEntity.status(HttpStatus.OK).body(saveEmployee);
	}

	@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
	@GetMapping("/{id}")
	public ResponseEntity<Employee>  getEmployee(@PathVariable("id") int employeeId) {
		 log.info("Request ID: {}",RequestContext.getRequestId());
		 Employee employeeById = employeeService.getEmployeeById(employeeId);
		return ResponseEntity.ok(employeeById);
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<Employee>  updateEmployeeByID(@PathVariable int id, @RequestBody Employee emp) {
		Employee updateEmployeeByID = employeeService.updateEmployeeByID(id, emp);
		return ResponseEntity.ok(updateEmployeeByID);
	}
	
	@PutMapping("/updateDept/{id}/{departmentName}")
	public ResponseEntity<String> updateEmployeeDepartmentById(@PathVariable("id") int id,@PathVariable String departmentName){
		employeeService.updateEmployeeDepartmentById(id,departmentName);
		return ResponseEntity.ok("");
	}

	@DeleteMapping("/delete/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void> deleteEmployee(@PathVariable int id) {
		log.info("Deleting employee with ID: {}", id);
		employeeService.deleteEmployeeById(id);
		return ResponseEntity.noContent().build();
	}

	@PatchMapping("/patch/update")
	public ResponseEntity<Employee>  patchEmployeeByID(@RequestParam int id, @RequestBody Employee emp) {
		Employee patchEmployeeByID = employeeService.patchEmployeeByID(id, emp);
		return ResponseEntity.ok(patchEmployeeByID);
	}

	@GetMapping("/process")
	public ResponseEntity<String> process() {
		employeeService.processEmployee();
		return ResponseEntity.ok("Employee processing started...");
	}

	@GetMapping("/getAllEmployees")
	public ResponseEntity<Page<EmployeeResponse>> getAllEmployees(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "id") String sortBy,
			@RequestParam(defaultValue = "desc") String direction) {
		System.out.println("Current Thread:" + Thread.currentThread());
		Page<EmployeeResponse> allEmployess = employeeService.getAllEmployess(page,size,sortBy,direction);
		return ResponseEntity.ok(allEmployess);
	}

	@RequestMapping(value = "/employees/{id}", method = RequestMethod.HEAD)
	public ResponseEntity<Void> checkEmployee(@PathVariable int id) {
		Employee employeeById = employeeService.getEmployeeById(id);
		return ResponseEntity.ok().build();
	}

	@RequestMapping(value = "/employees/supportedMethods", method = RequestMethod.OPTIONS)
	public ResponseEntity<Void> getAllowedMethods() {
		/*
		 * return ResponseEntity.ok().allow(HttpMethod.GET, HttpMethod.POST,
		 * HttpMethod.PUT, HttpMethod.PATCH, HttpMethod.DELETE, HttpMethod.HEAD,
		 * HttpMethod.OPTIONS).build();
		 */
		HttpHeaders headers = new HttpHeaders();
		headers.setAllow(Set.of(HttpMethod.GET, HttpMethod.POST, HttpMethod.PUT, HttpMethod.PATCH, HttpMethod.DELETE,
				HttpMethod.HEAD, HttpMethod.OPTIONS));
		return new ResponseEntity<>(headers, HttpStatus.OK);
	}
	
	@PostMapping(value = "/{id}/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<String> uploadEmployeeImage(@PathVariable int id, @RequestParam("file") MultipartFile file) {
		employeeService.uploadEmployeeImage(id, file);
		return ResponseEntity.ok("Employee image uploaded successfully");
	}
	
	@GetMapping("/testLazy/{id}")
	public ResponseEntity<String> testLazyLoading(@PathVariable int id) {
		employeeService.testLazyLoading(id);
		return ResponseEntity.ok("LAZY loading tested successfully");
	}
	
	/*@Scheduled(fixedRate = 5000, scheduler = "myScheduler")
	public void task1() {
		System.out.println("Task 1 executing");
	}

	@Scheduled(fixedRate = 3000, scheduler = "myScheduler")
	public void task2() {
		System.out.println("Task 2 executing");
	}*/
}

