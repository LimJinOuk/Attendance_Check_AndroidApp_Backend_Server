package com.example.attendancecheck.dto;

import java.time.LocalDateTime;

public record EmployeeAttendanceLogDto(
        LocalDateTime checkIn,
        LocalDateTime checkOut
) {}
