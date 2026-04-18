package com.divya.request;

public class EmployeeRequest {

	
	private int empid;
	
	
	private String empname;

	
	private String empsalary;
	
	public EmployeeRequest(int empid, String empname, String empadress) {
		//super();
		this.empid = empid;
		this.empname = empname;
		this.empsalary = empadress;
	}




	
	public int getEmpid() {
		return empid;
	}

	public void setEmpid(int empid) {
		this.empid = empid;
	}

	public String getEmpname() {
		return empname;
	}

	public void setEmpname(String empname) {
		this.empname = empname;
	}

	public String getEmpsalary() {
		return empsalary;
	}

	public void setEmpsalary(String empsalary) {
		this.empsalary = empsalary;
	}

	
	
	//private  Department department;
	


	public EmployeeRequest() {
		
		// TODO Auto-generated constructor stub
	}

	
}

