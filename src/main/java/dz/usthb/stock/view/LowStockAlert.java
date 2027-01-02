package dz.usthb.stock.view;

import dz.usthb.stock.model.Product;
import dz.usthb.stock.observer.StockObserver;

/** Observer: warns the user when a product becomes low or out of stock. */
public class LowStockAlert implements StockObserver {
    private final Io io;

    public LowStockAlert(Io io) { this.io = io; }

    @Override public void onStockChanged(Product product) {
        if (product.isOutOfStock()) {
            io.print("Warning: " + product.getName() + " is out of stock.");
        } else if (product.isLowStock()) {
            io.print("Warning: " + product.getName() + " is low: " + product.getQuantity() + " left.");
        }
    }
}
