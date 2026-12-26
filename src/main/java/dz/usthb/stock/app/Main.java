package dz.usthb.stock.app;

import java.util.List;
import java.util.NoSuchElementException;
import dz.usthb.stock.controller.CategoryController;
import dz.usthb.stock.controller.ProductController;
import dz.usthb.stock.controller.SupplierController;
import dz.usthb.stock.controller.StockController;
import dz.usthb.stock.controller.SaleController;
import dz.usthb.stock.controller.PurchaseController;
import dz.usthb.stock.controller.InventoryController;
import dz.usthb.stock.controller.ReportController;
import dz.usthb.stock.model.Category;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.model.Purchase;
import dz.usthb.stock.model.Sale;
import dz.usthb.stock.model.Supplier;
import dz.usthb.stock.repository.InMemoryRepository;
import dz.usthb.stock.repository.Repository;
import dz.usthb.stock.service.CategoryService;
import dz.usthb.stock.service.ProductService;
import dz.usthb.stock.service.SupplierService;
import dz.usthb.stock.service.StockService;
import dz.usthb.stock.service.SaleService;
import dz.usthb.stock.service.PurchaseService;
import dz.usthb.stock.service.InventoryService;
import dz.usthb.stock.service.report.InventoryReport;
import dz.usthb.stock.service.report.LowStockReport;
import dz.usthb.stock.service.report.OutOfStockReport;
import dz.usthb.stock.service.report.SalesReport;
import dz.usthb.stock.service.report.PurchaseReport;
import dz.usthb.stock.service.report.Report;
import dz.usthb.stock.view.ConsoleIo;
import dz.usthb.stock.view.InputReader;
import dz.usthb.stock.view.Io;
import dz.usthb.stock.view.LowStockAlert;
import dz.usthb.stock.view.CategoryView;
import dz.usthb.stock.view.ProductView;
import dz.usthb.stock.view.SupplierView;
import dz.usthb.stock.view.StockView;
import dz.usthb.stock.view.SaleView;
import dz.usthb.stock.view.PurchaseView;
import dz.usthb.stock.view.InventoryView;
import dz.usthb.stock.view.ReportView;
import dz.usthb.stock.view.menu.Menu;

/** Composition root: the only place that chooses concrete classes. */
public final class Main {
    private Main() { }

    public static void main(String[] args) {
        Io io = ConsoleIo.getInstance();
        try {
            buildMenu(io).run();
        } catch (NoSuchElementException endOfInput) {
            io.print("");
        }
        io.print("Goodbye.");
    }

    static Menu buildMenu(Io io) {
        InputReader input = new InputReader(io);

        Repository<Category> categories = new InMemoryRepository<>();
        Repository<Product> products = new InMemoryRepository<>();
        Repository<Supplier> suppliers = new InMemoryRepository<>();
        Repository<Sale> sales = new InMemoryRepository<>();
        Repository<Purchase> purchases = new InMemoryRepository<>();

        StockService stock = new StockService(products);
        stock.addObserver(new LowStockAlert(io));

        List<Report> reports = List.of(new InventoryReport(products), new LowStockReport(products),
                new OutOfStockReport(products), new SalesReport(sales), new PurchaseReport(purchases));

        return new Menu("Stock Management", io)
                .add(new ProductController(new ProductView(io, input),
                        new ProductService(products, categories)).menu())
                .add(new CategoryController(new CategoryView(io, input),
                        new CategoryService(categories, products)).menu())
                .add(new SupplierController(new SupplierView(io, input),
                        new SupplierService(suppliers, purchases, products)).menu())
                .add(new StockController(new StockView(io, input), stock, products).menu())
                .add(new SaleController(new SaleView(io, input),
                        new SaleService(products, sales, stock)).menu())
                .add(new PurchaseController(new PurchaseView(io, input),
                        new PurchaseService(suppliers, products, purchases, stock)).menu())
                .add(new InventoryController(new InventoryView(io, input),
                        new InventoryService(products, categories, suppliers)).menu())
                .add(new ReportController(new ReportView(io, input), reports).menu());
    }
}
