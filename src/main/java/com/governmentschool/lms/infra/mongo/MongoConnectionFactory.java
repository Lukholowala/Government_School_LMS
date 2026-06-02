package com.governmentschool.lms.infra.mongo;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public final class MongoConnectionFactory implements AutoCloseable {

    private final MongoClient client;
    private final MongoDatabase database;

    public MongoConnectionFactory(String mongoUri, String databaseName) {
        this.client = MongoClients.create(mongoUri);
        this.database = client.getDatabase(databaseName);
    }

    public MongoDatabase database() {
        return database;
    }

    @Override
    public void close() {
        client.close();
    }
}

