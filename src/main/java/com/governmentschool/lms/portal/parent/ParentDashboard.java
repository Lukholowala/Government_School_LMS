package com.governmentschool.lms.portal.parent;

import java.util.List;

public record ParentDashboard(
        String parentId,
        List<String> childIds,
        List<String> alerts
) {
}

