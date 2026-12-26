package dz.usthb.stock.controller;

import dz.usthb.stock.service.SaleService;
import dz.usthb.stock.view.SaleView;
import dz.usthb.stock.view.menu.Menu;

/** GRASP Controller: interprets the user's requests and calls the service. */
public class SaleController {
    private final SaleView view;
    private final SaleService service;

    public SaleController(SaleView view, SaleService service) {
        this.view = view;
        this.service = service;
    }

    public Menu menu() {
        return new Menu("Sales", view.io())
                .add("New sale", this::create)
                .add("Sales history", this::history)
                .add("Sale details", this::details);
    }

    private void create() {
        throw new UnsupportedOperationException("TODO SAL-1");
    }

    private void history() {
        throw new UnsupportedOperationException("TODO SAL-2");
    }

    private void details() {
        throw new UnsupportedOperationException("TODO SAL-3");
    }
}
