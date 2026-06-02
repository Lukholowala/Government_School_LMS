package com.governmentschool.lms.service;

import com.governmentschool.lms.repository.MongoStore;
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

    public List<Document> resources() {
        return store.findAll("resources");
    }

    public List<Document> annualTeachingPlans() {
        return store.findAll("annual_plans");
    }

    public List<Document> learningUnits() {
        return store.findAll("learning_units");
    }

    public List<Document> offlinePackages() {
        return store.findAll("offline_packages");
    }
}

