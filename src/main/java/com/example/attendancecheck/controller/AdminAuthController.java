package com.example.attendancecheck.controller;

import com.example.attendancecheck.dto.AdminAuthRes;
import com.example.attendancecheck.dto.CardReq;
import com.example.attendancecheck.service.AdminAuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminAuthController {

    private final AdminAuthService adminAuthService;

    public AdminAuthController(AdminAuthService adminAuthService) {
        this.adminAuthService = adminAuthService;
    }

    @PostMapping("/auth")
    public ResponseEntity<AdminAuthRes> auth(@RequestBody CardReq req) {
        boolean ok = adminAuthService.isAdminCard(req.getCardSerial());
        if (ok) {
            return ResponseEntity.ok(new AdminAuthRes(true, "관리자 인증 성공"));
        }
        return ResponseEntity.status(401).body(new AdminAuthRes(false, "관리자 카드가 아닙니다"));
    }
}
