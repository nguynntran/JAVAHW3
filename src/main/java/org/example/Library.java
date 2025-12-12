package org.example;

import java.util.HashMap;
import java.util.Map;

class Library<T extends Document> {
    private Map<String, T> documents = new HashMap<>();

    public void addDocument(T document) throws IllegalArgumentException {
        if (documents.containsKey(document.getId())) {
            throw new IllegalArgumentException("Document with ID already exists: " + document.getId());
        }
        documents.put(document.getId(), document);
    }

    public T getDocument(String id) throws IllegalArgumentException {
        if (!documents.containsKey(id)) {
            throw new IllegalArgumentException("Document not found: " + id);
        }
        return documents.get(id);
    }

    public void removeDocument(String id) throws IllegalArgumentException {
        if (!documents.containsKey(id)) {
            throw new IllegalArgumentException("Document not found: " + id);
        }
        documents.remove(id);
    }
}