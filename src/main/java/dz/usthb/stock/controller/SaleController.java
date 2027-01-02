package dz.usthb.stock.controller;

import java.util.LinkedHashMap;
import java.util.Map;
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
        Map<Integer, Integer> quantities = new LinkedHashMap<>();
        do {
            int id = view.readProductId();
            // The same product typed twice becomes one line (capped to avoid int overflow).
            quantities.merge(id, view.readQuantity(),
                    (a, b) -> (int) Math.min((long) a + b, Integer.MAX_VALUE));
        } while (view.askAnother());
        view.showCreated(service.create(quantities));
    }

    private void history() {
        view.showHistory(service.history());
    }

    private void details() {
        view.showDetails(service.findById(view.readSaleId()));
    }
}
