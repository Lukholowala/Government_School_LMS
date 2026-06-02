package com.governmentschool.lms.service;

import com.governmentschool.lms.repository.MongoStore;
import com.mongodb.client.model.Filters;
import java.util.List;
import org.bson.Document;

public final class CurriculumService {

    private final MongoStore store;

    public CurriculumService(MongoStore store) {
        this.store = store;
    }

    public List<Document> subjects() {
        return store.findAll("subjects");
    }

    public List<Document> subjects(String grade) {
        if (grade == null || grade.isBlank()) {
            return subjects();
        }
        return store.find("subjects", Filters.eq("grade", grade));
    }

    public List<Document> resources() {
        return store.findAll("resources");
    }

    public List<Document> resources(String subjectCode) {
        if (subjectCode == null || subjectCode.isBlank()) {
            return resources();
        }
        return store.find("resources", Filters.eq("subjectCode", subjectCode));
    }

    public List<Document> searchResources(String query) {
        if (query == null || query.isBlank()) {
            return resources();
        }
        String lower = query.toLowerCase();
        return store.find("resources", Filters.or(
                Filters.regex("title", ".*" + lower + ".*", "i"),
                Filters.regex("source", ".*" + lower + ".*", "i"),
                Filters.regex("description", ".*" + lower + ".*", "i")
        ));
    }

    public List<Document> annualTeachingPlans() {
        return store.findAll("annual_plans");
    }

    public List<Document> annualTeachingPlans(String grade) {
        if (grade == null || grade.isBlank()) {
            return annualTeachingPlans();
        }
        return store.find("annual_plans", Filters.eq("grade", grade));
    }

    public List<Document> learningUnits() {
        return store.findAll("learning_units");
    }

    public List<Document> learningUnits(String subjectCode) {
        if (subjectCode == null || subjectCode.isBlank()) {
            return learningUnits();
        }
        return store.find("learning_units", Filters.eq("subjectCode", subjectCode));
    }

    public List<Document> offlinePackages() {
        return store.findAll("offline_packages");
    }
}

