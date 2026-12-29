package dz.usthb.stock.service.report;

import dz.usthb.stock.model.Product;
import dz.usthb.stock.repository.Repository;

public class OutOfStockReport implements Report {
    private final Repository<Product> products;

    public OutOfStockReport(Repository<Product> products) { this.products = products; }

    @Override public String title() { return "Out-of-stock products"; }

    @Override public String generate() {
        var items = products.findAll().stream().filter(Product::isOutOfStock).toList();
        if (items.isEmpty()) return "No out-of-stock products.";
        StringBuilder text = new StringBuilder();
        for (Product p : items) text.append(p.getId()).append(" | ").append(p.getName()).append('\n');
        return text.toString().stripTrailing();
    }
}
