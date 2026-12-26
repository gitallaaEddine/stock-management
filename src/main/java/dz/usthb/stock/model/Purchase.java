package dz.usthb.stock.model;

import java.math.BigDecimal;

public class Purchase extends Transaction {
    private final int supplierId;
    private final String supplierName;

    public Purchase(int id, Supplier supplier) {
        super(id);
        this.supplierId = supplier.getId();
        this.supplierName = supplier.getName();
    }

    public int getSupplierId() { return supplierId; }
    public String getSupplierName() { return supplierName; }

    @Override protected BigDecimal unitPrice(Product product) { return product.getPurchasePrice(); }
}
