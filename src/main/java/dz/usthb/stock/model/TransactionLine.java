package dz.usthb.stock.model;

import java.math.BigDecimal;

/** Snapshot of name and price, so history stays correct after a product changes. */
public record TransactionLine(int productId, String productName, int quantity, BigDecimal unitPrice) {
    public BigDecimal subtotal() { return unitPrice.multiply(BigDecimal.valueOf(quantity)); }
}
