package com.example.attendancecheck.service;


import com.example.attendancecheck.dto.CheckInDto;
import com.example.attendancecheck.dto.CheckOutDto;
import com.example.attendancecheck.entity.AttendanceLog;
import com.example.attendancecheck.entity.AttendanceLogId;
import com.example.attendancecheck.entity.Employee;
import com.example.attendancecheck.repository.AttendanceLogRepository;
import com.example.attendancecheck.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Transactional
public class AttendanceService {

    private final EmployeeRepository employeeRepository;
    private final AttendanceLogRepository attendanceLogRepository;

    public AttendanceService(EmployeeRepository employeeRepository,
                             AttendanceLogRepository attendanceLogRepository) {
        this.employeeRepository = employeeRepository;
        this.attendanceLogRepository = attendanceLogRepository;
    }

    public void checkInBySerial(String serial) {
        String s = normalize(serial);

        Employee emp = employeeRepository.findBySerial(s)
                .orElseThrow(() -> new IllegalArgumentException("등록되지 않은 카드 시리얼입니다."));

        // ✅ 정책 1: 퇴근 안 찍고 또 출근하려는 경우 막기
        attendanceLogRepository
                .findTopByEmployee_IdAndCheckOutIsNullOrderByAttendanceLogId_CheckInDesc(emp.getId())
                .ifPresent(open -> {
                    throw new IllegalStateException("이미 출근 상태입니다(미퇴근 기록 존재).");
                });

        // ✅ (선택) 정책 2: 하루 1회 출근만 허용하려면 아래 체크 추가
        // LocalDateTime now = LocalDateTime.now();
        // LocalDateTime start = now.toLocalDate().atStartOfDay();
        // LocalDateTime end = start.plusDays(1);
        // if (attendanceLogRepository.existsByEmployeeIdAndCheckInBetween(emp.getId(), start, end)) {
        //     throw new IllegalStateException("오늘 이미 출근 기록이 있습니다.");
        // }

        AttendanceLog log = new AttendanceLog(emp, LocalDateTime.now());
        attendanceLogRepository.save(log);
    }

    public void checkOutBySerial(String serial) {
        String s = normalize(serial);

        Employee emp = employeeRepository.findBySerial(s)
                .orElseThrow(() -> new IllegalArgumentException("등록되지 않은 카드 시리얼입니다."));

        AttendanceLog open = attendanceLogRepository
                .findTopByEmployee_IdAndCheckOutIsNullOrderByAttendanceLogId_CheckInDesc(emp.getId())
                .orElseThrow(() -> new IllegalStateException("출근 기록이 없어서 퇴근 처리할 수 없습니다."));

        open.setCheckOut(LocalDateTime.now());
        // @Transactional이라 save 없이도 반영됨(명시하고 싶으면 save)
        // attendanceLogRepository.save(open);
    }

    private String normalize(String serial) {
        if (serial == null) return "";
        // NFC 리더가 개행/탭 붙이는 경우 대비
        return serial.replace("\r", "")
                .replace("\n", "")
                .replace("\t", "")
                .trim();
    }
}

