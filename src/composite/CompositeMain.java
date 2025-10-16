package composite;

public class CompositeMain {
    public static void main(String[] args) {
        Menu fileMenu = new Menu("File");
        fileMenu.add(new MenuItem("New", 0));
        fileMenu.add(new MenuItem("Open", 0));
        fileMenu.add(new MenuItem("Exit", 0));

        Menu editMenu = new Menu("Edit");
        editMenu.add(new MenuItem("Copy", 0));
        editMenu.add(new MenuItem("Paste", 0));

        Menu mainMenu = new Menu("Main");
        mainMenu.add(fileMenu);
        mainMenu.add(editMenu);

        mainMenu.print("  ");

        int count = countItems(mainMenu);
        System.out.println("Общее количество пунктов: " + count);
    }

    private static int countItems(MenuComponent menu) {
        int count = 0;
        if (menu instanceof Menu menuComponent) {
            for (MenuComponent component : menuComponent.components) {
                count += countItems(component);
            }
        } else {
            count = 1;
        }
        return count;
    }
}
