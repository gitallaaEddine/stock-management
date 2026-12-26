package dz.usthb.stock;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dz.usthb.stock.exception.DuplicateIdException;
import dz.usthb.stock.exception.InsufficientStockException;
import dz.usthb.stock.exception.ValidationException;
import dz.usthb.stock.model.Category;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.model.Sale;
import dz.usthb.stock.repository.InMemoryRepository;
import dz.usthb.stock.view.InputReader;
import dz.usthb.stock.view.menu.Menu;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class FoundationTest {
    private Product product() {
        return new Product(1, "Mouse", "", 1, new BigDecimal("500"), new BigDecimal("800"), 5, 2);
    }

    @Test void duplicateIdIsRejected() {
        var repository = new InMemoryRepository<Category>();
        repository.add(new Category(1, "A", ""));
        assertThrows(DuplicateIdException.class, () -> repository.add(new Category(1, "B", "")));
    }

    @Test void negativePriceIsRejected() {
        assertThrows(ValidationException.class,
                () -> new Product(1, "X", "", 1, new BigDecimal("-1"), BigDecimal.ONE, 0, 0));
    }

    @Test void cannotRemoveMoreThanAvailable() {
        Product p = product();
        assertThrows(InsufficientStockException.class, () -> p.decreaseStock(6));
        assertEquals(5, p.getQuantity());
    }

    @Test void saleTotalUsesSellingPrice() {
        Sale sale = new Sale(1);
        sale.addLine(product(), 3);
        assertEquals(new BigDecimal("2400"), sale.total());
    }

    @Test void inputIsAskedAgainUntilValid() {
        assertEquals(7, new InputReader(new FakeIo("abc", "-1", "7")).integer("Quantity", 0));
    }

    @Test void menuSurvivesUnfinishedFeature() {
        FakeIo io = new FakeIo("1", "0");
        new Menu("Test", io).add("Broken", () -> {
            throw new UnsupportedOperationException("TODO X-1");
        }).run();
        assertTrue(io.output.toString().contains("Not implemented yet"));
    }
}
