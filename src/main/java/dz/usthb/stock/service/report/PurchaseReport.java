package dz.usthb.stock.service.report;

import dz.usthb.stock.model.Purchase;
import dz.usthb.stock.repository.Repository;

public class PurchaseReport implements Report {
    private final Repository<Purchase> purchases;

    public PurchaseReport(Repository<Purchase> purchases) { this.purchases = purchases; }

    @Override public String title() { return "Purchase report and total expenses"; }

    @Override public String generate() {
        throw new UnsupportedOperationException("TODO RPT-3");
    }
}
