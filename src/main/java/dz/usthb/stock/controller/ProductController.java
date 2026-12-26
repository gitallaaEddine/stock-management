package dz.usthb.stock.controller;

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
        throw new UnsupportedOperationException("TODO PRD-1");
    }

    private void update() {
        throw new UnsupportedOperationException("TODO PRD-2");
    }

    private void delete() {
        throw new UnsupportedOperationException("TODO PRD-3");
    }

    private void list() {
        throw new UnsupportedOperationException("TODO PRD-1");
    }

    private void search() {
        throw new UnsupportedOperationException("TODO PRD-4");
    }

    private void details() {
        throw new UnsupportedOperationException("TODO PRD-4");
    }
}
