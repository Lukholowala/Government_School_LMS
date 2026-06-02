package com.governmentschool.lms.reporting;

public interface ReportService {

    byte[] generate(String reportType, String scopeId);
}

