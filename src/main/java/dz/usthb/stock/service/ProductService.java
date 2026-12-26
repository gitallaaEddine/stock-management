package dz.usthb.stock.service;

import java.math.BigDecimal;
import java.util.List;
import dz.usthb.stock.model.Category;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.repository.Repository;

public class ProductService {
    private final Repository<Product> products;
    private final Repository<Category> categories;

    public ProductService(Repository<Product> products, Repository<Category> categories) {
        this.products = products;
        this.categories = categories;
    }

    public void add(Product product) {
        throw new UnsupportedOperationException("TODO PRD-1");
    }

    public void update(int id, String name, String description, int categoryId,
            BigDecimal purchasePrice, BigDecimal sellingPrice, int minimumStock) {
        throw new UnsupportedOperationException("TODO PRD-2");
    }

    public void delete(int id) {
        throw new UnsupportedOperationException("TODO PRD-3");
    }

    public List<Product> findAll() {
        throw new UnsupportedOperationException("TODO PRD-1");
    }

    public Product findById(int id) {
        throw new UnsupportedOperationException("TODO PRD-4");
    }

    public List<Product> searchByName(String term) {
        throw new UnsupportedOperationException("TODO PRD-4");
    }
}
