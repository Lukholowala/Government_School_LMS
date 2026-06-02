package com.governmentschool.lms.service;

import com.governmentschool.lms.repository.MongoStore;
import java.util.List;
import java.util.Optional;
import org.bson.Document;

public final class IdentityService {

    private final MongoStore store;

    public IdentityService(MongoStore store) {
        this.store = store;
    }

    public List<Document> users() {
        return store.findAll("users");
    }

    public Optional<Document> user(String id) {
        return store.findById("users", id);
    }
}

