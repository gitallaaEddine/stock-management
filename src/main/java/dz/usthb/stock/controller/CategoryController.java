package dz.usthb.stock.controller;

import dz.usthb.stock.service.CategoryService;
import dz.usthb.stock.view.CategoryView;
import dz.usthb.stock.view.menu.Menu;

/** GRASP Controller: interprets the user's requests and calls the service. */
public class CategoryController {
    private final CategoryView view;
    private final CategoryService service;

    public CategoryController(CategoryView view, CategoryService service) {
        this.view = view;
        this.service = service;
    }

    public Menu menu() {
        return new Menu("Categories", view.io())
                .add("Add category", this::add)
                .add("Update category", this::update)
                .add("Delete category", this::delete)
                .add("List categories", this::list)
                .add("Products by category", this::products);
    }

    private void add() {
        throw new UnsupportedOperationException("TODO CAT-1");
    }

    private void update() {
        throw new UnsupportedOperationException("TODO CAT-2");
    }

    private void delete() {
        throw new UnsupportedOperationException("TODO CAT-3");
    }

    private void list() {
        throw new UnsupportedOperationException("TODO CAT-1");
    }

    private void products() {
        throw new UnsupportedOperationException("TODO CAT-4");
    }
}
