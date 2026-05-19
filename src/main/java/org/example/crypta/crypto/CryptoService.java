package org.example.crypta.crypto;

import org.example.crypta.util.*;
import java.util.Base64;

public class CryptoService {
    private final AesCipher aesCipher = new AesCipher();
    private final RsaCipher rsaCipher = new RsaCipher();
    private final InputHandler inputHandler;
    private final FileService fileService;
    private final KeyService keyService;
    private final Storage storage;
    public enum Algorithm {AES, RSA}

    public CryptoService(InputHandler inputHandler, FileService fileService, Storage storage, KeyService keyService) {
        this.inputHandler = inputHandler;
        this.fileService = fileService;
        this.storage = storage;
        this.keyService = keyService;
    }

    public void encryptFromCmd(String alg, String fileName) {
        Algorithm algorithm = Algorithm.valueOf(alg.toUpperCase());
        Document doc = UtilityFunctions.findDocumentByName(fileName, this.storage.getPoolDocuments());
        if (doc == null) {
            System.err.println("Nem létező fájl!");
            return;
        }
        if (isBlank(doc)) {
            System.err.println("Üres fájl nem titkosítható");
            return;
        }

        Document encrypted = encrypt(doc, algorithm);
        if (this.fileService.saveFile(encrypted)) {
            this.storage.getEncryptedDocuments().add(encrypted);
        };
    }

    public void decryptFromCmd(String alg, String fileName) {
        Algorithm algorithm = Algorithm.valueOf(alg.toUpperCase());
        Document doc = UtilityFunctions.findDocumentByName(fileName,  this.storage.getEncryptedDocuments());
        if (doc == null) {
            System.err.println("Nem létező fájl!");
            return;
        }
        if (!isValidEncryptedContent(doc.getContent())) {
            System.err.println("Sérült vagy nem titkosított fájl!");
            return;
        }

        Document decrypted = decrypt(doc, algorithm);
        if (this.fileService.saveFile(decrypted)) {
            this.storage.getPoolDocuments().add(decrypted);
        }
    }

    public void encryptDoc(Algorithm alg) {
        System.out.println("Válasszon fájlt:");
        UtilityFunctions.printList(this.storage.getPoolDocuments());
        int id = this.inputHandler.readInt() - 1;
        if (!isValidIndex(id, this.storage.getPoolDocuments().size())) {
            System.err.println("Nem létező fájl");
            return;
        }
        Document doc = this.storage.getPoolDocuments().get(id);

        if (isBlank(doc)) {
            System.err.println("Üres fájl nem titkosítható");
            return;
        }
        Document encrypted = encrypt(doc, alg);

        if (this.fileService.saveFile(encrypted)) {
            this.storage.getEncryptedDocuments().add(encrypted);
            System.out.println("Titkosítás kész!");
        }
    }

    public void decryptDoc(Algorithm alg) {
        System.out.println("Válasszon titkosított fájlt:");
        UtilityFunctions.printList(this.fileService.filterFiles(this.storage.getEncryptedDocuments(), alg == Algorithm.AES ? ".aes" : ".rsa"));
        int id = this.inputHandler.readInt() - 1;

        if (!isValidIndex(id, this.storage.getEncryptedDocuments().size())) {
            System.err.println("Nem létező fájl");
            return;
        }
        Document encryptedDoc = this.storage.getEncryptedDocuments().get(id);

        if (!isValidEncryptedContent(encryptedDoc.getContent())) {
            System.err.println("Sérült vagy érvénytelen titkosított fájl");
            return;
        }
        Document decrypted = decrypt(encryptedDoc, alg);

        if (this.fileService.saveFile(decrypted)) {
            this.storage.getPoolDocuments().add(decrypted);
            System.out.println("Visszafejtés kész!");
        }
    }

    private Document encrypt(Document doc, Algorithm alg) {
        try {
            String encrypted;
            String extension;

            switch (alg) {
                case AES -> {encrypted = this.aesCipher.encrypt(doc.getContent(), this.keyService.getActiveAesKey());
                    extension = ".aes";
                }
                case RSA -> {
                    encrypted = this.rsaCipher.encrypt(doc.getContent(), this.keyService.getRsaPublicKey());
                    extension = ".rsa";
                }
                default -> throw new IllegalArgumentException("Ismeretlen algoritmus");
            }

            return UtilityFunctions.buildDocument(doc, encrypted, "encrypted", extension, null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private Document decrypt(Document doc, Algorithm alg) {
        try {
            String decrypted;
            String removeExt;

            switch (alg) {
                case AES -> {
                    decrypted = this.aesCipher.decrypt(doc.getContent(), this.keyService.getActiveAesKey());
                    removeExt = ".aes";
                }
                case RSA -> {
                    decrypted = this.rsaCipher.decrypt(doc.getContent(), this.keyService.getRsaPrivateKey());
                    removeExt = ".rsa";
                }
                default -> throw new IllegalArgumentException("Ismeretlen algoritmus");
            }

            return UtilityFunctions.buildDocument(doc, decrypted, "pool", null, removeExt);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private boolean isValidIndex(int id, int size) {
        return id >= 0 && id < size;
    }

    private boolean isBlank(Document doc) {
        return doc.getContent() == null || doc.getContent().isBlank();
    }

    private boolean isValidEncryptedContent(String content) {
        return content != null && content.length() > 16 && isBase64(content);
    }

    public boolean isBase64(String str) {
        try {
            Base64.getDecoder().decode(str);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}