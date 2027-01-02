package dz.usthb.stock.controller;
import dz.usthb.stock.model.Supplier;
import dz.usthb.stock.service.SupplierService;
import dz.usthb.stock.view.SupplierView;
import dz.usthb.stock.view.menu.Menu;

/** GRASP Controller: interprets the user's requests and calls the service. */
public class SupplierController {
    private final SupplierView view;
    private final SupplierService service;

    public SupplierController(SupplierView view, SupplierService service) {
        this.view = view;
        this.service = service;
    }

    public Menu menu() {
        return new Menu("Suppliers", view.io())
                .add("Add supplier", this::add)
                .add("Update supplier", this::update)
                .add("Delete supplier", this::delete)
                .add("List suppliers", this::list)
                .add("Search supplier", this::search)
                .add("Products of a supplier", this::products);
    }

    private void add() {
    	int id = view.readId();
        String name = view.readText("Name");
        String phone = view.readText("Phone");
        String email = view.readText("Email");
        String address = view.readText("Address");
        service.add(new Supplier(id, name, phone, email, address));
        view.showMessage("Supplier added.");
    }

    private void update() {
    	int id = view.readId();
        String name = view.readText("New name");
        String phone = view.readText("New phone");
        String email = view.readText("New email");
        String address = view.readText("New address");
        service.update(id, name, phone, email, address);
        view.showMessage("Supplier updated.");
    }

    private void delete() {
    	 int id = view.readId();
         if (!view.confirm("Delete this supplier?")) {
             view.showMessage("Cancelled.");
             return;
         }
         service.delete(id);
         view.showMessage("Supplier deleted.");  
    }

    private void list() {
    	 view.showSuppliers(service.findAll());
    }

    private void search() {
    	String term = view.readText("ID or name");
        view.showSuppliers(service.search(term));
    }

    private void products() {
    	 int id = view.readId();
         view.showProducts(service.productsOf(id));
    }
}
