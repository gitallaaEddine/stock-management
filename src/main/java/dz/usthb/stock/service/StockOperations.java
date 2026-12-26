package dz.usthb.stock.service;

import dz.usthb.stock.model.MovementReason;

/** ISP: sales and purchases only need to move stock. */
public interface StockOperations {
    void addStock(int productId, int quantity, MovementReason reason);
    void removeStock(int productId, int quantity, MovementReason reason);
}
