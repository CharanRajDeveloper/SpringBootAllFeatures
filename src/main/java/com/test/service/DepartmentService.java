package com.test.service;

import org.springframework.stereotype.Service;

import com.test.entity.Department;
import com.test.repository.DepartmentRepository;


import org.springframework.transaction.annotation.Transactional;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class DepartmentService {

	private final DepartmentRepository departmentRepository;

	@Transactional(rollbackFor = Exception.class)
	public Department createDepartment(Department dept) {
		Department savedDept = departmentRepository.saveAndFlush(dept);
		return savedDept;
	}

}
