package com.example.attendancecheck.controller;

import com.example.attendancecheck.dto.EmployeeAttendanceLogDto;
import com.example.attendancecheck.dto.EmployeeDto;
import com.example.attendancecheck.service.AdminAttendanceLogService;
import com.example.attendancecheck.service.AdminEmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminEmployeeService adminEmployeeService;
    private final AdminAttendanceLogService adminAttendanceLogService;


    // 1) 직원 목록
    @GetMapping("/employees")
    public ResponseEntity<List<EmployeeDto>> employees() {
        return ResponseEntity.ok(adminEmployeeService.getEmployees());
    }

    // 2) 특정 직원 출퇴근 기록 전체
    @GetMapping("/employees/{employeeId}/attendance-logs")
    public ResponseEntity<List<EmployeeAttendanceLogDto>> employeeLogs(@PathVariable Integer employeeId) {
        return ResponseEntity.ok(adminAttendanceLogService.getEmployeeLogs(employeeId));
    }
}
