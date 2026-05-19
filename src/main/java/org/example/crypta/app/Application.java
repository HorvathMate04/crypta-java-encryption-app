package org.example.crypta.app;

import org.example.crypta.cmd.CommandLine;
import org.example.crypta.cmd.CommandRouter;
import org.example.crypta.crypto.CryptoService;
import org.example.crypta.crypto.KeyService;
import org.example.crypta.menu.Menu;
import org.example.crypta.menu.MenuBuilder;
import org.example.crypta.menu.MenuItem;
import org.example.crypta.util.FileService;
import org.example.crypta.util.InputHandler;
import org.example.crypta.util.Storage;

public class Application {

    /**
     * Elindítja az alkalmazást és inicializálja a szükséges szolgáltatásokat,
     * menürendszert és parancskezelőt.
     */
    public void start() {
        Storage storage = new Storage();
        InputHandler inputHandler = new InputHandler();
        FileService fileService = new FileService(storage, inputHandler);
        fileService.loadResources();
        KeyService keyService = new KeyService();
        keyService.init();
        CryptoService cryptoService = new CryptoService(inputHandler,  fileService, storage, keyService);
        CommandRouter commandRouter = new CommandRouter(cryptoService, storage, fileService);
        CommandLine cmd = new CommandLine(inputHandler,  commandRouter);
        MenuBuilder menuBuilder = new MenuBuilder(cryptoService,cmd, storage, inputHandler, fileService);

        MenuItem rootMenu = menuBuilder.build();

        new Menu(inputHandler).listen(rootMenu);
    }
}