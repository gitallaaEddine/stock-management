package dz.usthb.stock.service;

import java.util.List;
import dz.usthb.stock.model.MovementReason;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.model.StockMovement;
import dz.usthb.stock.observer.StockObserver;
import dz.usthb.stock.repository.Repository;

public class StockService implements StockOperations {
    private final Repository<Product> products;

    public StockService(Repository<Product> products) {
        this.products = products;
    }

    public void addObserver(StockObserver observer) {
        // TODO STK-3: keep the observer
    }

    public List<StockMovement> history() {
        throw new UnsupportedOperationException("TODO STK-2");
    }

    public List<Product> lowStock() {
        throw new UnsupportedOperationException("TODO STK-4");
    }

    public List<Product> outOfStock() {
        throw new UnsupportedOperationException("TODO STK-4");
    }

    @Override public void addStock(int productId, int quantity, MovementReason reason) {
        throw new UnsupportedOperationException("TODO STK-1");
    }

    @Override public void removeStock(int productId, int quantity, MovementReason reason) {
        throw new UnsupportedOperationException("TODO STK-1");
    }
}
