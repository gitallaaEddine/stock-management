package dz.usthb.stock.view;

/** Input and display for this module only. Add methods here; no business rules. */
public class CategoryView {
    private final Io io;
    private final InputReader input;

    public CategoryView(Io io, InputReader input) {
        this.io = io;
        this.input = input;
    }

    public Io io() { return io; }

    public int categoryId(String label) { return input.integer(label, 1); }
    public String name() { return input.text("Category name"); }
    public String description() { return input.optionalText("Description"); }
    public boolean confirm(String question) { return input.confirm(question); }
    public void waitForEnter() { io.readLine("Press Enter to return to the menu..."); }

    public void showCategories(java.util.List<dz.usthb.stock.model.Category> categories) {
        if (categories.isEmpty()) { io.print("No categories found."); return; }
        for (var category : categories) {
            io.print(category.getId() + " | " + category.getName() + " | " + category.getDescription());
        }
    }

    public void showProducts(java.util.List<dz.usthb.stock.model.Product> products) {
        if (products.isEmpty()) { io.print("No products in this category."); return; }
        for (var product : products) io.print(product.getId() + " | " + product.getName());
    }
}
