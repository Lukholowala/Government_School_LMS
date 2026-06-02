package com.governmentschool.lms.portal.teacher;

import java.util.List;

public record TeacherDashboard(
        String teacherId,
        List<String> classIds,
        List<String> assessmentsDue,
        List<String> atRiskLearners
) {
}

