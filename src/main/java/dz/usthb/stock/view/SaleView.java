package dz.usthb.stock.view;

import java.time.format.DateTimeFormatter;
import java.util.List;
import dz.usthb.stock.model.Sale;
import dz.usthb.stock.model.TransactionLine;

/** Input and display for this module only. Add methods here; no business rules. */
public class SaleView {
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private final Io io;
    private final InputReader input;

    public SaleView(Io io, InputReader input) {
        this.io = io;
        this.input = input;
    }

    public Io io() { return io; }

    public int readProductId() { return input.integer("Product ID", 1); }

    public int readQuantity() { return input.integer("Quantity", 1); }

    public int readSaleId() { return input.integer("Sale ID", 1); }

    public boolean askAnother() { return input.confirm("Add another product?"); }

    public void showCreated(Sale sale) {
        io.print("Sale " + sale.getId() + " saved. Total: " + sale.total() + " DZD");
    }

    public void showHistory(List<Sale> sales) {
        if (sales.isEmpty()) io.print("No sales yet.");
        for (Sale s : sales) {
            io.print(s.getId() + " | " + s.getDate().format(DATE) + " | lines: "
                    + s.getLines().size() + " | total: " + s.total() + " DZD");
        }
    }

    public void showDetails(Sale sale) {
        io.print("Sale " + sale.getId() + " | " + sale.getDate().format(DATE));
        for (TransactionLine line : sale.getLines()) {
            io.print(line.productName() + " | " + line.quantity() + " x " + line.unitPrice()
                    + " = " + line.subtotal() + " DZD");
        }
        io.print("Total: " + sale.total() + " DZD");
    }
}
