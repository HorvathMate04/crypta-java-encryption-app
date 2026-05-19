package crypta;

import org.example.crypta.cmd.CommandLine;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.File;

public class CommandLineTest {
    @Test
    public void testgetDirectory() {
        CommandLine cmd = new CommandLine(null, null);
        File dir =  cmd.getDirectory();
        Assertions.assertNotNull(dir);
    }
}
