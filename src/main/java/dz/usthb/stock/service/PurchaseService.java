package dz.usthb.stock.service;

import java.util.List;
import java.util.Map;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.model.Purchase;
import dz.usthb.stock.model.Supplier;
import dz.usthb.stock.repository.Repository;

public class PurchaseService {
    private final Repository<Supplier> suppliers;
    private final Repository<Product> products;
    private final Repository<Purchase> purchases;
    private final StockOperations stock;

    public PurchaseService(Repository<Supplier> suppliers, Repository<Product> products, Repository<Purchase> purchases, StockOperations stock) {
        this.suppliers = suppliers;
        this.products = products;
        this.purchases = purchases;
        this.stock = stock;
    }

    public Purchase record(int supplierId, Map<Integer, Integer> quantitiesByProductId) {
        throw new UnsupportedOperationException("TODO PUR-1");
    }

    public List<Purchase> history() {
        throw new UnsupportedOperationException("TODO PUR-2");
    }

    public Purchase findById(int id) {
        throw new UnsupportedOperationException("TODO PUR-3");
    }
}
