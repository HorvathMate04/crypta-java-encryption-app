package crypta;

import org.example.crypta.util.Document;
import org.example.crypta.util.FileService;
import org.example.crypta.util.Storage;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class FileServiceTest {

    FileService fileService = new FileService(null, null);

    @Test
    void testOpenFile() {
        Document doc = fileService.openFile("pool/test.txt");
        assertNotNull(doc);
    }

    @Test
    void testSaveFileCreatesContent() {
        Document doc = new Document("test", Path.of("pool/test.txt"), "hello");
        fileService.saveFile(doc);
        assertTrue(Files.exists(Path.of("pool/test.txt")));
    }

    @Test
    void testGetFilesFromDirectory() {
        File[] files = fileService.getFilesFromDirectory("pool");
        assertNotNull(files);
    }

    @Test
    void testEmptyDirectorySafe() {
        File[] files = fileService.getFilesFromDirectory("empty");
        assertNotNull(files);
    }

    @Test
    void testReadHelpFile() {
        String content = fileService.readHelpFile("asd.xml");
        assertEquals("Hiba: a súgófájl nem található.",  content);
    }
}
