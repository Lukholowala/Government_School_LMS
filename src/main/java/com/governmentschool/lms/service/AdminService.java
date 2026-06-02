package com.governmentschool.lms.service;

import com.governmentschool.lms.repository.MongoStore;
import org.bson.Document;

public final class AdminService {

    private final MongoStore store;

    public AdminService(MongoStore store) {
        this.store = store;
    }

    public Document overview() {
        return new DashboardService(store).adminOverview();
    }
}

