package com.example.attendancecheck.dto;

public class AdminAuthRes {
    private boolean ok;
    private String message;

    public AdminAuthRes(boolean ok, String message) {
        this.ok = ok;
        this.message = message;
    }

    public boolean isOk() { return ok; }
    public String getMessage() { return message; }
}
