package org.example.crypta.cmd;

import org.example.crypta.crypto.CryptoService;
import org.example.crypta.util.FileService;
import org.example.crypta.util.Storage;
import org.example.crypta.util.UtilityFunctions;

public class CommandRouter {
    private final CryptoService cryptoService;
    private final Storage storage;
    private final FileService fileService;

    public CommandRouter(CryptoService cryptoService, Storage storage, FileService fileService) {
        this.cryptoService = cryptoService;
        this.storage = storage;
        this.fileService = fileService;
    }

    public void route(String[] parts) throws Exception {
        String command = parts[0];

        switch (command) {
            case "encrypt" -> handleEncrypt(parts);
            case "decrypt" -> handleDecrypt(parts);
            case "list" -> handleList(parts);
            case "help" -> handleHelp();
            default -> throw new Exception();
        }
    }

    private void handleEncrypt(String[] parts) {

        String alg = getArg(parts, "-alg");
        String file = getArg(parts, "-file");

        if (alg == null || file == null) {
            System.out.println("Hiányzó paraméter!");
            return;
        }

        cryptoService.encryptFromCmd(alg, file);
    }

    private void handleDecrypt(String[] parts) {

        String alg = getArg(parts, "-alg");
        String file = getArg(parts, "-file");

        cryptoService.decryptFromCmd(alg, file);
    }

    private void handleList(String[] parts) {
        String content = getArg(parts, "-content");

        UtilityFunctions.printList((content.equals("encrypted")? this.storage.getEncryptedDocuments() : this.storage.getPoolDocuments()));
    }

    private void handleHelp() {
        String helpText = this.fileService.readHelpFile("docs/cmdhelp.txt");

        System.out.println(helpText);
    }

    private String getArg(String[] parts, String flag) {

        for (int i = 0; i < parts.length; i++) {
            if (parts[i].equals(flag) && i + 1 < parts.length) {
                return parts[i + 1].replace("\"", "");
            }
        }
        return null;
    }
}