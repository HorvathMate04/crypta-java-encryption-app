package org.example.crypta.menu;

import org.example.crypta.cmd.CommandLine;
import org.example.crypta.crypto.CryptoService;
import org.example.crypta.util.FileService;
import org.example.crypta.util.InputHandler;
import org.example.crypta.util.Storage;
import org.example.crypta.util.UtilityFunctions;

public class MenuBuilder {
    private final CryptoService cryptoService;
    private final CommandLine commandLine;
    private final Storage storage;
    private final InputHandler inputHandler;
    private final FileService fileService;

    public MenuBuilder(CryptoService cryptoService, CommandLine commandLine,  Storage storage,  InputHandler inputHandler, FileService fileService) {
        this.cryptoService = cryptoService;
        this.commandLine = commandLine;
        this.storage = storage;
        this.inputHandler = inputHandler;
        this.fileService = fileService;
    }

    public MenuItem build() {

        //ROOT MENU INIT
        MenuItem root = new MenuItem("root", "Főmenü");

        MenuItem manual = new MenuItem("manual", "Dokumentáció");
        manual.setAction(() -> {System.out.println(this.fileService.readHelpFile("docs/manual.txt")); System.out.println("Enter..."); this.inputHandler.readLine();});

        MenuItem cmd = new MenuItem("cmd", "Parancssor");
        cmd.setAction(() -> this.commandLine.listen());

        //STORAGE MENU INIT
        MenuItem storage = new MenuItem("storage", "Fájlok");

        MenuItem listFiles = new MenuItem("listFiles", "Dokumentumok listázása");
        listFiles.setAction(() -> {UtilityFunctions.printList(this.storage.getPoolDocuments()); System.out.println("Enter..."); this.inputHandler.readLine();});

        MenuItem listEncryptedFiles = new MenuItem("listEncryptedFiles", "Titkosított dokumentumok listázása");
        listEncryptedFiles.setAction(() -> {UtilityFunctions.printList(this.storage.getEncryptedDocuments()); System.out.println("Enter..."); this.inputHandler.readLine();});

        storage.addChild(listFiles);
        storage.addChild(listEncryptedFiles);

        //ENCRYPT MENU INIT
        MenuItem encryptionMenu = new MenuItem("encrypt", "Titkosítás");

        MenuItem aesEncrypt = new MenuItem("aesEncrypt", "AES titkosítás");
        aesEncrypt.setAction(() -> this.cryptoService.encryptDoc(CryptoService.Algorithm.AES));

        MenuItem rsaEncrypt = new MenuItem("rsaEncrypt", "RSA titkosítás");
        rsaEncrypt.setAction(() -> this.cryptoService.encryptDoc(CryptoService.Algorithm.RSA));

        encryptionMenu.addChild(aesEncrypt);
        encryptionMenu.addChild(rsaEncrypt);

        //DECRYPT MENU INIT
        MenuItem decryptionMenu = new MenuItem("decrypt", "Visszafejtés");

        MenuItem aesDecrypt = new MenuItem("aesDecrypt", "AES visszafejtés");
        aesDecrypt.setAction(() -> this.cryptoService.decryptDoc(CryptoService.Algorithm.AES));

        MenuItem rsaDecrypt = new MenuItem("rsaDecrypt", "RSA visszafejtés");
        rsaDecrypt.setAction(() -> this.cryptoService.decryptDoc(CryptoService.Algorithm.RSA));

        decryptionMenu.addChild(aesDecrypt);
        decryptionMenu.addChild(rsaDecrypt);


        root.addChild(encryptionMenu);
        root.addChild(decryptionMenu);
        root.addChild(storage);
        root.addChild(manual);
        root.addChild(cmd);

        return root;
    }
}
