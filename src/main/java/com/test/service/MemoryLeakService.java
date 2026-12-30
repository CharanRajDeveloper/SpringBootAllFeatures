package com.test.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.test.memory.MemoryLeakEmployee;

@Service
public class MemoryLeakService {

	private static final List<MemoryLeakEmployee> employees = Collections.synchronizedList(new ArrayList<>());

	public void createEmployees(int count) {

		for (int i = 0; i < count; i++) {

			MemoryLeakEmployee employee = new MemoryLeakEmployee(employees.size() + i);

			employees.add(employee);
		}
	}

	public int getEmployeeCount() {
		return employees.size();
	}

	public void clearEmployees() {
		employees.clear();
	}
}