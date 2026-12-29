package dz.usthb.stock.service.report;

import dz.usthb.stock.model.Product;
import dz.usthb.stock.repository.Repository;

public class InventoryReport implements Report {
    private final Repository<Product> products;

    public InventoryReport(Repository<Product> products) { this.products = products; }

    @Override public String title() { return "Inventory report"; }

    @Override public String generate() {
        var items = products.findAll();
        if (items.isEmpty()) return "No products in inventory.";
        StringBuilder text = new StringBuilder();
        java.math.BigDecimal total = java.math.BigDecimal.ZERO;
        for (Product product : items) {
            var value = product.stockValue();
            total = total.add(value);
            text.append(product.getId()).append(" | ").append(product.getName())
                    .append(" | quantity: ").append(product.getQuantity())
                    .append(" | value: ").append(value).append(" DZD\n");
        }
        return text.append("Total inventory value: ").append(total).append(" DZD").toString();
    }
}
