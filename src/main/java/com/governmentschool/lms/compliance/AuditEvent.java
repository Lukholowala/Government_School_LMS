package com.governmentschool.lms.compliance;

import java.time.Instant;

public record AuditEvent(String actorId, String action, Instant occurredAt) {
}

