package dz.usthb.stock.service;
import java.util.ArrayList;
import java.util.List;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.model.Purchase;
import dz.usthb.stock.model.Supplier;
import dz.usthb.stock.repository.Repository;
import dz.usthb.stock.model.TransactionLine;
public class SupplierService {
    private final Repository<Supplier> suppliers;
    private final Repository<Purchase> purchases;
    private final Repository<Product> products;

    public SupplierService(Repository<Supplier> suppliers, Repository<Purchase> purchases, Repository<Product> products) {
        this.suppliers = suppliers;
        this.purchases = purchases;
        this.products = products;
    }

    public void add(Supplier supplier) {
    	suppliers.add(supplier);
    }

    public void update(int id, String name, String phone, String email, String address) {
    	suppliers.getById(id).update(name, phone, email, address);
    }

    public void delete(int id) {
    	suppliers.getById(id);
        suppliers.remove(id);
    }

    public List<Supplier> findAll() {
    	return suppliers.findAll();  
    }

    public List<Supplier> search(String term) {
    	String wanted = term.trim().toLowerCase();
        List<Supplier> found = new ArrayList<>();
        for (Supplier s : suppliers.findAll()) {
            boolean sameId = String.valueOf(s.getId()).equals(wanted);
            boolean nameMatches = s.getName().toLowerCase().contains(wanted);
            if (sameId || nameMatches) {
                found.add(s);
            }
        }
        return found;
    }

    public List<Product> productsOf(int supplierId) {
    	suppliers.getById(supplierId);
        List<Product> found = new ArrayList<>();
        for (Purchase purchase : purchases.findAll()) {
            if (purchase.getSupplierId() == supplierId) {
                for (TransactionLine line : purchase.getLines()) {
                    Product product = products.findById(line.productId()).orElse(null);
                    if (product != null && !found.contains(product)) {
                        found.add(product);
                    }
                }
            }
        }
        return found;
    }
}
