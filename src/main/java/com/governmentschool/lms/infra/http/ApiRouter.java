package com.governmentschool.lms.infra.http;

import com.governmentschool.lms.config.AppConfig;
import com.governmentschool.lms.service.AdminService;
import com.governmentschool.lms.service.AnalyticsService;
import com.governmentschool.lms.service.AssessmentService;
import com.governmentschool.lms.service.CurriculumService;
import com.governmentschool.lms.service.DashboardService;
import com.governmentschool.lms.service.IdentityService;
import com.governmentschool.lms.service.LearningService;
import com.governmentschool.lms.service.SupportService;
import com.governmentschool.lms.web.Json;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.util.List;
import org.bson.Document;

public final class ApiRouter {

    private final AppConfig config;
    private final CurriculumService curriculumService;
    private final LearningService learningService;
    private final AssessmentService assessmentService;
    private final AnalyticsService analyticsService;
    private final SupportService supportService;
    private final DashboardService dashboardService;
    private final AdminService adminService;
    private final IdentityService identityService;

    public ApiRouter(
            AppConfig config,
            CurriculumService curriculumService,
            LearningService learningService,
            AssessmentService assessmentService,
            AnalyticsService analyticsService,
            SupportService supportService,
            DashboardService dashboardService,
            AdminService adminService,
            IdentityService identityService
    ) {
        this.config = config;
        this.curriculumService = curriculumService;
        this.learningService = learningService;
        this.assessmentService = assessmentService;
        this.analyticsService = analyticsService;
        this.supportService = supportService;
        this.dashboardService = dashboardService;
        this.adminService = adminService;
        this.identityService = identityService;
    }

    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod().toUpperCase();
        String path = normalize(exchange.getRequestURI().getPath());

        if (path.equals("/api/health")) {
            Json.write(exchange, 200, new Document("status", "ok").append("service", "schools-lms").append("frontendOrigin", config.frontendOrigin()));
            return;
        }

        if (path.equals("/api/bootstrap")) {
            Json.write(exchange, 200, new Document("message", "Seed data is already loaded").append("frontendOrigin", config.frontendOrigin()));
            return;
        }

        if (path.equals("/api/curriculum/subjects")) {
            String grade = queryParam(exchange, "grade", null);
            Json.write(exchange, 200, wrap("items", curriculumService.subjects(grade)));
            return;
        }
        if (path.equals("/api/curriculum/resources")) {
            String subjectCode = queryParam(exchange, "subjectCode", null);
            Json.write(exchange, 200, wrap("items", curriculumService.resources(subjectCode)));
            return;
        }
        if (path.equals("/api/curriculum/atps")) {
            String grade = queryParam(exchange, "grade", null);
            Json.write(exchange, 200, wrap("items", curriculumService.annualTeachingPlans(grade)));
            return;
        }
        if (path.equals("/api/curriculum/units")) {
            String subjectCode = queryParam(exchange, "subjectCode", null);
            Json.write(exchange, 200, wrap("items", curriculumService.learningUnits(subjectCode)));
            return;
        }
        if (path.equals("/api/curriculum/offline-packages")) {
            Json.write(exchange, 200, wrap("items", curriculumService.offlinePackages()));
            return;
        }

        if (path.equals("/api/learning/paths")) {
            Json.write(exchange, 200, wrap("items", learningService.learningPaths()));
            return;
        }
        if (path.startsWith("/api/students/") && path.endsWith("/learning-paths")) {
            Json.write(exchange, 200, wrap("items", learningService.pathsForLearner(segment(path, 2))));
            return;
        }
        if (path.startsWith("/api/students/") && path.endsWith("/assessments")) {
            Json.write(exchange, 200, wrap("items", assessmentService.assessmentsForLearner(segment(path, 2))));
            return;
        }
        if (path.startsWith("/api/students/") && path.endsWith("/submissions")) {
            Json.write(exchange, 200, wrap("items", assessmentService.submissionsForLearner(segment(path, 2))));
            return;
        }

        if (path.equals("/api/assessments")) {
            Json.write(exchange, 200, wrap("items", assessmentService.assessments()));
            return;
        }
        if (path.startsWith("/api/assessments/") && path.endsWith("/submissions")) {
            String assessmentId = segment(path, 3);
            if ("GET".equals(method)) {
                Json.write(exchange, 200, wrap("items", assessmentService.submissionsForAssessment(assessmentId)));
                return;
            }
            if ("POST".equals(method)) {
                Document payload = Json.readDocument(exchange);
                Json.write(exchange, 201, assessmentService.submitAssessment(assessmentId, payload));
                return;
            }
        }

        if (path.equals("/api/analytics/risk-signals")) {
            Json.write(exchange, 200, wrap("items", analyticsService.riskSignals()));
            return;
        }
        if (path.equals("/api/analytics/overview")) {
            Json.write(exchange, 200, analyticsService.overview());
            return;
        }
        if (path.startsWith("/api/analytics/students/") && path.endsWith("/snapshot")) {
            Json.write(exchange, 200, analyticsService.studentSnapshot(segment(path, 3)));
            return;
        }

        if (path.equals("/api/support/remediation")) {
            if ("GET".equals(method)) {
                Json.write(exchange, 200, wrap("items", supportService.remediationPlans()));
                return;
            }
            if ("POST".equals(method)) {
                Json.write(exchange, 201, supportService.createRemediationPlan(Json.readDocument(exchange)));
                return;
            }
        }

        if (path.equals("/api/admin/overview")) {
            Json.write(exchange, 200, adminService.overview());
            return;
        }

        if (path.startsWith("/api/students/") && path.endsWith("/dashboard")) {
            Json.write(exchange, 200, dashboardService.studentDashboard(segment(path, 3)));
            return;
        }
        if (path.startsWith("/api/teachers/") && path.endsWith("/dashboard")) {
            Json.write(exchange, 200, dashboardService.teacherDashboard(segment(path, 3)));
            return;
        }
        if (path.startsWith("/api/parents/") && path.endsWith("/dashboard")) {
            String parentId = segment(path, 3);
            String learnerId = queryParam(exchange, "learnerId", "stu-1001");
            Json.write(exchange, 200, dashboardService.parentDashboard(parentId, learnerId));
            return;
        }
        if (path.equals("/api/users")) {
            Json.write(exchange, 200, wrap("items", identityService.users()));
            return;
        }

        Json.write(exchange, 404, new Document("error", "Route not found").append("path", path));
    }

    private static Document wrap(String key, List<Document> items) {
        return new Document(key, items).append("count", items.size());
    }

    private static String normalize(String path) {
        if (path == null || path.isBlank()) {
            return "/api";
        }
        return path.endsWith("/") && path.length() > 1 ? path.substring(0, path.length() - 1) : path;
    }

    private static String segment(String path, int index) {
        String[] parts = path.split("/");
        if (index >= 0 && index < parts.length) {
            return parts[index];
        }
        return "";
    }

    private static String queryParam(HttpExchange exchange, String key, String defaultValue) {
        String query = exchange.getRequestURI().getQuery();
        if (query == null || query.isBlank()) {
            return defaultValue;
        }
        String[] pairs = query.split("&");
        for (String pair : pairs) {
            String[] entry = pair.split("=", 2);
            if (entry.length == 2 && entry[0].equals(key)) {
                return entry[1];
            }
        }
        return defaultValue;
    }
}
