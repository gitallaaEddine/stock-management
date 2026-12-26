package dz.usthb.stock.controller;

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
        throw new UnsupportedOperationException("TODO STK-1");
    }

    private void remove() {
        throw new UnsupportedOperationException("TODO STK-1");
    }

    private void quantities() {
        throw new UnsupportedOperationException("TODO STK-2");
    }

    private void history() {
        throw new UnsupportedOperationException("TODO STK-2");
    }

    private void lowStock() {
        throw new UnsupportedOperationException("TODO STK-4");
    }

    private void outOfStock() {
        throw new UnsupportedOperationException("TODO STK-4");
    }
}
