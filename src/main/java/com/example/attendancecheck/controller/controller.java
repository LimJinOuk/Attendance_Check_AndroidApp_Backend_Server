package com.example.attendancecheck.controller;

import com.example.attendancecheck.dto.CardReq;
import com.example.attendancecheck.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class controller {

    private final AttendanceService attendanceService;

    @PostMapping("/Check_in")
    public ResponseEntity<?> checkIn(@RequestBody CardReq req) {
        attendanceService.checkInBySerial(req.getCardSerial());
        return ResponseEntity.ok(Map.of("ok", true, "message", "출근 처리 완료"));
    }

    @PostMapping("/Check_out")
    public ResponseEntity<?> checkOut(@RequestBody CardReq req) {
        attendanceService.checkOutBySerial(req.getCardSerial());
        return ResponseEntity.ok(Map.of("ok", true, "message", "퇴근 처리 완료"));
    }
}
