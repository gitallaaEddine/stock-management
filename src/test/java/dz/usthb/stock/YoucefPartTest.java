package dz.usthb.stock;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import dz.usthb.stock.exception.DuplicateIdException;
import dz.usthb.stock.exception.NotFoundException;
import dz.usthb.stock.exception.ValidationException;
import dz.usthb.stock.model.Category;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.model.Purchase;
import dz.usthb.stock.model.Supplier;
import dz.usthb.stock.repository.InMemoryRepository;
import dz.usthb.stock.repository.Repository;
import dz.usthb.stock.service.InventoryService;
import dz.usthb.stock.service.InventorySummary;
import dz.usthb.stock.service.SupplierService;

class YoucefPartTest {
    private Repository<Supplier> suppliers;
    private Repository<Purchase> purchases;
    private Repository<Product> products;
    private Repository<Category> categories;
    private SupplierService service;
    private InventoryService inventory;

    @BeforeEach
    void setUp() {
        suppliers = new InMemoryRepository<>();
        purchases = new InMemoryRepository<>();
        products = new InMemoryRepository<>();
        categories = new InMemoryRepository<>();
        service = new SupplierService(suppliers, purchases, products);
        inventory = new InventoryService(products, categories, suppliers);
    }

    private Supplier supplier(int id, String name) {
        return new Supplier(id, name, "0550123456", "contact@mail.dz", "Alger");
    }

    private Product product(int id, int quantity, int minimum) {
        return new Product(id, "Product " + id, "", 1,
                new BigDecimal("10.50"), new BigDecimal("15"), quantity, minimum);
    }

    @Test
    void addAndListSuppliers() {
        service.add(supplier(1, "Ifri"));
        assertEquals(1, service.findAll().size());
        assertThrows(DuplicateIdException.class, () -> service.add(supplier(1, "Other")));
    }

    @Test
    void invalidEmailOrPhoneIsRejected() {
        assertThrows(ValidationException.class, () -> new Supplier(1, "Ifri", "0550123456", "abc", "Alger"));
        assertThrows(ValidationException.class, () -> new Supplier(1, "Ifri", "12", "a@b.dz", "Alger"));
    }

    @Test
    void updateChangesTheSupplier() {
        service.add(supplier(1, "Ifri"));
        service.update(1, "Ifri SPA", "0660123456", "info@ifri.dz", "Bejaia");
        assertEquals("Ifri SPA", suppliers.getById(1).getName());
        assertThrows(NotFoundException.class,
                () -> service.update(9, "X", "0660123456", "x@x.dz", "Alger"));
    }

    @Test
    void deleteRemovesSupplierButHistoryKeepsName() {
        Supplier ifri = supplier(1, "Ifri");
        service.add(ifri);
        purchases.add(new Purchase(1, ifri));
        service.delete(1);
        assertTrue(service.findAll().isEmpty());
        assertEquals("Ifri", purchases.getById(1).getSupplierName());
        assertThrows(NotFoundException.class, () -> service.delete(1));
    }

    @Test
    void searchByIdOrPartOfName() {
        service.add(supplier(1, "Ifri"));
        service.add(supplier(2, "Cevital"));
        assertEquals("Cevital", service.search("2").get(0).getName());
        assertEquals("Ifri", service.search("IFR").get(0).getName());
        assertTrue(service.search("zzz").isEmpty());
    }

    @Test
    void productsOfSupplierAppearOnce() {
        Supplier ifri = supplier(1, "Ifri");
        service.add(ifri);
        Product juice = product(1, 5, 1);
        Product deleted = product(2, 5, 1);
        products.add(juice);
        Purchase first = new Purchase(1, ifri);
        first.addLine(juice, 2);
        first.addLine(deleted, 1);
        Purchase second = new Purchase(2, ifri);
        second.addLine(juice, 3);
        purchases.add(first);
        purchases.add(second);
        assertEquals(List.of(juice), service.productsOf(1));
        assertThrows(NotFoundException.class, () -> service.productsOf(9));
    }

    @Test
    void emptyInventoryIsAllZeros() {
        assertEquals(new InventorySummary(0, 0, 0, 0, 0, 0, BigDecimal.ZERO), inventory.summary());
    }

    @Test
    void inventoryCountsEverything() {
        suppliers.add(supplier(1, "Ifri"));
        products.add(product(1, 10, 2));
        products.add(product(2, 2, 5));
        products.add(product(3, 0, 5));
        InventorySummary s = inventory.summary();
        assertEquals(3, s.products());
        assertEquals(1, s.suppliers());
        assertEquals(12, s.units());
        assertEquals(1, s.lowStock());
        assertEquals(1, s.outOfStock());
        assertEquals(new BigDecimal("126.00"), s.value());
    }
}
