package com.governmentschool.lms.attendance;

import java.time.LocalDate;

public record AttendanceRecord(String studentId, LocalDate date, boolean present) {
}

