package org.example.crypta.crypto;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.util.Base64;

public class AesCipher {

    private static final String ALGORITHM = "AES";

    public SecretKey generateKey() throws Exception {

        KeyGenerator keyGen =
                KeyGenerator.getInstance(ALGORITHM);

        keyGen.init(128);

        return keyGen.generateKey();
    }

    public String encrypt(String plainText, SecretKey key) throws Exception {

        Cipher cipher =
                Cipher.getInstance(ALGORITHM);

        cipher.init(Cipher.ENCRYPT_MODE, key);

        byte[] encrypted =
                cipher.doFinal(plainText.getBytes());

        return Base64.getEncoder()
                .encodeToString(encrypted);
    }

    public String decrypt(String encryptedText, SecretKey key) throws Exception {

        Cipher cipher =
                Cipher.getInstance(ALGORITHM);

        cipher.init(Cipher.DECRYPT_MODE, key);

        byte[] decoded =
                Base64.getDecoder().decode(encryptedText);

        byte[] decrypted =
                cipher.doFinal(decoded);

        return new String(decrypted);
    }
}