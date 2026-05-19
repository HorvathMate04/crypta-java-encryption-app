package org.example.crypta.util;

import java.util.ArrayList;
import java.util.List;

public class Storage {
    private final List<Document> poolDocuments = new ArrayList<>();
    private final List<Document> encryptedDocuments = new ArrayList<>();

    public List<Document> getPoolDocuments() {
        return this.poolDocuments;
    }

    public List<Document> getEncryptedDocuments() {
        return this.encryptedDocuments;
    }
}