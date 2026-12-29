package dz.usthb.stock.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import dz.usthb.stock.model.Category;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.exception.DuplicateIdException;
import dz.usthb.stock.repository.Repository;

public class ProductService {
    private final Repository<Product> products;
    private final Repository<Category> categories;

    public ProductService(Repository<Product> products, Repository<Category> categories) {
        this.products = products;
        this.categories = categories;
    }

    public void add(Product product) {
        categories.getById(product.getCategoryId());
        if (products.findById(product.getId()).isPresent()) {
            throw new DuplicateIdException("ID already used: " + product.getId());
        }
        products.add(product);
    }

    public void update(int id, String name, String description, int categoryId,
            BigDecimal purchasePrice, BigDecimal sellingPrice, int minimumStock) {
        Product product = products.getById(id);
        categories.getById(categoryId);
        product.update(name, description, categoryId, purchasePrice, sellingPrice, minimumStock);
    }

    public void delete(int id) {
        Product product = products.getById(id);
        products.remove(product.getId());
    }

    public List<Product> findAll() {
        return List.copyOf(products.findAll());
    }

    public Product findById(int id) {
        return products.getById(id);
    }

    public List<Product> searchByName(String term) {
        String needle = term == null ? "" : term.trim().toLowerCase(Locale.ROOT);
        if (needle.isEmpty()) return List.of();
        List<Product> matches = new ArrayList<>();
        for (Product product : products.findAll()) {
            if (product.getName().toLowerCase(Locale.ROOT).contains(needle)) {
                matches.add(product);
            }
        }
        return List.copyOf(matches);
    }

    public String categoryName(int categoryId) {
        return categories.getById(categoryId).getName();
    }
}
