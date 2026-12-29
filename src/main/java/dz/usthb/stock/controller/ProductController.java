package dz.usthb.stock.controller;

import java.math.BigDecimal;
import java.util.List;
import dz.usthb.stock.exception.NotFoundException;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.service.ProductService;
import dz.usthb.stock.view.ProductView;
import dz.usthb.stock.view.menu.Menu;

/** GRASP Controller: interprets the user's requests and calls the service. */
public class ProductController {
    private final ProductView view;
    private final ProductService service;

    public ProductController(ProductView view, ProductService service) {
        this.view = view;
        this.service = service;
    }

    public Menu menu() {
        return new Menu("Products", view.io())
                .add("Add product", this::add)
                .add("Update product", this::update)
                .add("Delete product", this::delete)
                .add("List products", this::list)
                .add("Search by ID or name", this::search)
                .add("Product details", this::details);
    }

    private void add() {
        Product product = view.readProduct();
        service.add(product);
    }

    private void update() {
        int id = view.readId();
        service.findById(id);
        String name = view.readName();
        String description = view.readDescription();
        int categoryId = view.readCategoryId();
        BigDecimal purchasePrice = view.readPurchasePrice();
        BigDecimal sellingPrice = view.readSellingPrice();
        int minimumStock = view.readMinimumStock();
        service.update(id, name, description, categoryId, purchasePrice, sellingPrice, minimumStock);
    }

    private void delete() {
        int id = view.readId();
        service.findById(id);
        if (view.confirmDelete())
            service.delete(id);
    }

    private void list() {
        view.showList(service.findAll());
    }

    private void search() {
        String term = view.readSearchTerm();
        try {
            int id = Integer.parseInt(term);
            try {
                Product product = service.findById(id);
                view.showDetails(product, service.categoryName(product.getCategoryId()));
            } catch (NotFoundException e) {
                view.showNoMatches();
            }
        } catch (NumberFormatException e) {
            List<Product> matches = service.searchByName(term);
            if (matches.isEmpty()) {
                view.showNoMatches();
            } else {
                for (Product product : matches) {
                    view.showDetails(product, service.categoryName(product.getCategoryId()));
                }
            }
        }
    }

    private void details() {
        int id = view.readId();
        Product product = service.findById(id);
        view.showDetails(product, service.categoryName(product.getCategoryId()));
    }
}
