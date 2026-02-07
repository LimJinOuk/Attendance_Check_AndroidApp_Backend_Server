package com.example.attendancecheck.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "attendance_log")
public class AttendanceLog {

    @EmbeddedId
    private AttendanceLogId attendanceLogId;

    /**
     * ✅ AttendanceLogId.employeeId 를 Employee.id와 매핑
     * - AttendanceLogId에 있는 필드명이 employeeId 라면 MapsId("employeeId")
     * - 만약 AttendanceLogId 필드명이 id 라면 MapsId("id") 로 바꿔야 함
     */
    @MapsId("employeeId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id", nullable = false)
    private Employee employee;

    @Column(name = "check_out")
    private LocalDateTime checkOut;

    /**
     * ✅ 출근 로그 생성용 생성자
     * - checkIn은 EmbeddedId에 들어가므로 AttendanceLogId를 생성해서 넣는다.
     */
    public AttendanceLog(Employee employee, LocalDateTime checkIn) {
        this.employee = employee;
        this.attendanceLogId = new AttendanceLogId(employee.getId(), checkIn);
        this.checkOut = null;
    }

    /** 편의 메서드: checkIn 조회 */
    public LocalDateTime getCheckIn() {
        return attendanceLogId != null ? attendanceLogId.getCheckIn() : null;
    }

    /** 편의 메서드: checkIn 변경(복합키 변경이므로 주의해서 사용) */
    public void setCheckIn(LocalDateTime checkIn) {
        if (this.attendanceLogId == null) {
            this.attendanceLogId = new AttendanceLogId();
        }
        this.attendanceLogId.setEmployeeId(this.employee != null ? this.employee.getId() : this.attendanceLogId.getEmployeeId());
        this.attendanceLogId.setCheckIn(checkIn);
    }

    /** 편의 메서드: employee 세팅 시 EmbeddedId employeeId도 같이 맞춤 */
    public void setEmployee(Employee employee) {
        this.employee = employee;
        if (this.attendanceLogId == null) {
            this.attendanceLogId = new AttendanceLogId();
        }
        if (employee != null) {
            this.attendanceLogId.setEmployeeId(employee.getId());
        }
    }
}
