package com.example.attendancecheck.repository;

import com.example.attendancecheck.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    Optional<Employee> findByEmployee(String employee);
    boolean existsByEmployee(String employee);
    Optional<Employee> findBySerial(String serial);

}
