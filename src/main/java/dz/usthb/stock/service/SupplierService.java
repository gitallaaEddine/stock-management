package dz.usthb.stock.service;

import java.util.List;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.model.Purchase;
import dz.usthb.stock.model.Supplier;
import dz.usthb.stock.repository.Repository;

public class SupplierService {
    private final Repository<Supplier> suppliers;
    private final Repository<Purchase> purchases;
    private final Repository<Product> products;

    public SupplierService(Repository<Supplier> suppliers, Repository<Purchase> purchases, Repository<Product> products) {
        this.suppliers = suppliers;
        this.purchases = purchases;
        this.products = products;
    }

    public void add(Supplier supplier) {
        throw new UnsupportedOperationException("TODO SUP-1");
    }

    public void update(int id, String name, String phone, String email, String address) {
        throw new UnsupportedOperationException("TODO SUP-2");
    }

    public void delete(int id) {
        throw new UnsupportedOperationException("TODO SUP-2");
    }

    public List<Supplier> findAll() {
        throw new UnsupportedOperationException("TODO SUP-1");
    }

    public List<Supplier> search(String term) {
        throw new UnsupportedOperationException("TODO SUP-3");
    }

    public List<Product> productsOf(int supplierId) {
        throw new UnsupportedOperationException("TODO SUP-4");
    }
}
