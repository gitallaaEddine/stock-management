package dz.usthb.stock.controller;

import dz.usthb.stock.service.SupplierService;
import dz.usthb.stock.view.SupplierView;
import dz.usthb.stock.view.menu.Menu;

/** GRASP Controller: interprets the user's requests and calls the service. */
public class SupplierController {
    private final SupplierView view;
    private final SupplierService service;

    public SupplierController(SupplierView view, SupplierService service) {
        this.view = view;
        this.service = service;
    }

    public Menu menu() {
        return new Menu("Suppliers", view.io())
                .add("Add supplier", this::add)
                .add("Update supplier", this::update)
                .add("Delete supplier", this::delete)
                .add("List suppliers", this::list)
                .add("Search supplier", this::search)
                .add("Products of a supplier", this::products);
    }

    private void add() {
        throw new UnsupportedOperationException("TODO SUP-1");
    }

    private void update() {
        throw new UnsupportedOperationException("TODO SUP-2");
    }

    private void delete() {
        throw new UnsupportedOperationException("TODO SUP-2");
    }

    private void list() {
        throw new UnsupportedOperationException("TODO SUP-1");
    }

    private void search() {
        throw new UnsupportedOperationException("TODO SUP-3");
    }

    private void products() {
        throw new UnsupportedOperationException("TODO SUP-4");
    }
}
