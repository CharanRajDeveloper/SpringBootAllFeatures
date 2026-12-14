package com.test.config;

import org.springframework.context.annotation.Bean;

import com.test.entity.EmployeeServiceLifeCycle;

public class AppConfig1 {

	@Bean(initMethod = "customInit",
	          destroyMethod = "customDestroy")
	    public EmployeeServiceLifeCycle employeeService() {
	        return new EmployeeServiceLifeCycle();
	    }

}
