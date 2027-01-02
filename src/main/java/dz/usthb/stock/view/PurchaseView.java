package dz.usthb.stock.view;

import java.util.List;
import dz.usthb.stock.model.Purchase;
import dz.usthb.stock.model.TransactionLine;

/**
 * Input and display for this module only. Add methods here; no business rules.
 */
public class PurchaseView {
    private final Io io;
    private final InputReader input;

    public PurchaseView(Io io, InputReader input) {
        this.io = io;
        this.input = input;
    }

    public Io io() {
        return io;
    }

    public int readSupplierId() {
        return input.integer("Supplier ID", 1);
    }

    public int readPurchaseId() {
        return input.integer("Purchase ID", 1);
    }

    public int readProductId() {
        return input.integer("Product ID", 1);
    }

    public int readQuantity() {
        return input.integer("Quantity", 1);
    }

    public boolean addAnother() {
        return input.confirm("Add another product?");
    }

    public void showHistory(List<Purchase> purchases) {
        if (purchases.isEmpty()) {
            io.print("No purchases.");
            return;
        }
        for (Purchase purchase : purchases) {
            io.print("ID: " + purchase.getId()
                    + " | Date: " + purchase.getDate()
                    + " | Supplier: " + purchase.getSupplierName()
                    + " | Total: " + purchase.total());
        }
    }

    public void showDetails(Purchase purchase) {
        io.print("Supplier: " + purchase.getSupplierName());
        for (TransactionLine line : purchase.getLines()) {
            io.print("Product: " + line.productName()
                    + " | Quantity: " + line.quantity()
                    + " | Unit price: " + line.unitPrice()
                    + " | Subtotal: " + line.subtotal());
        }
        io.print("Total: " + purchase.total());
    }
}
