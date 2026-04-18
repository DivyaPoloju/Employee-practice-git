package com.divya.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository<Empolyee> extends JpaRepository<Empolyee, Integer> {

}
