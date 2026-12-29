package dz.usthb.stock.service.report;

import dz.usthb.stock.model.Product;
import dz.usthb.stock.repository.Repository;

public class LowStockReport implements Report {
    private final Repository<Product> products;

    public LowStockReport(Repository<Product> products) { this.products = products; }

    @Override public String title() { return "Low-stock products"; }

    @Override public String generate() {
        var items = products.findAll().stream().filter(Product::isLowStock).toList();
        if (items.isEmpty()) return "No low-stock products.";
        StringBuilder text = new StringBuilder();
        for (Product p : items) text.append(p.getId()).append(" | ").append(p.getName())
                .append(" | quantity: ").append(p.getQuantity()).append(" | minimum: ")
                .append(p.getMinimumStock()).append('\n');
        return text.toString().stripTrailing();
    }
}
