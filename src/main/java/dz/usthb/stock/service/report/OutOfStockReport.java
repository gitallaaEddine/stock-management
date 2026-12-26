package dz.usthb.stock.service.report;

import dz.usthb.stock.model.Product;
import dz.usthb.stock.repository.Repository;

public class OutOfStockReport implements Report {
    private final Repository<Product> products;

    public OutOfStockReport(Repository<Product> products) { this.products = products; }

    @Override public String title() { return "Out-of-stock products"; }

    @Override public String generate() {
        throw new UnsupportedOperationException("TODO RPT-1");
    }
}
