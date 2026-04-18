package com.divya.demo.service;

import org.springframework.data.jpa.repository.JpaRepository;

import com.divya.demo.entiy.Employee;

import antlr.collections.List;

public interface EmployeeService {
	
	public Employee findBYId( int empid);

	public Employee findAll();
	
	public List findAlladdress();
	
	public Employee save(Employee e);

}
	
	


