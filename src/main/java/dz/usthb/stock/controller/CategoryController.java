package dz.usthb.stock.controller;

import dz.usthb.stock.service.CategoryService;
import dz.usthb.stock.view.CategoryView;
import dz.usthb.stock.view.menu.Menu;
import dz.usthb.stock.model.Category;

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
        int id = view.categoryId("Category ID");
        service.add(new Category(id, view.name(), view.description()));
        view.io().print("Category added.");
    }

    private void update() {
        int id = view.categoryId("Category ID");
        service.update(id, view.name(), view.description());
        view.io().print("Category updated.");
    }

    private void delete() {
        int id = view.categoryId("Category ID");
        if (view.confirm("Delete category " + id + "?")) {
            service.delete(id);
            view.io().print("Category deleted.");
        } else view.io().print("Deletion cancelled.");
    }

    private void list() {
        view.showCategories(service.findAll());
        view.waitForEnter();
    }

    private void products() {
        view.showProducts(service.productsIn(view.categoryId("Category ID")));
    }
}
