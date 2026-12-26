package dz.usthb.stock.service;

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
        throw new UnsupportedOperationException("TODO INV-1");
    }
}
