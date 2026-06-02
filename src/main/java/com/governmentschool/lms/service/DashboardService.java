package com.governmentschool.lms.service;

import com.governmentschool.lms.repository.MongoStore;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.bson.Document;

public final class DashboardService {

    private final MongoStore store;

    public DashboardService(MongoStore store) {
        this.store = store;
    }

    public Document studentDashboard(String learnerId) {
        Document learner = store.findById("users", learnerId).orElse(new Document("id", learnerId).append("displayName", "Unknown learner"));
        List<Document> paths = store.findByField("learning_paths", "learnerId", learnerId);
        List<Document> assessments = store.findByField("assessments", "grade", learner.getString("grade"));
        List<Document> upcomingAssessments = assessments.stream().filter(assessment -> !assessment.containsKey("completed")).toList();
        List<Document> alerts = store.findByField("notifications", "recipientId", learnerId);
        List<Document> risks = store.findByField("risk_signals", "learnerId", learnerId);
        List<Document> subjects = store.findAll("subjects");
        List<Document> atps = store.findByField("annual_plans", "grade", learner.getString("grade"));
        List<Document> officialResources = store.findByField("resources", "offlineFriendly", true);
        String preferredSubject = learner.getString("preferredSubject");
        List<Document> offlinePackages = preferredSubject == null || preferredSubject.isBlank()
                ? store.findAll("offline_packages")
                : store.findByField("offline_packages", "subjectCode", preferredSubject);
        Document snapshot = new AnalyticsService(store).studentSnapshot(learnerId);

        List<Document> learningPathSummaries = new ArrayList<>();
        for (Document path : paths) {
            List<String> unitIds = path.getList("unitIds", String.class);
            List<String> completedUnitIds = path.getList("completedUnitIds", String.class, List.of());
            List<Document> units = new ArrayList<>();
            for (String unitId : unitIds) {
                store.findById("learning_units", unitId).ifPresent(units::add);
            }
            double progress = unitIds.isEmpty() ? 0.0 : (completedUnitIds.size() * 100.0) / unitIds.size();
            List<Document> nextUnits = units.stream()
                    .filter(unit -> !completedUnitIds.contains(unit.getString("id")))
                    .toList();
            learningPathSummaries.add(new Document("pathId", path.getString("id"))
                    .append("subjectCode", path.getString("subjectCode"))
                    .append("progressPercent", Math.round(progress * 100.0) / 100.0)
                    .append("remainingUnits", nextUnits)
                    .append("masteryBased", path.getBoolean("masteryBased", false))
            );
        }

        return new Document("learnerId", learnerId)
                .append("displayName", learner.getString("displayName"))
                .append("grade", learner.getString("grade"))
                .append("language", learner.getString("language"))
                .append("schoolId", learner.getString("schoolId"))
                .append("subjects", subjects)
                .append("learningPaths", learningPathSummaries)
                .append("upcomingAssessments", upcomingAssessments)
                .append("assessmentHistory", store.findByField("assessment_submissions", "learnerId", learnerId))
                .append("alerts", alerts)
                .append("riskSignals", risks)
                .append("annualTeachingPlans", atps)
                .append("officialResources", officialResources)
                .append("offlinePackages", offlinePackages)
                .append("completionPercent", snapshot.getDouble("completionPercent"))
                .append("averageScore", snapshot.getDouble("averageScore"))
                .append("atRisk", snapshot.getBoolean("atRisk"));
    }

    public Document teacherDashboard(String teacherId) {
        List<Document> classes = store.findByField("classrooms", "teacherId", teacherId);
        List<Document> assessments = store.findAll("assessments");
        List<Document> risks = store.findAll("risk_signals");
        List<Document> learners = store.findByField("users", "role", "STUDENT");
        Map<String, Long> riskByLearner = risks.stream()
                .collect(Collectors.groupingBy(signal -> signal.getString("learnerId"), Collectors.counting()));
        List<Document> riskSummary = riskByLearner.entrySet().stream()
                .map(entry -> new Document("learnerId", entry.getKey()).append("riskCount", entry.getValue()))
                .toList();
        return new Document("teacherId", teacherId)
                .append("classes", classes)
                .append("learners", learners)
                .append("assessmentsDue", assessments)
                .append("riskSignals", risks)
                .append("atRiskLearners", riskSummary);
    }

    public Document parentDashboard(String parentId, String learnerId) {
        List<Document> alerts = store.findByField("notifications", "recipientId", parentId);
        List<Document> learnerAlerts = store.findByField("notifications", "recipientId", learnerId);
        Document learner = store.findById("users", learnerId).orElse(new Document("id", learnerId).append("displayName", "Unknown learner"));
        Document snapshot = new AnalyticsService(store).studentSnapshot(learnerId);
        return new Document("parentId", parentId)
                .append("learnerId", learnerId)
                .append("learnerName", learner.getString("displayName"))
                .append("grade", learner.getString("grade"))
                .append("alerts", alerts)
                .append("learnerAlerts", learnerAlerts)
                .append("learnerSnapshot", snapshot);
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

