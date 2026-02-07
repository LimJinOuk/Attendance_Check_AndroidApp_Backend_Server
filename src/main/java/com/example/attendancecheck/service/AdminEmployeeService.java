package com.example.attendancecheck.service;

import com.example.attendancecheck.dto.EmployeeDto;
import com.example.attendancecheck.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminEmployeeService {
    private final EmployeeRepository employeeRepository;

    public AdminEmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Transactional
    public List<EmployeeDto> getEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(e -> new EmployeeDto(e.getId(), e.getEmployee()))
                .toList();
    }
}
