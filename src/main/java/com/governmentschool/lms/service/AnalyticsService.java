package com.governmentschool.lms.service;

import com.governmentschool.lms.repository.MongoStore;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.bson.Document;

public final class AnalyticsService {

    private final MongoStore store;

    public AnalyticsService(MongoStore store) {
        this.store = store;
    }

    public List<Document> riskSignals() {
        return store.findAll("risk_signals");
    }

    public Document overview() {
        long learners = store.findByField("users", "role", "STUDENT").size();
        long teachers = store.findByField("users", "role", "TEACHER").size();
        long atRisk = store.findAll("risk_signals").size();
        long assessments = store.count("assessments");
        long submissions = store.count("assessment_submissions");
        return new Document("learners", learners)
                .append("teachers", teachers)
                .append("atRiskLearners", atRisk)
                .append("assessments", assessments)
                .append("submissions", submissions);
    }

    public Document studentSnapshot(String learnerId) {
        List<Document> submissions = store.findByField("assessment_submissions", "learnerId", learnerId);
        double averageScore = submissions.stream()
                .mapToDouble(submission -> {
                    Number score = (Number) submission.get("score");
                    return score == null ? 0.0 : score.doubleValue();
                })
                .average()
                .orElse(0.0);
        Set<String> completedAssessments = new LinkedHashSet<>();
        for (Document submission : submissions) {
            String assessmentId = submission.getString("assessmentId");
            if (assessmentId != null) {
                completedAssessments.add(assessmentId);
            }
        }
        long totalAssessments = Math.max(1, store.count("assessments"));
        double completionPercent = Math.min(100.0, (completedAssessments.size() * 100.0) / totalAssessments);
        boolean atRisk = averageScore < 50.0 || !store.findByField("risk_signals", "learnerId", learnerId).isEmpty();
        return new Document("learnerId", learnerId)
                .append("averageScore", round(averageScore))
                .append("completionPercent", round(completionPercent))
                .append("atRisk", atRisk);
    }

    private static double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
