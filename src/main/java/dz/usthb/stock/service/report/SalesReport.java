package dz.usthb.stock.service.report;

import dz.usthb.stock.model.Sale;
import dz.usthb.stock.repository.Repository;

public class SalesReport implements Report {
    private final Repository<Sale> sales;

    public SalesReport(Repository<Sale> sales) { this.sales = sales; }

    @Override public String title() { return "Sales report and total revenue"; }

    @Override public String generate() {
        var items = sales.findAll();
        if (items.isEmpty()) return "No sales recorded.\nTotal revenue: 0 DZD";
        java.math.BigDecimal total = java.math.BigDecimal.ZERO;
        StringBuilder text = new StringBuilder();
        for (Sale sale : items) {
            text.append("Sale ").append(sale.getId()).append(" | ").append(sale.getDate())
                    .append(" | total: ").append(sale.total()).append(" DZD\n");
            total = total.add(sale.total());
        }
        return text.append("Total revenue: ").append(total).append(" DZD").toString();
    }
}
