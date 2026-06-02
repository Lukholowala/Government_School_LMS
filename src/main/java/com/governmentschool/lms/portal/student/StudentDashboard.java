package com.governmentschool.lms.portal.student;

import java.util.List;

public record StudentDashboard(
        String studentId,
        List<String> enrolledSubjects,
        List<String> alerts,
        double completionPercent
) {
}

