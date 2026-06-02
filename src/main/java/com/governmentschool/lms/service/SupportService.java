package com.governmentschool.lms.service;

import com.governmentschool.lms.infra.mongo.Docs;
import com.governmentschool.lms.repository.MongoStore;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.bson.Document;

public final class SupportService {

    private final MongoStore store;

    public SupportService(MongoStore store) {
        this.store = store;
    }

    public List<Document> remediationPlans() {
        return store.findAll("remediation_plans");
    }

    public Document createRemediationPlan(Document payload) {
        Document plan = Docs.doc(
                "id", "rem-" + UUID.randomUUID(),
                "learnerId", payload.getString("learnerId"),
                "subjectCode", payload.getString("subjectCode"),
                "gapDescription", payload.getString("gapDescription"),
                "interventionType", payload.getString("interventionType"),
                "ownerId", payload.getString("ownerId"),
                "status", payload.getString("status") == null ? "active" : payload.getString("status"),
                "createdAt", Instant.now().toString()
        );
        store.insert("remediation_plans", plan);
        return plan;
    }
}

