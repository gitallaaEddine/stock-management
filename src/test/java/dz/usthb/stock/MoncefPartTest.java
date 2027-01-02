package dz.usthb.stock;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dz.usthb.stock.exception.DuplicateIdException;
import dz.usthb.stock.exception.NotFoundException;
import dz.usthb.stock.exception.ValidationException;
import dz.usthb.stock.model.Category;
import dz.usthb.stock.model.MovementReason;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.model.Purchase;
import dz.usthb.stock.model.Supplier;
import dz.usthb.stock.repository.InMemoryRepository;
import dz.usthb.stock.service.ProductService;
import dz.usthb.stock.service.PurchaseService;
import dz.usthb.stock.service.StockOperations;
import java.math.BigDecimal;
import java.util.Map;
import org.junit.jupiter.api.Test;

class MoncefPartTest {
    private Product product(int id) {
        return new Product(id, "Mouse", "", 1,
                new BigDecimal("500"), new BigDecimal("800"), 5, 2);
    }

    @Test
    void productAddAndUpdatePreserveQuantity() {
        var categories = new InMemoryRepository<Category>();
        var products = new InMemoryRepository<Product>();
        categories.add(new Category(1, "Computers", ""));
        ProductService service = new ProductService(products, categories);

        service.add(product(1));
        service.update(1, "Gaming mouse", "RGB", 1,
                new BigDecimal("550"), new BigDecimal("900"), 3);

        Product updated = products.getById(1);
        assertEquals("Gaming mouse", updated.getName());
        assertEquals(5, updated.getQuantity());
        assertEquals("Computers", service.categoryName(1));
    }

    @Test
    void duplicateProductIdIsRejected() {
        var categories = new InMemoryRepository<Category>();
        var products = new InMemoryRepository<Product>();
        categories.add(new Category(1, "Computers", ""));
        ProductService service = new ProductService(products, categories);
        service.add(product(1));

        assertThrows(DuplicateIdException.class, () -> service.add(product(1)));
    }

    @Test
    void updateRejectsMissingCategoryWithoutChangingProduct() {
        var categories = new InMemoryRepository<Category>();
        var products = new InMemoryRepository<Product>();
        categories.add(new Category(1, "Computers", ""));
        products.add(product(1));
        ProductService service = new ProductService(products, categories);

        assertThrows(NotFoundException.class, () -> service.update(1, "Changed", "", 99,
                BigDecimal.TEN, BigDecimal.TEN, 1));
        assertEquals("Mouse", products.getById(1).getName());
        assertEquals(5, products.getById(1).getQuantity());
    }

    @Test
    void productSearchIsCaseInsensitiveAndPartial() {
        var categories = new InMemoryRepository<Category>();
        var products = new InMemoryRepository<Product>();
        categories.add(new Category(1, "Computers", ""));
        products.add(product(1));
        ProductService service = new ProductService(products, categories);

        assertEquals(1, service.searchByName("OUS").size());
        assertTrue(service.searchByName("keyboard").isEmpty());
        assertThrows(NotFoundException.class, () -> service.findById(999));
    }

    @Test
    void purchaseUsesPurchasePricesAndAddsStock() {
        var suppliers = new InMemoryRepository<Supplier>();
        var products = new InMemoryRepository<Product>();
        var purchases = new InMemoryRepository<Purchase>();
        suppliers.add(new Supplier(1, "Tech Supplier", "0550000000",
                "tech@example.com", "Algiers"));
        Product mouse = product(1);
        products.add(mouse);
        StockOperations fakeStock = new StockOperations() {
            @Override
            public void addStock(int productId, int quantity, MovementReason reason) {
                mouse.increaseStock(quantity);
            }

            @Override
            public void removeStock(int productId, int quantity, MovementReason reason) {
                mouse.decreaseStock(quantity);
            }
        };
        PurchaseService service = new PurchaseService(suppliers, products, purchases, fakeStock);

        Purchase purchase = service.record(1, Map.of(1, 3));

        assertEquals(new BigDecimal("1500"), purchase.total());
        assertEquals(8, mouse.getQuantity());
        assertEquals(1, service.history().size());
        assertEquals(purchase, service.findById(1));
    }

    @Test
    void purchaseValidationIsBeforeStockChanges() {
        var suppliers = new InMemoryRepository<Supplier>();
        var products = new InMemoryRepository<Product>();
        var purchases = new InMemoryRepository<Purchase>();
        suppliers.add(new Supplier(1, "Tech Supplier", "0550000000",
                "tech@example.com", "Algiers"));
        Product mouse = product(1);
        mouse.increaseStock(Integer.MAX_VALUE - mouse.getQuantity());
        products.add(mouse);
        final int[] calls = { 0 };
        StockOperations fakeStock = new StockOperations() {
            @Override
            public void addStock(int productId, int quantity, MovementReason reason) {
                calls[0]++;
            }

            @Override
            public void removeStock(int productId, int quantity, MovementReason reason) {
            }
        };
        PurchaseService service = new PurchaseService(suppliers, products, purchases, fakeStock);

        assertThrows(ValidationException.class, () -> service.record(1, Map.of(1, 2)));
        assertEquals(0, calls[0]);
        assertTrue(purchases.findAll().isEmpty());
    }

    @Test
    void purchaseRejectsUnknownSupplierAndEmptyLines() {
        var suppliers = new InMemoryRepository<Supplier>();
        var products = new InMemoryRepository<Product>();
        var purchases = new InMemoryRepository<Purchase>();
        StockOperations fakeStock = new StockOperations() {
            @Override
            public void addStock(int productId, int quantity, MovementReason reason) {
            }

            @Override
            public void removeStock(int productId, int quantity, MovementReason reason) {
            }
        };
        PurchaseService service = new PurchaseService(suppliers, products, purchases, fakeStock);

        assertThrows(NotFoundException.class, () -> service.record(1, Map.of(1, 2)));
        assertThrows(ValidationException.class, () -> service.record(1, Map.of()));
    }

    @Test
    void deleteRemovesProductAndRejectsUnknownId() {
        var categories = new InMemoryRepository<Category>();
        var products = new InMemoryRepository<Product>();
        products.add(product(1));
        ProductService service = new ProductService(products, categories);

        service.delete(1);

        assertTrue(products.findAll().isEmpty());
        assertThrows(NotFoundException.class, () -> service.delete(1));
    }
}