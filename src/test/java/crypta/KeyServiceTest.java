package crypta;

import org.example.crypta.crypto.KeyService;
import org.junit.jupiter.api.Test;

import javax.crypto.SecretKey;

import static org.junit.jupiter.api.Assertions.*;

class KeyServiceTest {

    KeyService keyService = new KeyService();

    @Test
    void testGenerateAESKey() {
        SecretKey key = keyService.generateAESKey();
        assertNotNull(key);
    }

    @Test
    void testSaveAndLoadAESKey() {
        SecretKey key = keyService.generateAESKey();
        keyService.setActiveAesKey(key);
        keyService.saveAESKey();
        SecretKey loaded = keyService.loadAESKey();

        assertArrayEquals(key.getEncoded(), loaded.getEncoded());
    }

    @Test
    void testKeyType() {
        SecretKey key = keyService.generateAESKey();
        assertEquals("AES", key.getAlgorithm());
    }
}
