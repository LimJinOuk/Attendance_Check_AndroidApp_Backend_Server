package com.example.attendancecheck.repository;

import com.example.attendancecheck.entity.AttendanceLog;
import com.example.attendancecheck.entity.AttendanceLogId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AttendanceLogRepositoryAdmin extends JpaRepository<AttendanceLog, AttendanceLogId> {

    // ✅ 특정 직원의 모든 출퇴근 기록 (최근 출근순)
    List<AttendanceLog> findByEmployee_IdOrderByAttendanceLogId_CheckInDesc(Integer employeeId);
}