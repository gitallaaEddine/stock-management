package dz.usthb.stock.view;

import java.time.format.DateTimeFormatter;
import java.util.List;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.model.StockMovement;

/** Input and display for this module only. Add methods here; no business rules. */
public class StockView {
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private final Io io;
    private final InputReader input;

    public StockView(Io io, InputReader input) {
        this.io = io;
        this.input = input;
    }

    public Io io() { return io; }

    public int readProductId() { return input.integer("Product ID", 1); }

    public int readQuantity() { return input.integer("Quantity", 1); }

    public void showMessage(String message) { io.print(message); }

    public void showProducts(List<Product> products, String emptyMessage) {
        if (products.isEmpty()) io.print(emptyMessage);
        for (Product p : products) {
            io.print(p.getId() + " | " + p.getName() + " | quantity: " + p.getQuantity());
        }
    }

    public void showMovements(List<StockMovement> movements) {
        if (movements.isEmpty()) io.print("No stock movements yet.");
        for (StockMovement m : movements) {
            io.print(m.date().format(DATE) + " | " + m.productName() + " | " + m.type()
                    + " | " + m.reason() + " | " + m.quantity());
        }
    }
}
