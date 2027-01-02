package dz.usthb.stock.service;
import java.math.BigDecimal;
import dz.usthb.stock.model.Category;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.model.Supplier;
import dz.usthb.stock.repository.Repository;

public class InventoryService {
    private final Repository<Product> products;
    private final Repository<Category> categories;
    private final Repository<Supplier> suppliers;

    public InventoryService(Repository<Product> products, Repository<Category> categories, Repository<Supplier> suppliers) {
        this.products = products;
        this.categories = categories;
        this.suppliers = suppliers;
    }

    public InventorySummary summary() {
    	 long units = 0;
         long lowStock = 0;
         long outOfStock = 0;
         BigDecimal value = BigDecimal.ZERO;
         for (Product p : products.findAll()) {
             units += p.getQuantity();
             if (p.isLowStock()) lowStock++;
             if (p.isOutOfStock()) outOfStock++;
             value = value.add(p.stockValue());
         }
         return new InventorySummary(products.findAll().size(), categories.findAll().size(),
                 suppliers.findAll().size(), units, lowStock, outOfStock, value);
    }
}
