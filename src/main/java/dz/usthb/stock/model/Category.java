package dz.usthb.stock.model;

public class Category implements Identifiable {
    private final int id;
    private String name;
    private String description;

    public Category(int id, String name, String description) {
        this.id = Check.positive(id, "Category ID");
        rename(name, description);
    }

    public void rename(String name, String description) {
        String validName = Check.notBlank(name, "Category name");
        this.description = description == null ? "" : description.trim();
        this.name = validName;
    }

    @Override public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
}
