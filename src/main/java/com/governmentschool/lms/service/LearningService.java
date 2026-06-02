package com.governmentschool.lms.service;

import com.governmentschool.lms.repository.MongoStore;
import com.mongodb.client.model.Filters;
import java.util.List;
import java.util.Optional;
import org.bson.Document;

public final class LearningService {

    private final MongoStore store;

    public LearningService(MongoStore store) {
        this.store = store;
    }

    public List<Document> learningPaths() {
        return store.findAll("learning_paths");
    }

    public List<Document> pathsForLearner(String learnerId) {
        return store.findByField("learning_paths", "learnerId", learnerId);
    }

    public Optional<Document> learnerProfile(String learnerId) {
        return store.findById("users", learnerId);
    }

    public List<Document> candidateAssessmentsForLearner(String learnerId) {
        Document learner = store.findById("users", learnerId).orElse(new Document());
        String grade = learner.getString("grade");
        if (grade == null || grade.isBlank()) {
            return store.findAll("assessments");
        }
        return store.find("assessments", Filters.eq("grade", grade));
    }
}

