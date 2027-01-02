package dz.usthb.stock.view;

import java.util.List;
import java.math.BigDecimal;
import dz.usthb.stock.model.Product;

/** Input and display for this module only. Add methods here; no business rules. */
public class ProductView {
    private final Io io;
    private final InputReader input;

    public ProductView(Io io, InputReader input) {
        this.io = io;
        this.input = input;
    }

    public Io io() { return io; }

    public int readId() {
        return input.integer("Product ID", 1);
    }

    public String readSearchTerm() {
        return input.text("ID or name");
    }

    public String readDescription() {
        return input.optionalText("Description");
    }

    public Product readProduct() {
        int id = readId();
        String name = input.text("Name");
        String description = readDescription();
        int categoryId = input.integer("Category ID", 1);
        BigDecimal purchasePrice = input.money("Purchase price");
        BigDecimal sellingPrice = input.money("Selling price");
        int quantity = input.integer("Quantity", 0);
        int minimumStock = input.integer("Minimum stock", 0);
        return new Product(id, name, description, categoryId, purchasePrice,
                sellingPrice, quantity, minimumStock);
    }

    public String readName() {
        return input.text("Name");
    }

    public int readCategoryId() {
        return input.integer("Category ID", 1);
    }

    public BigDecimal readPurchasePrice() {
        return input.money("Purchase price");
    }

    public BigDecimal readSellingPrice() {
        return input.money("Selling price");
    }

    public int readMinimumStock() {
        return input.integer("Minimum stock", 0);
    }

    public boolean confirmDelete() {
        return input.confirm("Delete this product?");
    }

    public void showList(List<Product> products) {
        if (products.isEmpty()) {
            io.print("No products.");
            return;
        }
        for (Product product : products) {
            io.print("ID: " + product.getId()
                    + " | Name: " + product.getName()
                    + " | Selling price: " + product.getSellingPrice()
                    + " | Quantity: " + product.getQuantity());
        }
    }

    public void showDetails(Product product, String categoryName) {
        io.print("ID: " + product.getId());
        io.print("Name: " + product.getName());
        io.print("Description: " + product.getDescription());
        io.print("Category: " + categoryName);
        io.print("Purchase price: " + product.getPurchasePrice());
        io.print("Selling price: " + product.getSellingPrice());
        io.print("Quantity: " + product.getQuantity());
        io.print("Minimum stock: " + product.getMinimumStock());
    }

    public void showNoMatches() {
        io.print("No matching products.");
    }
}
