package dz.usthb.stock;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dz.usthb.stock.controller.SaleController;
import dz.usthb.stock.exception.BusinessRuleException;
import dz.usthb.stock.exception.InsufficientStockException;
import dz.usthb.stock.model.MovementReason;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.model.Sale;
import dz.usthb.stock.repository.InMemoryRepository;
import dz.usthb.stock.service.SaleService;
import dz.usthb.stock.service.StockService;
import dz.usthb.stock.view.InputReader;
import dz.usthb.stock.view.LowStockAlert;
import dz.usthb.stock.view.SaleView;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AllaaPartTest {
    private final InMemoryRepository<Product> products = new InMemoryRepository<>();
    private final InMemoryRepository<Sale> sales = new InMemoryRepository<>();
    private final StockService stock = new StockService(products);
    private final SaleService service = new SaleService(products, sales, stock);

    @BeforeEach void setUp() {
        products.add(product(1, 5));
        products.add(product(2, 1));
    }

    private Product product(int id, int quantity) {
        return new Product(id, "P" + id, "", 1, new BigDecimal("500"), new BigDecimal("800"),
                quantity, 2);
    }

    @Test void movementsAreRecordedOnlyOnSuccess() {
        stock.addStock(1, 3, MovementReason.MANUAL);
        assertThrows(InsufficientStockException.class,
                () -> stock.removeStock(1, 99, MovementReason.MANUAL));
        assertEquals(8, products.getById(1).getQuantity());
        assertEquals(1, stock.history().size());
    }

    @Test void alertAndListsSeparateLowFromOut() {
        FakeIo io = new FakeIo();
        stock.addObserver(new LowStockAlert(io));
        stock.removeStock(1, 3, MovementReason.MANUAL);
        stock.removeStock(2, 1, MovementReason.MANUAL);
        assertTrue(io.output.toString().contains("P1 is low"));
        assertTrue(io.output.toString().contains("P2 is out of stock"));
        assertEquals(1, stock.lowStock().size());
        assertEquals(1, stock.outOfStock().size());
    }

    @Test void saleUpdatesStockAndTotal() {
        Sale sale = service.create(Map.of(1, 2));
        assertEquals(new BigDecimal("1600"), sale.total());
        assertEquals(3, products.getById(1).getQuantity());
        assertEquals(sale, service.findById(1));
    }

    @Test void badLineChangesNothing() {
        var quantities = new LinkedHashMap<Integer, Integer>();
        quantities.put(1, 2);
        quantities.put(2, 9);
        assertThrows(InsufficientStockException.class, () -> service.create(quantities));
        assertThrows(BusinessRuleException.class, () -> service.create(Map.of()));
        assertEquals(5, products.getById(1).getQuantity());
        assertTrue(service.history().isEmpty());
        assertTrue(stock.history().isEmpty());
    }

    @Test void repeatedProductIsMerged() {
        FakeIo io = new FakeIo("1", "1", "2", "y", "1", "3", "n", "0");
        new SaleController(new SaleView(io, new InputReader(io)), service).menu().run();
        assertEquals(1, service.findById(1).getLines().size());
        assertEquals(0, products.getById(1).getQuantity());
    }
}
