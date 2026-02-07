package com.example.attendancecheck.service;

import com.example.attendancecheck.dto.EmployeeAttendanceLogDto;
import com.example.attendancecheck.repository.AttendanceLogRepositoryAdmin;
import com.example.attendancecheck.repository.EmployeeRepositoryAdmin;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminAttendanceLogService {

    private final EmployeeRepositoryAdmin employeeRepository;
    private final AttendanceLogRepositoryAdmin attendanceLogRepository;

    @Transactional
    public List<EmployeeAttendanceLogDto> getEmployeeLogs(int employeeId) {
        // 직원 존재 확인
        employeeRepository.findById(employeeId)
                .orElseThrow(() -> new IllegalArgumentException("직원이 존재하지 않습니다. id=" + employeeId));

        return attendanceLogRepository.findByEmployee_IdOrderByAttendanceLogId_CheckInDesc(employeeId)
                .stream()
                .map(log -> new EmployeeAttendanceLogDto(
                        log.getAttendanceLogId().getCheckIn(),
                        log.getCheckOut()
                ))
                .toList();
    }
}
