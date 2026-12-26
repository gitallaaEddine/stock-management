package dz.usthb.stock.service;

import java.util.List;
import java.util.Map;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.model.Sale;
import dz.usthb.stock.repository.Repository;

public class SaleService {
    private final Repository<Product> products;
    private final Repository<Sale> sales;
    private final StockOperations stock;

    public SaleService(Repository<Product> products, Repository<Sale> sales, StockOperations stock) {
        this.products = products;
        this.sales = sales;
        this.stock = stock;
    }

    public Sale create(Map<Integer, Integer> quantitiesByProductId) {
        throw new UnsupportedOperationException("TODO SAL-1");
    }

    public List<Sale> history() {
        throw new UnsupportedOperationException("TODO SAL-2");
    }

    public Sale findById(int id) {
        throw new UnsupportedOperationException("TODO SAL-3");
    }
}
