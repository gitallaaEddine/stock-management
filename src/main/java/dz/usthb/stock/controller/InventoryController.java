package dz.usthb.stock.controller;

import dz.usthb.stock.service.InventoryService;
import dz.usthb.stock.view.InventoryView;
import dz.usthb.stock.view.menu.Menu;

/** GRASP Controller: interprets the user's requests and calls the service. */
public class InventoryController {
    private final InventoryView view;
    private final InventoryService service;

    public InventoryController(InventoryView view, InventoryService service) {
        this.view = view;
        this.service = service;
    }

    public Menu menu() {
        return new Menu("Inventory overview", view.io())
                .add("Show overview", this::overview);
    }

    private void overview() {
        throw new UnsupportedOperationException("TODO INV-2");
    }
}
