package dz.usthb.stock.view.menu;

public record MenuItem(String label, Runnable action) implements MenuComponent {
    @Override public void run() { action.run(); }
}
