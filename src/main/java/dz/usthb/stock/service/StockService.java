package dz.usthb.stock.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import dz.usthb.stock.model.MovementReason;
import dz.usthb.stock.model.MovementType;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.model.StockMovement;
import dz.usthb.stock.observer.StockObserver;
import dz.usthb.stock.repository.Repository;

public class StockService implements StockOperations {
    private final Repository<Product> products;
    private final List<StockMovement> movements = new ArrayList<>();
    private final List<StockObserver> observers = new ArrayList<>();

    public StockService(Repository<Product> products) {
        this.products = products;
    }

    public void addObserver(StockObserver observer) {
        observers.add(observer);
    }

    public List<StockMovement> history() {
        return List.copyOf(movements);
    }

    public List<Product> lowStock() {
        return products.findAll().stream().filter(Product::isLowStock).toList();
    }

    public List<Product> outOfStock() {
        return products.findAll().stream().filter(Product::isOutOfStock).toList();
    }

    @Override public void addStock(int productId, int quantity, MovementReason reason) {
        Product product = products.getById(productId);
        product.increaseStock(quantity);
        changed(product, MovementType.IN, reason, quantity);
    }

    @Override public void removeStock(int productId, int quantity, MovementReason reason) {
        Product product = products.getById(productId);
        product.decreaseStock(quantity);
        changed(product, MovementType.OUT, reason, quantity);
    }

    /** Records the movement and warns the observers, only after a successful change. */
    private void changed(Product product, MovementType type, MovementReason reason, int quantity) {
        movements.add(new StockMovement(product.getId(), product.getName(), type, reason,
                quantity, LocalDateTime.now()));
        observers.forEach(observer -> observer.onStockChanged(product));
    }
}
