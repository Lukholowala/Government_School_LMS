package com.governmentschool.lms.service;

import com.governmentschool.lms.infra.mongo.Docs;
import com.governmentschool.lms.repository.MongoStore;
import com.mongodb.client.model.Filters;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.bson.Document;

public final class AssessmentService {

    private final MongoStore store;

    public AssessmentService(MongoStore store) {
        this.store = store;
    }

    public List<Document> assessments() {
        return store.findAll("assessments");
    }

    public List<Document> assessmentsForLearner(String learnerId) {
        Document learner = store.findById("users", learnerId).orElse(new Document());
        String grade = learner.getString("grade");
        if (grade == null || grade.isBlank()) {
            return assessments();
        }
        return store.find("assessments", Filters.eq("grade", grade));
    }

    public List<Document> submissionsForLearner(String learnerId) {
        return store.findByField("assessment_submissions", "learnerId", learnerId);
    }

    public List<Document> submissionsForAssessment(String assessmentId) {
        return store.findByField("assessment_submissions", "assessmentId", assessmentId);
    }

    public Document submitAssessment(String assessmentId, Document payload) {
        String submissionId = "sub-" + UUID.randomUUID();
        Number scoreNumber = (Number) payload.get("score");
        double score = scoreNumber == null ? 0.0 : scoreNumber.doubleValue();
        String feedback = payload.getString("feedback");
        String learnerId = payload.getString("learnerId");
        Document submission = Docs.doc(
                "id", submissionId,
                "assessmentId", assessmentId,
                "learnerId", learnerId,
                "submittedAt", Instant.now().toString(),
                "score", score,
                "feedback", feedback == null ? "" : feedback,
                "status", "submitted"
        );
        store.insert("assessment_submissions", submission);

        if (score < 50) {
            store.insert("risk_signals", Docs.doc(
                    "id", "risk-" + UUID.randomUUID(),
                    "learnerId", learnerId,
                    "subjectCode", payload.getString("subjectCode"),
                    "reason", "Low assessment score",
                    "severity", 0.85,
                    "generatedAt", Instant.now().toString()
            ));
        }

        return submission;
    }
}
