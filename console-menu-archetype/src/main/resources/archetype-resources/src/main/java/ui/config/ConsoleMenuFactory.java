package ${package}.ui.config;

import io.github.tofa2021.core.MenuBuilder;
import io.github.tofa2021.core.MenuControllerFactory;
import io.github.tofa2021.core.node.Node;

public class ConsoleMenuFactory {
    public ConsoleMenu create() {
        return new ConsoleMenuAdapter(new MenuControllerFactory().createSystemInEnglish(createRoot()));
    }

    private Node createRoot() {
        return MenuBuilder.menu("")
                .action("Greet", () -> System.out.println("Hello"))
                .build();
    }
}
