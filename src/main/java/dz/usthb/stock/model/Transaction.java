package dz.usthb.stock.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Transaction implements Identifiable {
    private final int id;
    private final LocalDateTime date = LocalDateTime.now();
    private final List<TransactionLine> lines = new ArrayList<>();

    protected Transaction(int id) { this.id = Check.positive(id, "ID"); }

    /** Creator: a transaction contains its lines, so it creates them. */
    public void addLine(Product product, int quantity) {
        Check.positive(quantity, "Quantity");
        lines.add(new TransactionLine(product.getId(), product.getName(), quantity, unitPrice(product)));
    }

    /** Polymorphism: a sale and a purchase do not use the same price. */
    protected abstract BigDecimal unitPrice(Product product);

    public BigDecimal total() {
        return lines.stream().map(TransactionLine::subtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override public int getId() { return id; }
    public LocalDateTime getDate() { return date; }
    public List<TransactionLine> getLines() { return Collections.unmodifiableList(lines); }
}
