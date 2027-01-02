package dz.usthb.stock.service;

import java.util.List;
import java.util.Map;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.model.Purchase;
import dz.usthb.stock.model.Supplier;
import dz.usthb.stock.model.MovementReason;
import dz.usthb.stock.exception.ValidationException;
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
        if (quantitiesByProductId == null || quantitiesByProductId.isEmpty()) {
            throw new ValidationException("A purchase must contain at least one product");
        }

        Supplier supplier = suppliers.getById(supplierId);
        for (Map.Entry<Integer, Integer> entry : quantitiesByProductId.entrySet()) {
            Integer productId = entry.getKey();
            Integer quantity = entry.getValue();
            if (productId == null) throw new ValidationException("Product ID must not be empty");
            Product product = products.getById(productId);
            if (quantity == null || quantity <= 0) {
                throw new ValidationException("Quantity must be greater than 0");
            }
            if (quantity > Integer.MAX_VALUE - product.getQuantity()) {
                throw new ValidationException("Quantity is too large");
            }
        }

        int id = 1;
        for (Purchase purchase : purchases.findAll()) {
            if (purchase.getId() >= id) id = purchase.getId() + 1;
        }

        Purchase purchase = new Purchase(id, supplier);
        for (Map.Entry<Integer, Integer> entry : quantitiesByProductId.entrySet()) {
            Product product = products.getById(entry.getKey());
            purchase.addLine(product, entry.getValue());
        }
        for (Map.Entry<Integer, Integer> entry : quantitiesByProductId.entrySet()) {
            stock.addStock(entry.getKey(), entry.getValue(), MovementReason.PURCHASE);
        }
        purchases.add(purchase);
        return purchase;
    }

    public List<Purchase> history() {
        return List.copyOf(purchases.findAll());
    }

    public Purchase findById(int id) {
        return purchases.getById(id);
    }
}
