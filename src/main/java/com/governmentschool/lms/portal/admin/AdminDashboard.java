package com.governmentschool.lms.portal.admin;

import java.util.List;

public record AdminDashboard(
        String adminId,
        List<String> complianceItems,
        List<String> systemAlerts
) {
}

