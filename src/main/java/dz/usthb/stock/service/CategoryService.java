package dz.usthb.stock.service;

import java.util.List;
import dz.usthb.stock.model.Category;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.repository.Repository;
import dz.usthb.stock.exception.BusinessRuleException;

public class CategoryService {
    private final Repository<Category> categories;
    private final Repository<Product> products;

    public CategoryService(Repository<Category> categories, Repository<Product> products) {
        this.categories = categories;
        this.products = products;
    }

    public void add(Category category) {
        categories.add(category);
    }

    public void update(int id, String name, String description) {
        categories.getById(id).rename(name, description);
    }

    public void delete(int id) {
        categories.getById(id);
        boolean inUse = products.findAll().stream().anyMatch(p -> p.getCategoryId() == id);
        if (inUse) throw new BusinessRuleException("Cannot delete category " + id + ": products still use it.");
        categories.remove(id);
    }

    public List<Category> findAll() {
        return List.copyOf(categories.findAll());
    }

    public List<Product> productsIn(int categoryId) {
        categories.getById(categoryId);
        return products.findAll().stream().filter(p -> p.getCategoryId() == categoryId).toList();
    }
}
