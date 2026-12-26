package dz.usthb.stock.controller;

import dz.usthb.stock.service.PurchaseService;
import dz.usthb.stock.view.PurchaseView;
import dz.usthb.stock.view.menu.Menu;

/** GRASP Controller: interprets the user's requests and calls the service. */
public class PurchaseController {
    private final PurchaseView view;
    private final PurchaseService service;

    public PurchaseController(PurchaseView view, PurchaseService service) {
        this.view = view;
        this.service = service;
    }

    public Menu menu() {
        return new Menu("Purchases", view.io())
                .add("Record purchase", this::record)
                .add("Purchase history", this::history)
                .add("Purchase details", this::details);
    }

    private void record() {
        throw new UnsupportedOperationException("TODO PUR-1");
    }

    private void history() {
        throw new UnsupportedOperationException("TODO PUR-2");
    }

    private void details() {
        throw new UnsupportedOperationException("TODO PUR-3");
    }
}
