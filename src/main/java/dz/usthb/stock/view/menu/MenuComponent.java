package dz.usthb.stock.view.menu;

/** Composite pattern: a menu entry is an action or a whole sub-menu. */
public interface MenuComponent {
    String label();
    void run();
}
