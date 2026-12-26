package dz.usthb.stock.view.menu;

import java.util.ArrayList;
import java.util.List;
import dz.usthb.stock.exception.DomainException;
import dz.usthb.stock.view.Io;

public class Menu implements MenuComponent {
    private final String label;
    private final Io io;
    private final List<MenuComponent> children = new ArrayList<>();

    public Menu(String label, Io io) {
        this.label = label;
        this.io = io;
    }

    public Menu add(MenuComponent child) {
        children.add(child);
        return this;
    }

    public Menu add(String childLabel, Runnable action) { return add(new MenuItem(childLabel, action)); }

    @Override public String label() { return label; }

    @Override public void run() {
        while (true) {
            io.print("\n=== " + label + " ===");
            for (int i = 0; i < children.size(); i++) io.print((i + 1) + ". " + children.get(i).label());
            io.print("0. Back / Exit");
            String choice = io.readLine("Choice: ");
            if (choice.equals("0")) return;
            select(choice);
        }
    }

    private void select(String choice) {
        for (int i = 0; i < children.size(); i++) {
            if (choice.equals(String.valueOf(i + 1))) {
                execute(children.get(i));
                return;
            }
        }
        io.print("Unknown choice.");
    }

    private void execute(MenuComponent child) {
        try {
            child.run();
        } catch (DomainException e) {
            io.print("Error: " + e.getMessage());
        } catch (UnsupportedOperationException e) {
            io.print("Not implemented yet: " + e.getMessage());
        }
    }
}
