package com.divya.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.divya.demo.entiy.Employee;
import com.divya.demo.repository.EmployeeRepository;

public abstract class EmployeeServiceImp implements EmployeeService {

	
	@Autowired
	public EmployeeRepository emprep;
	
	@Override
	public Employee findBYId(int empid) {
	Optional<Employee> ope=emprep.findById(e);
	if(op.isPresent()) {
		return emprep.findById(e).get();
		
	}
	else {
		return null;
	}
	@Override
	public Employee save(Employee e) {
		// TODO Auto-generated method stub
		return emperep.save(e);
	}

	@Override
        public List<Employee> findAll() {
		
		// TODO Auto-generated method stub
		return emperep.findAll();
		
		
	}}




/*
 * //@Override 
 * public Employee findById(int e) { // TODO Auto-generated method
 * stub
 * 
 * Optional<Employee> op=dao.findById(e);
 *  if(op.isPresent()) { 
 * return dao.findById(e).get(); }
 *  else { 
 *  return null; }
 * 
 * }
 * 
 * //@Override
//public Employee save(Employee e) {
	// TODO Auto-generated method stub
	//return dao.save(e);
//}
 * 
 * @Override 
 * public List<Employee> findALL() { // TODO Auto-generated method
 * stub 
 * return dao.findAll(); }
 * 
 * @Override 
 * public Employee update(Employee e) { // TODO Auto-generated method
 * stub 
 * return dao.save(e); }
 * 
 * @Override 
 * public String deleteById(Employee e) { // TODO Auto-generated
 * method stub\ 
 * try { 
 * dao.deleteById(e.getEmpid()); 
 * return "Employee ID :"+e.getEmpid() + " Deleted Successfully"; 
 * }
 * catch(Exception ex) { 
 * return "Failed."; 
 * }
 * 
 */

	
