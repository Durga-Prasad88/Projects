package com.giet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.giet.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}

