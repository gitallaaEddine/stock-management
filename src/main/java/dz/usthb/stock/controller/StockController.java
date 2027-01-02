package dz.usthb.stock.controller;

import dz.usthb.stock.model.MovementReason;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.repository.Repository;
import dz.usthb.stock.service.StockService;
import dz.usthb.stock.view.StockView;
import dz.usthb.stock.view.menu.Menu;

/** GRASP Controller: interprets the user's requests and calls the service. */
public class StockController {
    private final StockView view;
    private final StockService service;
    private final Repository<Product> products;

    public StockController(StockView view, StockService service, Repository<Product> products) {
        this.view = view;
        this.service = service;
        this.products = products;
    }

    public Menu menu() {
        return new Menu("Stock", view.io())
                .add("Add stock", this::add)
                .add("Remove stock", this::remove)
                .add("Current quantities", this::quantities)
                .add("Movement history", this::history)
                .add("Low-stock products", this::lowStock)
                .add("Out-of-stock products", this::outOfStock);
    }

    private void add() {
        int id = view.readProductId();
        service.addStock(id, view.readQuantity(), MovementReason.MANUAL);
        view.showMessage("Stock added.");
    }

    private void remove() {
        int id = view.readProductId();
        service.removeStock(id, view.readQuantity(), MovementReason.MANUAL);
        view.showMessage("Stock removed.");
    }

    private void quantities() {
        view.showProducts(products.findAll(), "No products yet.");
    }

    private void history() {
        view.showMovements(service.history());
    }

    private void lowStock() {
        view.showProducts(service.lowStock(), "No low-stock products.");
    }

    private void outOfStock() {
        view.showProducts(service.outOfStock(), "No out-of-stock products.");
    }
}
