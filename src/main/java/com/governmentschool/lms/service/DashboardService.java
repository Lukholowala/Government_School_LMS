package com.governmentschool.lms.service;

import com.governmentschool.lms.repository.MongoStore;
import java.util.List;
import org.bson.Document;

public final class DashboardService {

    private final MongoStore store;

    public DashboardService(MongoStore store) {
        this.store = store;
    }

    public Document studentDashboard(String learnerId) {
        Document learner = store.findById("users", learnerId).orElse(new Document("id", learnerId).append("displayName", "Unknown learner"));
        List<Document> subjects = store.findAll("subjects");
        List<Document> units = store.findByField("learning_paths", "learnerId", learnerId);
        List<Document> assessments = store.findAll("assessments");
        List<Document> alerts = store.findByField("notifications", "recipientId", learnerId);
        List<Document> risks = store.findByField("risk_signals", "learnerId", learnerId);
        Document snapshot = new AnalyticsService(store).studentSnapshot(learnerId);

        return new Document("learnerId", learnerId)
                .append("displayName", learner.getString("displayName"))
                .append("language", learner.getString("language"))
                .append("subjects", subjects)
                .append("learningPaths", units)
                .append("upcomingAssessments", assessments)
                .append("alerts", alerts)
                .append("riskSignals", risks)
                .append("completionPercent", snapshot.getDouble("completionPercent"))
                .append("averageScore", snapshot.getDouble("averageScore"))
                .append("atRisk", snapshot.getBoolean("atRisk"));
    }

    public Document teacherDashboard(String teacherId) {
        List<Document> classes = store.findByField("classrooms", "teacherId", teacherId);
        List<Document> assessments = store.findAll("assessments");
        List<Document> risks = store.findAll("risk_signals");
        return new Document("teacherId", teacherId)
                .append("classes", classes)
                .append("assessmentsDue", assessments)
                .append("atRiskLearners", risks);
    }

    public Document parentDashboard(String parentId, String learnerId) {
        List<Document> alerts = store.findByField("notifications", "recipientId", parentId);
        List<Document> learnerAlerts = store.findByField("notifications", "recipientId", learnerId);
        return new Document("parentId", parentId)
                .append("learnerId", learnerId)
                .append("alerts", alerts)
                .append("learnerAlerts", learnerAlerts);
    }

    public Document adminOverview() {
        return new Document("totalLearners", store.findByField("users", "role", "STUDENT").size())
                .append("totalTeachers", store.findByField("users", "role", "TEACHER").size())
                .append("curriculumSubjects", store.count("subjects"))
                .append("assessments", store.count("assessments"))
                .append("riskSignals", store.count("risk_signals"))
                .append("unreadNotifications", store.findByField("notifications", "read", false).size())
                .append("remediationPlans", store.count("remediation_plans"));
    }
}

