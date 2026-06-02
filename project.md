# School LMS Project Plan

This document is the execution checklist for finishing the LMS on the current plain-Java stack. Follow the phases in order.

## 0. Product Definition

- [ ] Confirm target users: students, teachers, parents, admin staff, counselors, and content managers.
- [ ] Confirm the initial school scope: grades, subjects, and whether this starts with a pilot school or a full rollout.
- [ ] Confirm the MVP outcome: student access to CAPS content, learner progress tracking, and basic assessments.
- [ ] Confirm non-functional targets: mobile-first, low-data mode, offline support, accessibility, and POPIA compliance.
- [ ] Confirm the launch metric set: login frequency, content completion, assessment completion, at-risk learner flagging, and admin reduction.

## 1. Domain Model and Bounded Contexts

- [ ] Finalize the bounded contexts in `src/main/java/com/governmentschool/lms`.
- [ ] Keep the shared kernel in `shared` small.
- [ ] Define identity and access control in `identity`.
- [ ] Define learner-facing portals in `portal/student`, `portal/parent`, `portal/teacher`, and `portal/admin`.
- [ ] Define CAPS curriculum structures in `curriculum`.
- [ ] Define learning delivery in `learning`.
- [ ] Define assessment and feedback in `assessment`.
- [ ] Define analytics and risk detection in `analytics`.
- [ ] Define alerts and messaging in `communication`.
- [ ] Define remediation and support in `support`.
- [ ] Define DBE and SA-SAMS adapters in `integration`.
- [ ] Define compliance, audit, and accessibility in `compliance`.
- [ ] Define school administration in `administration`.
- [ ] Define reporting contracts in `reporting`.

## 2. Project Foundation

- [ ] Keep the Maven project compiling with Java 17.
- [ ] Keep the backend framework-free and use the JDK HTTP server.
- [ ] Add the MongoDB Java driver and verify connection settings.
- [ ] Keep the React app in `frontend/` and wire its build to the backend API.
- [ ] Decide the local development ports and environment variables for backend and frontend.
- [ ] Add test tooling and a test naming convention.
- [ ] Add environment configuration for local, test, and production.
- [ ] Add logging and audit logging standards.
- [ ] Add code style and formatting rules.

## 3. Identity and Roles

- [ ] Implement authentication.
- [ ] Implement authorization by role and school scope.
- [ ] Define student, teacher, parent, admin, counselor, and content manager permissions.
- [ ] Add account lifecycle flows: create, activate, suspend, reset, and recover.
- [ ] Add profile management for users.
- [ ] Add audit trails for security-sensitive actions.

## 4. Student Experience

- [ ] Build the student dashboard.
- [ ] Add searchable CAPS-aligned curriculum browsing.
- [ ] Add subject, grade, topic, and ATP navigation.
- [ ] Add downloadable offline content packages.
- [ ] Add progress tracking per subject and learning unit.
- [ ] Add learner alerts and next-step recommendations.
- [ ] Add multilingual support for the learner-facing UI.
- [ ] Add low-data mode for slow or expensive connections.
- [ ] Add mobile-first responsive layouts.

## 5. Curriculum and Content

- [ ] Model CAPS subjects, grades, topics, and term plans.
- [ ] Model annual teaching plans and pacing guides.
- [ ] Add official resource links and imported materials.
- [ ] Add modular learning units and subtopics.
- [ ] Add content versioning so resources can be updated safely.
- [ ] Add search and filtering across curriculum content.
- [ ] Add teacher-facing content mapping to ATPs.

## 6. Learning and Mastery

- [ ] Add learning paths by grade and subject.
- [ ] Add remediation paths for weak foundational skills.
- [ ] Add extension paths for advanced learners.
- [ ] Add mastery-based progression rules.
- [ ] Add spaced repetition and revision support.
- [ ] Add retrieval practice exercises.
- [ ] Add interleaved practice where it makes sense by subject.

## 7. Assessment and Feedback

- [ ] Add low-stakes quizzes and practice tests.
- [ ] Add formal assessment records for CASS and exam preparation.
- [ ] Add automatic marking where possible.
- [ ] Add instant learner feedback after practice submissions.
- [ ] Add teacher moderation for manual assessments.
- [ ] Add rubrics for projects, orals, and practical work.
- [ ] Add NSC-style mock exams and past paper practice.
- [ ] Add assessment history and markbook views.

## 8. Teacher Tools

- [ ] Add lesson planning aligned to ATPs.
- [ ] Add classroom and section management.
- [ ] Add bulk capture for assessment marks.
- [ ] Add attendance capture.
- [ ] Add differentiated assignments by learner level.
- [ ] Add resource sharing between teachers.
- [ ] Add teacher dashboards for workload and learner risk.

## 9. Parent and Admin Tools

- [ ] Add parent alerts for missed work, attendance issues, and performance drops.
- [ ] Add parent views for progress and communication.
- [ ] Add admin dashboards for school-wide status.
- [ ] Add compliance reporting for DBE and Umalusi needs.
- [ ] Add resource allocation and class administration tools.
- [ ] Add fee and attendance administration if the scope includes them.

## 10. Analytics and Intervention

- [ ] Define at-risk learner signals.
- [ ] Build performance snapshots per learner, class, subject, and grade.
- [ ] Add trend analysis over time.
- [ ] Add early warning rules.
- [ ] Add intervention recommendations for teachers and support staff.
- [ ] Add school-wide performance dashboards.
- [ ] Add exportable reports for management review.

## 11. Notifications and Communication

- [ ] Add in-app notifications.
- [ ] Add email or SMS integration if required.
- [ ] Add event-driven alerts for assessments, attendance, and risk signals.
- [ ] Add parent communication workflows.
- [ ] Add configurable notification preferences.

## 12. Support and Intervention

- [ ] Add remediation plans for struggling learners.
- [ ] Add tutoring or support session tracking.
- [ ] Add career guidance and subject-choice support if in scope.
- [ ] Add learner support escalation workflows.
- [ ] Add counselor visibility into support cases.

## 13. Integrations

- [ ] Define external API contracts first.
- [ ] Add Thutong or DBE resource integration.
- [ ] Add SA-SAMS sync adapter where needed.
- [ ] Add zero-rated or external learning resource links.
- [ ] Add import/export flows for school data.
- [ ] Add error handling and retry policies for integrations.

## 14. Compliance, Privacy, and Accessibility

- [ ] Add POPIA-aligned data handling rules.
- [ ] Add role-based access checks everywhere.
- [ ] Add audit trails for grades, attendance, and admin actions.
- [ ] Add accessibility checks for WCAG-aligned UI.
- [ ] Add screen-reader and keyboard support.
- [ ] Add data retention and deletion policies.
- [ ] Add consent and parental visibility rules where required.

## 15. Offline and Low-Connectivity Support

- [ ] Identify which learner flows must work offline.
- [ ] Add download-and-sync behavior for curriculum and assessments.
- [ ] Add conflict resolution for offline submissions.
- [ ] Add retry queues for poor network conditions.
- [ ] Add storage limits and cleanup rules for devices.

## 16. Testing Strategy

- [ ] Add unit tests for every domain package.
- [ ] Add integration tests for services and repositories.
- [ ] Add API contract tests.
- [ ] Add security tests for permissions and access control.
- [ ] Add offline synchronization tests.
- [ ] Add accessibility checks for critical user journeys.
- [ ] Add regression tests for mark capture and reporting.

## 17. Deployment and Operations

- [ ] Choose the deployment target.
- [ ] Add environment-specific configuration.
- [ ] Add database migration tooling.
- [ ] Add monitoring and alerting.
- [ ] Add backups and restore procedures.
- [ ] Add release/versioning strategy.
- [ ] Add log review and incident response steps.

## 18. Pilot Rollout

- [ ] Pick pilot schools and subjects.
- [ ] Train teachers and administrators.
- [ ] Load sample or real curriculum data.
- [ ] Run a limited release with real learners.
- [ ] Measure baseline vs post-launch outcomes.
- [ ] Collect feedback from students, teachers, parents, and admins.
- [ ] Fix the top usability and adoption issues before broader rollout.

## 19. MVP Delivery Order

1. Student dashboard.
2. CAPS curriculum browser.
3. Learning paths and offline content.
4. Basic quizzes and progress tracking.
5. Teacher mark capture and lesson planning.
6. Parent alerts.
7. Analytics and at-risk learner flags.
8. Integration with DBE or SA-SAMS.
9. Compliance, accessibility, and reporting hardening.

## 20. Done Criteria

- [ ] The project compiles and tests pass.
- [ ] Students can access CAPS-aligned content directly.
- [ ] Teachers can plan lessons and capture assessments.
- [ ] Parents can see meaningful progress and alerts.
- [ ] Admins can manage the school and produce reports.
- [ ] Offline and low-data behavior works for the target schools.
- [ ] Accessibility and POPIA checks are in place.
- [ ] Pilot feedback has been incorporated into the release plan.
