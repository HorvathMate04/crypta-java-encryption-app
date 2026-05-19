package org.example.crypta.cmd;

import org.example.crypta.util.InputHandler;

import java.io.File;

public class CommandLine {

    private File wd = this.getDirectory();
    private final InputHandler inputHandler;
    private final CommandRouter router;

    public CommandLine(InputHandler inputHandler, CommandRouter router) {
        this.inputHandler = inputHandler;
        this.router = router;
    }

    //asd
    public void listen() {
        while (true) {
            try{
                System.out.print(wd.getAbsolutePath() + "> ");
                String line = inputHandler.readLine();
                if (line == null || line.isBlank()) continue;
                String[] parts = line.split(" ");
                String command = parts[0];
                if (command.equalsIgnoreCase("exit")) break;

                router.route(parts);
            } catch (Exception e) {
                System.err.println("Hibás parancs! 'help' a parancsok mutatásához");
            }
        }
    }

    public File getDirectory() {
        return new File(System.getProperty("user.dir"));
    }
}