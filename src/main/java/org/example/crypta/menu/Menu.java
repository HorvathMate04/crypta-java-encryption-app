package org.example.crypta.menu;

import org.example.crypta.util.InputHandler;
import java.util.List;

public class Menu {
    private final InputHandler inputHandler;

    public Menu(InputHandler inputHandler) {
        this.inputHandler = inputHandler;
    }

    public void listen(MenuItem root) {
        MenuItem current = root;
        while (true) {
            this.printMenu(current);

            int choice = inputHandler.readInt()-1;

            if (choice < 0 || choice > current.getChildren().size()) {
                System.err.println("Nem létező menüpont. Használja a menüpontok indexét");
                continue;
            }

            if (choice == current.getChildren().size()) {
                if (current.getParent() != null) {
                    current = current.getParent();
                } else if (current.getId().equals("root")) {
                    System.exit(0);
                }
                continue;
            }

            MenuItem selected = current.getChildren().get(choice);
            if (selected.hasChildren()) {
                current = selected;
                continue;
            }

            if (selected.hasAction()) {
                selected.getAction().run();
            }
        }
    }

    private void printMenu(MenuItem root) {
        List<MenuItem> children = root.getChildren();
        int count = 1;
        System.out.println(root.getTitle());
        for(MenuItem child : children) {
            System.out.println("\t" + count + ". " + child.getTitle());
            count++;
        }
        System.out.println("\t" + count + (root.getId().equals("root")? ". Kilépés": ". Vissza"));
    }
}
