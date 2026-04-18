package com.divya.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.divya.demo.entiy.Employee;
import com.divya.demo.service.EmployeeService;
import com.divya.request.EmployeeRequest;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
	
	
	@Autowired
	public EmployeeService service;
	
	
	//  @PostMapping("/save")
	//	public Employee save(@Validated @RequestBody Employee e) {
	//		return service.save(e);
	
	
	@PostMapping("/save")
	public Employee save(@Validated @RequestBody EmployeeRequest e) {
//		 Employee entity=new Employee();
//		 entity.setEmpid(e.getEmpid());
//		 entity.setEmpname(e.getEmpname());
//		 entity.setEmpsalary(e.getEmpsalary());
		return service.save(e);
	}
		@GetMapping("/findByid")
		public Employee findById() {
			return service.findBYId(Employee.getempid());
			
		}
		
			
	@GetMapping("/findAll")
	public Employee findAll() {
		return service.findAll();
		
	}
	
}
//eeeeeeeeeeeeee
