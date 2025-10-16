package composite;

import java.util.ArrayList;
import java.util.List;

public class Menu implements MenuComponent {
    private String name;
    protected List<MenuComponent> components = new ArrayList<>();

    public Menu(String name) {
        this.name = name;
    }

    public void add(MenuComponent component) {
        components.add(component);
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + name + ":");
        for (MenuComponent component : components) {
            component.print(indent + "  ");
        }
    }
}
