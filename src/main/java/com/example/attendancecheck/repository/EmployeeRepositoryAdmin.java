package com.example.attendancecheck.repository;

import com.example.attendancecheck.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepositoryAdmin extends JpaRepository<Employee, Integer> {
}
