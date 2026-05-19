package org.example.crypta.util;

import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class UtilityFunctions {
    public static <T> void printList(List<T> items) {
        if (items == null || items.isEmpty()) {
            System.out.println("A lista üres.");
            return;
        }

        for (int i = 0; i < items.size(); i++) {
            System.out.println("\t" + (i + 1) + ". " + items.get(i));
        }
    }

    public static Document buildDocument(Document original, String content, String folder, String extensionToAdd, String extensionToRemove) {
        String fileName = original.getPath().getFileName().toString();
        if (extensionToRemove != null) {
            fileName = fileName.replace(extensionToRemove, "");
        }
        if (extensionToAdd != null) {
            fileName += extensionToAdd;
        }
        Path path = Path.of(folder + "/" + fileName);

        return new Document(fileName, path, content);
    }

    public static Document findDocumentByName(String fileName, List<Document> documents) {
        for (Document document : documents) {
            if (document.getPath().getFileName().toString().equals(fileName)) {
                return document;
            }
        }
        return null;
    }
}
