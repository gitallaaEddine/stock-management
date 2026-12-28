package dz.usthb.stock.view;

import java.util.List;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.model.Supplier;


public class SupplierView {
    private final Io io;
    private final InputReader input;

    public SupplierView(Io io, InputReader input) {
        this.io = io;
        this.input = input;
    }

    public Io io() { return io; }

    public int readId() { return input.integer("Supplier ID", 1); }

    public String readText(String label) { return input.text(label); }
    public boolean confirm(String question) { return input.confirm(question); }
    public void showMessage(String message) { io.print(message); }
    public void showProducts(List<Product> products) {
        if (products.isEmpty()) {
            io.print("No products for this supplier.");
            return;
        }
        for (Product p : products) {
            io.print(p.getId() + " | " + p.getName());
        }
    }
    public void showSuppliers(List<Supplier> suppliers) {
        if (suppliers.isEmpty()) {
            io.print("No suppliers found.");
            return;
        }
        for (Supplier s : suppliers) {
            io.print(s.getId() + " | " + s.getName() + " | " + s.getPhone()
                    + " | " + s.getEmail() + " | " + s.getAddress());
        }
    }
}