package org.example.crypta.util;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileService {
    private final Storage storage;
    private final InputHandler inputHandler;

    public FileService(Storage storage,  InputHandler inputHandler) {
        this.storage = storage;
        this.inputHandler = inputHandler;
    }

    public void loadResources() {
        String[] dirs = {"pool", "encrypted"};

        for  (String dir : dirs) {
            File[] files = this.getFilesFromDirectory(dir);
            for (File file : files) {
                switch (dir) {
                    case "pool" -> {
                        Document doc = this.openFile(file.getAbsolutePath());
                        storage.getPoolDocuments().add(doc);
                    }
                    case "encrypted" -> {
                        Document doc = this.openFile(file.getAbsolutePath());
                        storage.getEncryptedDocuments().add(doc);
                    }
                }
            }
        }
    }

    public Document openFile(String filePath) {
        try {
            String name =  filePath.substring(filePath.lastIndexOf("/") + 1);
            Path path = Path.of(filePath);
            String content = Files.readString(path);

            return new Document(name, path, content);
        } catch (IOException e) {
            throw new RuntimeException("Hiba a fájl megnyitásakor", e);
        }
    }

    public boolean saveFile(Document doc) {
        try {
            if (Files.exists(doc.getPath())) {
                System.out.println("[WARNING] A fájl már létezik, felülírás történik: " + doc.getPath().getFileName());
                System.out.println("Felülírja? (y/n)");
                String choice = inputHandler.readLine();
                if (!choice.equalsIgnoreCase("y")) {
                    return false;
                }
            }
            Files.writeString(doc.getPath(), doc.getContent());
            return true;
        } catch (IOException e) {
            throw new RuntimeException("Hiba mentés közben", e);
        }
    }

    public File[] getFilesFromDirectory(String directoryPath) {
        File folder = new File(directoryPath);
        File[] files = folder.listFiles();

        return files != null ? files : new File[0];
    }

    public List<Document> filterFiles(List<Document> files, String extension) {
        List<Document> list = new ArrayList<>();

        for (Document f : files) {
            if (extension == null || f.getName().endsWith(extension)) {
                list.add(f);
            }
        }

        return list;
    }

    public String readHelpFile(String path) {
        try {
            return Files.readString(Path.of(path));
        } catch (Exception e) {
            return "Hiba: a súgófájl nem található.";
        }
    }
}
