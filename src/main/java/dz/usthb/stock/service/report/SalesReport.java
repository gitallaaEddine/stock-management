package dz.usthb.stock.service.report;

import dz.usthb.stock.model.Sale;
import dz.usthb.stock.repository.Repository;

public class SalesReport implements Report {
    private final Repository<Sale> sales;

    public SalesReport(Repository<Sale> sales) { this.sales = sales; }

    @Override public String title() { return "Sales report and total revenue"; }

    @Override public String generate() {
        throw new UnsupportedOperationException("TODO RPT-2");
    }
}
