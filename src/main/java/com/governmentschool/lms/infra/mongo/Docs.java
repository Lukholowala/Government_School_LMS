package com.governmentschool.lms.infra.mongo;

import org.bson.Document;

public final class Docs {

    private Docs() {
    }

    public static Document doc(Object... entries) {
        Document document = new Document();
        for (int i = 0; i + 1 < entries.length; i += 2) {
            document.put(String.valueOf(entries[i]), entries[i + 1]);
        }
        return document;
    }
}

