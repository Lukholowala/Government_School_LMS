package com.governmentschool.lms.service;

import com.governmentschool.lms.repository.MongoStore;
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
}

