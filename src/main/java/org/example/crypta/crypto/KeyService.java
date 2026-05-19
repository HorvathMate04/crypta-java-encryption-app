package org.example.crypta.crypto;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import java.io.IOException;

import java.nio.file.Files;
import java.nio.file.Path;

import java.security.*;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

public class KeyService {
    private static final String AES_KEY_PATH = "keys/aes.key";
    private static final String RSA_PUB_KEY_PATH = "keys/rsa_public.key";
    private static final String RSA_PRI_KEY_PATH = "keys/rsa_private.key";
    private SecretKey activeAesKey;
    private KeyPair rsaKeyPair;

    public void init() {
        initKeys(CryptoService.Algorithm.AES);
        initKeys(CryptoService.Algorithm.RSA);
    }

    private void initKeys(CryptoService.Algorithm type) {
        try {
            String newKeyType = null;
            switch (type) {
                case AES -> {
                    Path path = Path.of(AES_KEY_PATH);
                    if (Files.exists(path)) {
                        this.activeAesKey = loadAESKey();
                    } else {
                        this.activeAesKey = generateAESKey();
                        saveAESKey();
                        newKeyType = "AES";
                    }
                }
                case RSA -> {
                    Path pub = Path.of(RSA_PUB_KEY_PATH);
                    Path pri = Path.of(RSA_PRI_KEY_PATH);
                    if (Files.exists(pub) && Files.exists(pri)) {
                        this.rsaKeyPair = loadRSAKeyPair();
                    } else {
                        this.rsaKeyPair = generateRSAKeyPair();
                        saveRSAKeyPair();
                        newKeyType = "RSA";
                    }
                }
            }
            if (newKeyType != null) {
                System.out.println("[WARNING]\nÚj" + newKeyType + "generálva!\n\nAz eddig titkosított fáljokat\nnem lehet visszafejteni a\nrégi kulcs hiányában.");
            }
        } catch (Exception e) {
            throw new RuntimeException("Key init hiba: " + type, e);
        }
    }

    public SecretKey generateAESKey() {
        try {
            KeyGenerator generator = KeyGenerator.getInstance("AES");
            generator.init(128);

            return generator.generateKey();
        } catch (Exception e) {
            throw new RuntimeException("AES kulcsgenerálás sikertelen", e);
        }
    }


    private KeyPair generateRSAKeyPair() {
        try {
            KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
            generator.initialize(2048);

            return generator.generateKeyPair();
        } catch (Exception e) {
            throw new RuntimeException("RSA kulcsgenerálás sikertelen", e);
        }
    }

    public void saveAESKey() {
        try {
            Files.write(Path.of(AES_KEY_PATH), activeAesKey.getEncoded());
        } catch (IOException e) {
            throw new RuntimeException("AES kulcs mentése sikertelen", e);
        }
    }

    public SecretKey loadAESKey() {
        try {
            byte[] bytes = Files.readAllBytes(Path.of(AES_KEY_PATH));

            return new SecretKeySpec(bytes, "AES");
        } catch (IOException e) {
            throw new RuntimeException("AES kulcs betöltése sikertelen", e);
        }
    }

    private void saveRSAKeyPair() throws IOException {
        Files.write(Path.of(RSA_PUB_KEY_PATH), rsaKeyPair.getPublic().getEncoded());
        Files.write(Path.of(RSA_PRI_KEY_PATH), rsaKeyPair.getPrivate().getEncoded());
    }

    private KeyPair loadRSAKeyPair() throws Exception {
        byte[] pubBytes = Files.readAllBytes(Path.of(RSA_PUB_KEY_PATH));
        byte[] priBytes = Files.readAllBytes(Path.of(RSA_PRI_KEY_PATH));
        KeyFactory factory = KeyFactory.getInstance("RSA");
        PublicKey pub = factory.generatePublic(new X509EncodedKeySpec(pubBytes));
        PrivateKey pri = factory.generatePrivate(new PKCS8EncodedKeySpec(priBytes));

        return new KeyPair(pub, pri);
    }

    public SecretKey getActiveAesKey() {
        return activeAesKey;
    }

    public PublicKey getRsaPublicKey() {
        return rsaKeyPair.getPublic();
    }

    public PrivateKey getRsaPrivateKey() {
        return rsaKeyPair.getPrivate();
    }

    public void setActiveAesKey(SecretKey key) {
        this.activeAesKey = key;
    }
}