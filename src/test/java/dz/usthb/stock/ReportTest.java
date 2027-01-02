package dz.usthb.stock;

import static org.junit.jupiter.api.Assertions.assertTrue;

import dz.usthb.stock.model.Category;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.model.Purchase;
import dz.usthb.stock.model.Sale;
import dz.usthb.stock.model.Supplier;
import dz.usthb.stock.repository.InMemoryRepository;
import dz.usthb.stock.service.report.InventoryReport;
import dz.usthb.stock.service.report.LowStockReport;
import dz.usthb.stock.service.report.OutOfStockReport;
import dz.usthb.stock.service.report.PurchaseReport;
import dz.usthb.stock.service.report.SalesReport;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class ReportTest {
    private Product product(int id, String name, int quantity, int minimum,
                            String purchasePrice, String sellingPrice) {
        return new Product(id, name, "", 1, new BigDecimal(purchasePrice),
                new BigDecimal(sellingPrice), quantity, minimum);
    }

    @Test void inventoryReportIncludesProductValuesAndTotal() {
        var products = new InMemoryRepository<Product>();
        products.add(product(1, "Mouse", 2, 1, "10", "20"));
        products.add(product(2, "Keyboard", 3, 1, "5", "8"));
        String report = new InventoryReport(products).generate();
        assertTrue(report.contains("Mouse"));
        assertTrue(report.contains("quantity: 2"));
        assertTrue(report.contains("value: 20"));
        assertTrue(report.contains("Total inventory value: 35"));
    }

    @Test void stockReportsUseDomainDefinitions() {
        var products = new InMemoryRepository<Product>();
        products.add(product(1, "Low", 1, 2, "1", "2"));
        products.add(product(2, "Empty", 0, 2, "1", "2"));
        products.add(product(3, "Enough", 5, 2, "1", "2"));
        assertTrue(new LowStockReport(products).generate().contains("Low"));
        assertTrue(!new LowStockReport(products).generate().contains("Empty"));
        assertTrue(new OutOfStockReport(products).generate().contains("Empty"));
        assertTrue(!new OutOfStockReport(products).generate().contains("Low"));
    }

    @Test void salesReportIncludesSalesAndRevenue() {
        var sales = new InMemoryRepository<Sale>();
        Sale sale = new Sale(1);
        sale.addLine(product(1, "Mouse", 5, 1, "10", "20"), 2);
        sales.add(sale);
        String report = new SalesReport(sales).generate();
        assertTrue(report.contains("Sale 1"));
        assertTrue(report.contains("total: 40"));
        assertTrue(report.contains("Total revenue: 40"));
    }

    @Test void purchaseReportIncludesSupplierAndExpenses() {
        var purchases = new InMemoryRepository<Purchase>();
        Supplier supplier = new Supplier(1, "Acme", "+12345678", "a@b.com", "Address");
        Purchase purchase = new Purchase(1, supplier);
        purchase.addLine(product(1, "Mouse", 5, 1, "10", "20"), 3);
        purchases.add(purchase);
        String report = new PurchaseReport(purchases).generate();
        assertTrue(report.contains("Purchase 1"));
        assertTrue(report.contains("supplier: Acme"));
        assertTrue(report.contains("total: 30"));
        assertTrue(report.contains("Total expenses: 30"));
    }

    @Test void emptyReportsGiveClearMessages() {
        assertTrue(new InventoryReport(new InMemoryRepository<>()).generate().contains("No products"));
        assertTrue(new LowStockReport(new InMemoryRepository<>()).generate().contains("No low-stock"));
        assertTrue(new OutOfStockReport(new InMemoryRepository<>()).generate().contains("No out-of-stock"));
        assertTrue(new SalesReport(new InMemoryRepository<>()).generate().contains("No sales"));
        assertTrue(new PurchaseReport(new InMemoryRepository<>()).generate().contains("No purchases"));
    }
}
