package com.example.attendancecheck.service;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AdminAuthService {

    @Value("${attendance.admin-card-serial}")
    private String adminCardSerial;

    public boolean isAdminCard(String cardSerial) {
        if (cardSerial == null) return false;
        return adminCardSerial.equals(cardSerial.trim());
    }
}
