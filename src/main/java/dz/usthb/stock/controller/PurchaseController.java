package dz.usthb.stock.controller;

import java.util.LinkedHashMap;
import java.util.Map;
import dz.usthb.stock.model.Purchase;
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
        int supplierId = view.readSupplierId();
        Map<Integer, Integer> quantities = new LinkedHashMap<>();
        while (true) {
            int productId = view.readProductId();
            int quantity = view.readQuantity();
            quantities.merge(productId, quantity, (oldQuantity, newQuantity) -> {
                if (newQuantity > Integer.MAX_VALUE - oldQuantity) {
                    throw new dz.usthb.stock.exception.ValidationException("Quantity is too large");
                }
                return oldQuantity + newQuantity;
            });
            if (!view.addAnother()) break;
        }
        Purchase purchase = service.record(supplierId, quantities);
        view.showDetails(purchase);
    }

    private void history() {
        view.showHistory(service.history());
    }

    private void details() {
        int id = view.readPurchaseId();
        view.showDetails(service.findById(id));
    }
}
