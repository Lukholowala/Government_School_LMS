package com.governmentschool.lms.assessment;

import java.time.LocalDate;

public record Assessment(String id, String title, String subjectCode, String assessmentType, LocalDate dueDate) {
}

