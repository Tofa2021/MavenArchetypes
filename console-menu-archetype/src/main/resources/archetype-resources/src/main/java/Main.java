package ${package};

import ${package}.ui.config.ConsoleMenu;
import ${package}.ui.config.ConsoleMenuFactory;

public class Main {
    public static void main(String[] args) {
        ConsoleMenuFactory consoleMenuFactory = new ConsoleMenuFactory();
        ConsoleMenu consoleMenu = consoleMenuFactory.create();
        consoleMenu.start();
    }
}
