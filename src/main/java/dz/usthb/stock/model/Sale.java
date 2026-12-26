package dz.usthb.stock.model;

import java.math.BigDecimal;

public class Sale extends Transaction {
    public Sale(int id) { super(id); }

    @Override protected BigDecimal unitPrice(Product product) { return product.getSellingPrice(); }
}
