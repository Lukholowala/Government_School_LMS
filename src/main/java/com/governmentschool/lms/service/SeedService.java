package com.governmentschool.lms.service;

import com.governmentschool.lms.infra.mongo.Docs;
import com.governmentschool.lms.repository.MongoStore;
import java.util.List;
import org.bson.Document;

public final class SeedService {

    private final MongoStore store;

    public SeedService(MongoStore store) {
        this.store = store;
    }

    public void seedIfEmpty() {
        seedUsers();
        seedCurriculum();
        seedLearning();
        seedAssessments();
        seedOperations();
    }

    private void seedUsers() {
        if (store.count("users") > 0) {
            return;
        }
        List<Document> users = List.of(
                Docs.doc("id", "stu-1001", "displayName", "Amina Mthembu", "role", "STUDENT", "schoolId", "sch-01", "grade", "10", "language", "isiZulu", "preferredSubject", "MATHS", "active", true),
                Docs.doc("id", "teach-2001", "displayName", "Mr Dlamini", "role", "TEACHER", "schoolId", "sch-01", "language", "English", "active", true),
                Docs.doc("id", "parent-3001", "displayName", "Nomusa Mthembu", "role", "PARENT", "schoolId", "sch-01", "language", "isiZulu", "active", true),
                Docs.doc("id", "admin-4001", "displayName", "School Admin", "role", "ADMIN", "schoolId", "sch-01", "language", "English", "active", true)
        );
        users.forEach(user -> store.insert("users", user));
    }

    private void seedCurriculum() {
        if (store.count("subjects") == 0) {
            List<Document> subjects = List.of(
                    Docs.doc("id", "maths-g10", "code", "MATHS", "name", "Mathematics", "grade", "10", "phase", "FET", "description", "Core numeracy and algebra foundation."),
                    Docs.doc("id", "eng-g10", "code", "ENGHL", "name", "English Home Language", "grade", "10", "phase", "FET", "description", "Reading, writing, and language mastery."),
                    Docs.doc("id", "sci-g10", "code", "SCI", "name", "Natural Sciences", "grade", "10", "phase", "FET", "description", "Scientific inquiry and practical work."),
                    Docs.doc("id", "acc-g10", "code", "ACC", "name", "Accounting", "grade", "10", "phase", "FET", "description", "Financial literacy and bookkeeping.")
            );
            subjects.forEach(subject -> store.insert("subjects", subject));
        }

        if (store.count("resources") == 0) {
            List<Document> resources = List.of(
                    Docs.doc("id", "res-1", "subjectCode", "MATHS", "title", "CAPS Maths revision pack", "source", "DBE/Thutong", "url", "https://example.org/maths", "offlineFriendly", true),
                    Docs.doc("id", "res-2", "subjectCode", "ENGHL", "title", "English reading pack", "source", "DBE/Thutong", "url", "https://example.org/english", "offlineFriendly", true),
                    Docs.doc("id", "res-3", "subjectCode", "SCI", "title", "Science practical notes", "source", "Siyavula", "url", "https://example.org/science", "offlineFriendly", true),
                    Docs.doc("id", "res-4", "subjectCode", "ACC", "title", "Accounting worked examples", "source", "DBE", "url", "https://example.org/accounting", "offlineFriendly", true)
            );
            resources.forEach(resource -> store.insert("resources", resource));
        }

        if (store.count("annual_plans") == 0) {
            List<Document> plans = List.of(
                    Docs.doc("id", "atp-maths", "subjectCode", "MATHS", "grade", "10", "academicYear", "2026", "term", "1", "summary", "Fractions, algebra, and problem solving."),
                    Docs.doc("id", "atp-english", "subjectCode", "ENGHL", "grade", "10", "academicYear", "2026", "term", "1", "summary", "Comprehension, grammar, and writing."),
                    Docs.doc("id", "atp-science", "subjectCode", "SCI", "grade", "10", "academicYear", "2026", "term", "1", "summary", "Matter, energy, and practical investigations."),
                    Docs.doc("id", "atp-accounting", "subjectCode", "ACC", "grade", "10", "academicYear", "2026", "term", "1", "summary", "Basic bookkeeping and source documents.")
            );
            plans.forEach(plan -> store.insert("annual_plans", plan));
        }
    }

    private void seedLearning() {
        if (store.count("learning_units") == 0) {
            List<Document> units = List.of(
                    Docs.doc("id", "lu-1", "subjectCode", "MATHS", "topic", "Fractions", "title", "Understanding fractions", "sequence", 1, "estimatedMinutes", 35, "offlineAvailable", true),
                    Docs.doc("id", "lu-2", "subjectCode", "MATHS", "topic", "Algebra", "title", "Linear expressions", "sequence", 2, "estimatedMinutes", 40, "offlineAvailable", true),
                    Docs.doc("id", "lu-3", "subjectCode", "ENGHL", "topic", "Reading", "title", "Comprehension strategies", "sequence", 1, "estimatedMinutes", 30, "offlineAvailable", true),
                    Docs.doc("id", "lu-4", "subjectCode", "SCI", "topic", "Practicals", "title", "Lab safety and method", "sequence", 1, "estimatedMinutes", 45, "offlineAvailable", true),
                    Docs.doc("id", "lu-5", "subjectCode", "ACC", "topic", "Ledgers", "title", "Posting to ledger accounts", "sequence", 1, "estimatedMinutes", 40, "offlineAvailable", true)
            );
            units.forEach(unit -> store.insert("learning_units", unit));
        }

        if (store.count("learning_paths") == 0) {
            store.insert("learning_paths", Docs.doc(
                    "id", "lp-stu-1001-maths",
                    "learnerId", "stu-1001",
                    "subjectCode", "MATHS",
                    "unitIds", List.of("lu-1", "lu-2"),
                    "completedUnitIds", List.of("lu-1"),
                    "masteryBased", true));
            store.insert("learning_paths", Docs.doc(
                    "id", "lp-stu-1001-english",
                    "learnerId", "stu-1001",
                    "subjectCode", "ENGHL",
                    "unitIds", List.of("lu-3"),
                    "completedUnitIds", List.of(),
                    "masteryBased", true));
            store.insert("learning_paths", Docs.doc(
                    "id", "lp-stu-1001-science",
                    "learnerId", "stu-1001",
                    "subjectCode", "SCI",
                    "unitIds", List.of("lu-4"),
                    "completedUnitIds", List.of(),
                    "masteryBased", true));
        }

        if (store.count("offline_packages") == 0) {
            store.insert("offline_packages", Docs.doc("id", "pkg-1", "subjectCode", "MATHS", "grade", "10", "title", "Maths offline pack", "url", "/offline/maths.zip", "sizeBytes", 1250000L));
            store.insert("offline_packages", Docs.doc("id", "pkg-2", "subjectCode", "ENGHL", "grade", "10", "title", "English offline pack", "url", "/offline/english.zip", "sizeBytes", 960000L));
        }
    }

    private void seedAssessments() {
        if (store.count("assessments") == 0) {
            List<Document> assessments = List.of(
                    Docs.doc("id", "as-maths-1", "subjectCode", "MATHS", "title", "Fractions quiz", "assessmentType", "Quiz", "dueDate", "2026-06-15", "maxScore", 20, "instructions", "Complete the ten questions."),
                    Docs.doc("id", "as-english-1", "subjectCode", "ENGHL", "title", "Reading comprehension", "assessmentType", "Class Test", "dueDate", "2026-06-18", "maxScore", 30, "instructions", "Read and respond."),
                    Docs.doc("id", "as-science-1", "subjectCode", "SCI", "title", "Practical write-up", "assessmentType", "Practical", "dueDate", "2026-06-20", "maxScore", 25, "instructions", "Submit your lab report.")
            );
            assessments.forEach(assessment -> store.insert("assessments", assessment));
        }

        if (store.count("risk_signals") == 0) {
            store.insert("risk_signals", Docs.doc("id", "risk-1", "learnerId", "stu-1001", "subjectCode", "MATHS", "reason", "Low quiz completion and weak algebra performance", "severity", 0.72, "generatedAt", "2026-06-02T08:30:00Z"));
        }
    }

    private void seedOperations() {
        if (store.count("notifications") == 0) {
            store.insert("notifications", Docs.doc("id", "note-1", "recipientId", "stu-1001", "role", "STUDENT", "channel", "in-app", "title", "Mathematics revision available", "message", "Open your offline Maths pack and review the fractions unit.", "createdAt", "2026-06-02T09:00:00Z", "read", false));
            store.insert("notifications", Docs.doc("id", "note-2", "recipientId", "parent-3001", "role", "PARENT", "channel", "in-app", "title", "Progress alert", "message", "Amina needs support in Mathematics.", "createdAt", "2026-06-02T09:15:00Z", "read", false));
        }

        if (store.count("remediation_plans") == 0) {
            store.insert("remediation_plans", Docs.doc("id", "rem-1", "learnerId", "stu-1001", "subjectCode", "MATHS", "gapDescription", "Fractions and algebra foundations", "interventionType", "Catch-up module", "ownerId", "teach-2001", "status", "active"));
        }

        if (store.count("attendance_records") == 0) {
            store.insert("attendance_records", Docs.doc("id", "att-1", "learnerId", "stu-1001", "classId", "class-10A", "date", "2026-06-02", "present", true, "note", "On time"));
        }

        if (store.count("fee_invoices") == 0) {
            store.insert("fee_invoices", Docs.doc("id", "fee-1", "learnerId", "stu-1001", "amountDue", 0.0, "dueDate", "2026-06-30", "status", "paid"));
        }

        if (store.count("classrooms") == 0) {
            store.insert("classrooms", Docs.doc("id", "class-10A", "name", "Grade 10 A", "grade", "10", "teacherId", "teach-2001", "capacity", 40));
        }
    }
}

