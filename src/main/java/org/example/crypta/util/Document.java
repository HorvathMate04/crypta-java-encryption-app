package org.example.crypta.util;

import java.nio.file.Path;

public class Document {
    private String name;
    private Path path;
    private String content;

    public Document(String name, Path path, String content) {
        this.name = name;
        this.path = path;
        this.content = content;
    }

    public String getName() {
        return this.name;
    }

    public Path getPath() {
        return this.path;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return this.name;
    }
}