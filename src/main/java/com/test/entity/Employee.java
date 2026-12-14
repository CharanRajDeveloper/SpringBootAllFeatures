package com.test.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@Column(name = "employee_name", nullable = false, length = 100,unique = true)
	@NotNull(message = "Employee name can't be null or empty")
	@Pattern(regexp = "^[a-zA-Z]+( [a-zA-Z]+)*$", message = "Name should contain only alphabets")
	private String name;
	/*@Column(name = "dept_name", length = 100)
	@Size(min = 3,max = 98,message = "DepartName should be between 3 and 8")
	private String deptName;*/
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="dept_id")
	@JsonBackReference
	private Department department;
	@Column(name = "profile_image_path")
	private String profileImagePath;

}
