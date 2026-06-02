package com.governmentschool.lms;

import com.governmentschool.lms.config.AppConfig;
import com.governmentschool.lms.infra.http.ApiRouter;
import com.governmentschool.lms.infra.http.ApiServer;
import com.governmentschool.lms.infra.mongo.MongoConnectionFactory;
import com.governmentschool.lms.repository.MongoStore;
import com.governmentschool.lms.service.AdminService;
import com.governmentschool.lms.service.AnalyticsService;
import com.governmentschool.lms.service.AssessmentService;
import com.governmentschool.lms.service.CurriculumService;
import com.governmentschool.lms.service.DashboardService;
import com.governmentschool.lms.service.IdentityService;
import com.governmentschool.lms.service.LearningService;
import com.governmentschool.lms.service.SeedService;
import com.governmentschool.lms.service.SupportService;

public final class LmsApplication {

    private LmsApplication() {
    }

    public static void main(String[] args) throws Exception {
        AppConfig config = AppConfig.fromEnvironment();
        try (MongoConnectionFactory mongo = new MongoConnectionFactory(config.mongoUri(), config.databaseName())) {
            MongoStore store = new MongoStore(mongo.database());

            SeedService seedService = new SeedService(store);
            seedService.seedIfEmpty();

            CurriculumService curriculumService = new CurriculumService(store);
            LearningService learningService = new LearningService(store);
            AssessmentService assessmentService = new AssessmentService(store);
            AnalyticsService analyticsService = new AnalyticsService(store);
            SupportService supportService = new SupportService(store);
            DashboardService dashboardService = new DashboardService(store);
            AdminService adminService = new AdminService(store);
            IdentityService identityService = new IdentityService(store);

            ApiRouter router = new ApiRouter(
                    config,
                    curriculumService,
                    learningService,
                    assessmentService,
                    analyticsService,
                    supportService,
                    dashboardService,
                    adminService,
                    identityService
            );
            ApiServer server = new ApiServer(config.httpHost(), config.httpPort(), router);
            server.start();

            System.out.println("Schools LMS backend running on http://" + config.httpHost() + ":" + config.httpPort());
            Runtime.getRuntime().addShutdownHook(new Thread(server::stop));

            Thread.currentThread().join();
        }
    }
}
