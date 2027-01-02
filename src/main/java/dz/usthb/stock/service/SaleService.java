package dz.usthb.stock.service;

import java.util.List;
import java.util.Map;
import dz.usthb.stock.exception.BusinessRuleException;
import dz.usthb.stock.exception.InsufficientStockException;
import dz.usthb.stock.exception.ValidationException;
import dz.usthb.stock.model.MovementReason;
import dz.usthb.stock.model.Product;
import dz.usthb.stock.model.Sale;
import dz.usthb.stock.repository.Repository;

public class SaleService {
    private final Repository<Product> products;
    private final Repository<Sale> sales;
    private final StockOperations stock;

    public SaleService(Repository<Product> products, Repository<Sale> sales, StockOperations stock) {
        this.products = products;
        this.sales = sales;
        this.stock = stock;
    }

    public Sale create(Map<Integer, Integer> quantitiesByProductId) {
        if (quantitiesByProductId.isEmpty()) {
            throw new BusinessRuleException("A sale needs at least one product");
        }
        // Check everything first, so a bad line changes nothing.
        quantitiesByProductId.forEach(this::check);

        Sale sale = new Sale(nextId());
        quantitiesByProductId.forEach((id, quantity) -> sale.addLine(products.getById(id), quantity));
        quantitiesByProductId.forEach((id, quantity) ->
                stock.removeStock(id, quantity, MovementReason.SALE));
        sales.add(sale);
        return sale;
    }

    public List<Sale> history() {
        return sales.findAll();
    }

    public Sale findById(int id) {
        return sales.getById(id);
    }

    private void check(int productId, int quantity) {
        Product product = products.getById(productId);
        if (quantity <= 0) throw new ValidationException("Quantity must be greater than 0");
        if (quantity > product.getQuantity()) {
            throw new InsufficientStockException(product.getName() + ": requested " + quantity
                    + ", available " + product.getQuantity());
        }
    }

    private int nextId() {
        return sales.findAll().stream().mapToInt(Sale::getId).max().orElse(0) + 1;
    }
}
