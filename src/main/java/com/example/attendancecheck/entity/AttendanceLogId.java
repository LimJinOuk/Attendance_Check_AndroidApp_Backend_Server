package com.example.attendancecheck.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Objects;

import java.io.Serializable;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class AttendanceLogId implements Serializable {

    @Column(name = "id", nullable = false)
    private Integer employeeId;

    @Column(name = "check_in", nullable = false)
    private LocalDateTime checkIn;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AttendanceLogId that)) return false;
        return Objects.equals(employeeId, that.employeeId)
                && Objects.equals(checkIn, that.checkIn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId, checkIn);
    }
}
