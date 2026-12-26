package dz.usthb.stock.service;

import java.util.List;
import dz.usthb.stock.model.Category;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.repository.Repository;

public class CategoryService {
    private final Repository<Category> categories;
    private final Repository<Product> products;

    public CategoryService(Repository<Category> categories, Repository<Product> products) {
        this.categories = categories;
        this.products = products;
    }

    public void add(Category category) {
        throw new UnsupportedOperationException("TODO CAT-1");
    }

    public void update(int id, String name, String description) {
        throw new UnsupportedOperationException("TODO CAT-2");
    }

    public void delete(int id) {
        throw new UnsupportedOperationException("TODO CAT-3");
    }

    public List<Category> findAll() {
        throw new UnsupportedOperationException("TODO CAT-1");
    }

    public List<Product> productsIn(int categoryId) {
        throw new UnsupportedOperationException("TODO CAT-4");
    }
}
