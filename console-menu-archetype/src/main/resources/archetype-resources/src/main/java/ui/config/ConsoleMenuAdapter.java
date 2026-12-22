package ${package}.ui.config;

import io.github.tofa2021.core.MenuController;

public class ConsoleMenuAdapter implements ConsoleMenu {
    private final MenuController menuController;

    public ConsoleMenuAdapter(MenuController menuController) {
        this.menuController = menuController;
    }

    @Override
    public void start() {
        menuController.run();
    }
}
