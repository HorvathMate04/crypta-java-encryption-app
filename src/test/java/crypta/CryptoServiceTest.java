package crypta;

import org.example.crypta.crypto.CryptoService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CryptoServiceTest {

    @Test
    void testEnumExists() {
        assertNotNull(CryptoService.Algorithm.AES);
        assertNotNull(CryptoService.Algorithm.RSA);
    }

    @Test
    void testBase64Validation() {
        CryptoService cs = new CryptoService(null, null, null, null);
        assertTrue(cs.isBase64("SGVsbG8="));
    }

    @Test
    void testInvalidBase64() {
        CryptoService cs = new CryptoService(null, null, null, null);
        assertFalse(cs.isBase64("!!!"));
    }
}
