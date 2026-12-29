package dz.usthb.stock;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import dz.usthb.stock.exception.BusinessRuleException;
import dz.usthb.stock.exception.NotFoundException;
import dz.usthb.stock.model.Category;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.repository.InMemoryRepository;
import dz.usthb.stock.service.CategoryService;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class CategoryServiceTest {
    private final InMemoryRepository<Category> categories = new InMemoryRepository<>();
    private final InMemoryRepository<Product> products = new InMemoryRepository<>();
    private final CategoryService service = new CategoryService(categories, products);

    @Test void addsAndListsCategories() {
        service.add(new Category(1, "Hardware", "Devices"));
        assertEquals(1, service.findAll().size());
        assertEquals("Hardware", service.findAll().get(0).getName());
    }

    @Test void updatesExistingCategory() {
        service.add(new Category(1, "Old", ""));
        service.update(1, "New", "Updated");
        assertEquals("New", categories.getById(1).getName());
        assertEquals("Updated", categories.getById(1).getDescription());
    }

    @Test void updateUnknownCategoryFails() {
        assertThrows(NotFoundException.class, () -> service.update(42, "Name", ""));
    }

    @Test void refusesToDeleteCategoryUsedByProduct() {
        categories.add(new Category(1, "Hardware", ""));
        products.add(new Product(10, "Mouse", "", 1, BigDecimal.ONE, BigDecimal.TEN, 2, 0));
        assertThrows(BusinessRuleException.class, () -> service.delete(1));
        assertEquals(1, categories.findAll().size());
    }

    @Test void deletesUnusedCategoryAndListsItsProducts() {
        categories.add(new Category(1, "Hardware", ""));
        categories.add(new Category(2, "Office", ""));
        products.add(new Product(10, "Mouse", "", 1, BigDecimal.ONE, BigDecimal.TEN, 2, 0));
        assertEquals(1, service.productsIn(1).size());
        service.delete(2);
        assertEquals(1, service.findAll().size());
        assertThrows(NotFoundException.class, () -> service.productsIn(2));
    }

    @Test void unknownCategoryCannotBeDeletedOrQueried() {
        assertThrows(NotFoundException.class, () -> service.delete(999));
        assertThrows(NotFoundException.class, () -> service.productsIn(999));
    }
}
