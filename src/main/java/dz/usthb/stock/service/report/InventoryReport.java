package dz.usthb.stock.service.report;

import dz.usthb.stock.model.Product;
import dz.usthb.stock.repository.Repository;

public class InventoryReport implements Report {
    private final Repository<Product> products;

    public InventoryReport(Repository<Product> products) { this.products = products; }

    @Override public String title() { return "Inventory report"; }

    @Override public String generate() {
        throw new UnsupportedOperationException("TODO RPT-1");
    }
}
