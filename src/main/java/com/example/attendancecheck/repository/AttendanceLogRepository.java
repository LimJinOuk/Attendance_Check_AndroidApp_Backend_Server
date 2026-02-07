package com.example.attendancecheck.repository;

import com.example.attendancecheck.entity.AttendanceLog;
import com.example.attendancecheck.entity.AttendanceLogId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceLogRepository extends JpaRepository<AttendanceLog, AttendanceLogId> {

    // ✅ 특정 직원의 최신 기록 1개(퇴근 여부 상관없이)
    Optional<AttendanceLog> findTopByEmployee_IdOrderByAttendanceLogId_CheckInDesc(Integer id);

    // ✅ 기간 조회 (직원별)
    List<AttendanceLog> findByEmployee_IdAndAttendanceLogId_CheckInBetween(
            Integer id,
            LocalDateTime from,
            LocalDateTime to
    );
    // 가장 최근 미퇴근 로그 1개

    Optional<AttendanceLog> findTopByEmployee_IdAndCheckOutIsNullOrderByAttendanceLogId_CheckInDesc(Integer employeeId);
}