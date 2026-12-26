# Youcef: Suppliers, inventory and diagrams

Follow [00-how-to.md](00-how-to.md).
Branch name: `feat/suppliers-inventory`. Due **29 Dec**.

```text
Implement my whole part: Suppliers, inventory and diagrams.
Context (attach these files and .github/copilot-instructions.md):
#file:src/main/java/dz/usthb/stock/service/SupplierService.java
#file:src/main/java/dz/usthb/stock/controller/SupplierController.java
#file:src/main/java/dz/usthb/stock/view/SupplierView.java
#file:src/main/java/dz/usthb/stock/service/InventoryService.java
#file:src/main/java/dz/usthb/stock/service/InventorySummary.java
#file:src/main/java/dz/usthb/stock/controller/InventoryController.java
#file:src/main/java/dz/usthb/stock/view/InventoryView.java
#file:src/main/java/dz/usthb/stock/repository/Repository.java
#file:src/main/java/dz/usthb/stock/model/Supplier.java
#file:src/main/java/dz/usthb/stock/model/Purchase.java
#file:src/main/java/dz/usthb/stock/model/Product.java
#file:src/main/java/dz/usthb/stock/model/TransactionLine.java

Tasks, in this order:
- SUP-1: add and list (ID, name, phone, email, address). Invalid email, phone or duplicate ID shows an error.
- SUP-2: update with getById then Supplier.update. Delete: confirm, check it exists, remove. Purchase history keeps the name.
- SUP-3: search by ID or part of the name (case-insensitive). Clear message if no match.
- SUP-4: products found in purchases from that supplier, each existing product once. Clear message if none.
- INV-1: fill InventorySummary: products, categories, suppliers, units (long), low stock, out of stock, value = sum of stockValue(). All zeros when empty.
- INV-2: show the seven values, one per line; value with 2 decimals and DZD.

Rules:
- Replace only the TODOs of these stories. Do not change other members' files, Main, model or repository.
- Other parts may still be TODO: in tests, fill repositories directly and use a fake for StockOperations if needed.
- Add JUnit 5 tests in src/test/java/dz/usthb/stock/YoucefPartTest.java (FakeIo is available).
- At the end, list every file you created or changed.
```

Also, in the same pull request (by hand, not with AI):
- [ ] DOC-2 (same pull request): redraw class, use case and sequence diagrams by hand in Astah, export to docs/uml/.
