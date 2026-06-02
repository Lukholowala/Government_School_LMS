package com.governmentschool.lms.analytics;

import java.time.LocalDate;

public record PerformanceSnapshot(String learnerId, double averageScore, boolean atRisk, LocalDate generatedOn) {
}

