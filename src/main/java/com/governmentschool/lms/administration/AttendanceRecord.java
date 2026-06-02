package com.governmentschool.lms.administration;

import java.time.LocalDate;

public record AttendanceRecord(String learnerId, LocalDate date, boolean present) {
}

