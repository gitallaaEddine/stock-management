package dz.usthb.stock.model;

import java.math.BigDecimal;
import dz.usthb.stock.exception.InsufficientStockException;
import dz.usthb.stock.exception.ValidationException;

/** Information Expert for everything about one product and its stock level. */
public class Product implements Identifiable {
    private final int id;
    private String name;
    private String description;
    private int categoryId;
    private BigDecimal purchasePrice;
    private BigDecimal sellingPrice;
    private int quantity;
    private int minimumStock;

    public Product(int id, String name, String description, int categoryId,
                   BigDecimal purchasePrice, BigDecimal sellingPrice, int quantity, int minimumStock) {
        this.id = Check.positive(id, "Product ID");
        this.quantity = Check.notNegative(quantity, "Quantity");
        update(name, description, categoryId, purchasePrice, sellingPrice, minimumStock);
    }

    /** Quantity is not updated here: it only changes through stock movements. */
    public void update(String name, String description, int categoryId,
                       BigDecimal purchasePrice, BigDecimal sellingPrice, int minimumStock) {
        String n = Check.notBlank(name, "Product name");
        int c = Check.positive(categoryId, "Category ID");
        BigDecimal buy = Check.notNegative(purchasePrice, "Purchase price");
        BigDecimal sell = Check.notNegative(sellingPrice, "Selling price");
        int min = Check.notNegative(minimumStock, "Minimum stock");
        this.name = n;
        this.description = description == null ? "" : description.trim();
        this.categoryId = c;
        this.purchasePrice = buy;
        this.sellingPrice = sell;
        this.minimumStock = min;
    }

    public void increaseStock(int amount) {
        Check.positive(amount, "Quantity");
        if (amount > Integer.MAX_VALUE - quantity) throw new ValidationException("Quantity is too large");
        quantity += amount;
    }

    public void decreaseStock(int amount) {
        Check.positive(amount, "Quantity");
        if (amount > quantity) {
            throw new InsufficientStockException(name + ": requested " + amount + ", available " + quantity);
        }
        quantity -= amount;
    }

    public boolean isOutOfStock() { return quantity == 0; }
    public boolean isLowStock() { return quantity > 0 && quantity <= minimumStock; }
    public BigDecimal stockValue() { return purchasePrice.multiply(BigDecimal.valueOf(quantity)); }

    @Override public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getCategoryId() { return categoryId; }
    public BigDecimal getPurchasePrice() { return purchasePrice; }
    public BigDecimal getSellingPrice() { return sellingPrice; }
    public int getQuantity() { return quantity; }
    public int getMinimumStock() { return minimumStock; }
}
