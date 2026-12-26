package dz.usthb.stock.observer;

import dz.usthb.stock.model.Product;

public interface StockObserver {
    void onStockChanged(Product product);
}
