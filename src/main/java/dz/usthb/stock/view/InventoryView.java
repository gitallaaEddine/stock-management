package dz.usthb.stock.view;
import java.math.RoundingMode;
import dz.usthb.stock.service.InventorySummary;
/** Input and display for this module only. Add methods here; no business rules. */
public class InventoryView {
    private final Io io;
    private final InputReader input;

    public InventoryView(Io io, InputReader input) {
        this.io = io;
        this.input = input;
    }

    public Io io() { return io; }
    public void showSummary(InventorySummary s) {
        io.print("Products: " + s.products());
        io.print("Categories: " + s.categories());
        io.print("Suppliers: " + s.suppliers());
        io.print("Units in stock: " + s.units());
        io.print("Low stock: " + s.lowStock());
        io.print("Out of stock: " + s.outOfStock());
        io.print("Total value: " + s.value().setScale(2, RoundingMode.HALF_UP) + " DZD");
    }
}
