package com.governmentschool.lms.repository;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.ReplaceOptions;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.bson.Document;
import org.bson.conversions.Bson;

public class MongoStore {

    private final MongoDatabase database;

    public MongoStore(MongoDatabase database) {
        this.database = database;
    }

    public MongoCollection<Document> collection(String name) {
        return database.getCollection(name);
    }

    public long count(String collectionName) {
        return collection(collectionName).countDocuments();
    }

    public void upsert(String collectionName, String id, Document document) {
        Document copy = new Document(document);
        copy.put("_id", id);
        copy.putIfAbsent("id", id);
        collection(collectionName)
                .replaceOne(Filters.eq("_id", id), copy, new ReplaceOptions().upsert(true));
    }

    public void insert(String collectionName, Document document) {
        Document copy = new Document(document);
        String id = copy.getString("id");
        if (id != null) {
            copy.put("_id", id);
        }
        collection(collectionName).insertOne(copy);
    }

    public Optional<Document> findById(String collectionName, String id) {
        Document document = collection(collectionName).find(Filters.eq("_id", id)).first();
        return Optional.ofNullable(document);
    }

    public List<Document> findAll(String collectionName) {
        return find(collectionName, new Document());
    }

    public List<Document> find(String collectionName, Bson filter) {
        FindIterable<Document> iterable = collection(collectionName).find(filter);
        List<Document> documents = new ArrayList<>();
        for (Document document : iterable) {
            documents.add(document);
        }
        return documents;
    }

    public List<Document> findByField(String collectionName, String field, Object value) {
        return find(collectionName, Filters.eq(field, value));
    }
}

