package dz.usthb.stock.service.report;

import dz.usthb.stock.model.Purchase;
import dz.usthb.stock.repository.Repository;

public class PurchaseReport implements Report {
    private final Repository<Purchase> purchases;

    public PurchaseReport(Repository<Purchase> purchases) { this.purchases = purchases; }

    @Override public String title() { return "Purchase report and total expenses"; }

    @Override public String generate() {
        var items = purchases.findAll();
        if (items.isEmpty()) return "No purchases recorded.\nTotal expenses: 0 DZD";
        java.math.BigDecimal total = java.math.BigDecimal.ZERO;
        StringBuilder text = new StringBuilder();
        for (Purchase purchase : items) {
            text.append("Purchase ").append(purchase.getId()).append(" | ").append(purchase.getDate())
                    .append(" | supplier: ").append(purchase.getSupplierName())
                    .append(" | total: ").append(purchase.total()).append(" DZD\n");
            total = total.add(purchase.total());
        }
        return text.append("Total expenses: ").append(total).append(" DZD").toString();
    }
}
