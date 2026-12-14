package com.test.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.test.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	/*@Modifying
	@Transactional
	@Query("update Employee e SET e.deptName=:dept where e.id=:id")
	int updateDepartment(@Param("dept") String departName, @Param("id") int id);*/
	
	//@Query("SELECT e FROM Employee e JOIN FETCH e.department") -> using Join Fetch
	/*
	 * below is EntityGraph approach...
	 */
	@EntityGraph(attributePaths = {"department"})
	@Query("SELECT e FROM Employee e")
	Page<Employee> fetchAllwithDepartment(Pageable pageable);
	
}
