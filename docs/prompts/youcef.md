# Prompts for Youcef

Read [00-how-to.md](00-how-to.md) first. One story = one branch = one new chat. Go in order.

## SUP-1: Add and list suppliers (due 27 Dec)

Branch: `feat/SUP-1`

```text
Implement story SUP-1: Add and list suppliers.
Context:
#file:src/main/java/dz/usthb/stock/service/SupplierService.java
#file:src/main/java/dz/usthb/stock/controller/SupplierController.java
#file:src/main/java/dz/usthb/stock/view/SupplierView.java
#file:src/main/java/dz/usthb/stock/model/Supplier.java
#file:src/main/java/dz/usthb/stock/repository/Repository.java

Tasks:
- add and findAll use the repository.
- Controller reads ID, name, phone, email, address; list shows all of them.
Done when:
- Invalid email, phone or duplicate ID shows an error.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/SUP1Test.java (FakeIo is available).
Replace only the TODO SUP-1 parts. Do not change other stories. Then stop and summarise what changed.
```

## SUP-2: Update and delete suppliers (due 28 Dec)

Branch: `feat/SUP-2`

```text
Implement story SUP-2: Update and delete suppliers.
Context:
#file:src/main/java/dz/usthb/stock/service/SupplierService.java
#file:src/main/java/dz/usthb/stock/controller/SupplierController.java
#file:src/main/java/dz/usthb/stock/view/SupplierView.java
#file:src/main/java/dz/usthb/stock/model/Supplier.java

Tasks:
- Update: getById, then Supplier.update. Delete: confirm, check it exists, remove.
Done when:
- Purchase history still shows the supplier name after deletion.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/SUP2Test.java (FakeIo is available).
Replace only the TODO SUP-2 parts. Do not change other stories. Then stop and summarise what changed.
```

## SUP-3: Search a supplier (due 28 Dec)

Branch: `feat/SUP-3`

```text
Implement story SUP-3: Search a supplier.
Context:
#file:src/main/java/dz/usthb/stock/service/SupplierService.java
#file:src/main/java/dz/usthb/stock/controller/SupplierController.java
#file:src/main/java/dz/usthb/stock/view/SupplierView.java
#file:src/main/java/dz/usthb/stock/model/Supplier.java

Tasks:
- Match ID, or part of the name (case-insensitive).
Done when:
- No match prints a clear message.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/SUP3Test.java (FakeIo is available).
Replace only the TODO SUP-3 parts. Do not change other stories. Then stop and summarise what changed.
```

## SUP-4: Products of a supplier (due 29 Dec)

Branch: `feat/SUP-4`

```text
Implement story SUP-4: Products of a supplier.
Context:
#file:src/main/java/dz/usthb/stock/service/SupplierService.java
#file:src/main/java/dz/usthb/stock/controller/SupplierController.java
#file:src/main/java/dz/usthb/stock/view/SupplierView.java
#file:src/main/java/dz/usthb/stock/model/Purchase.java
#file:src/main/java/dz/usthb/stock/model/TransactionLine.java
#file:src/main/java/dz/usthb/stock/model/Product.java

Tasks:
- A supplier's products are those found in purchases from that supplier. Return each existing product once.
- Test by building a Purchase directly; do not wait for PUR-1.
Done when:
- No purchases prints a clear message.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/SUP4Test.java (FakeIo is available).
Replace only the TODO SUP-4 parts. Do not change other stories. Then stop and summarise what changed.
```

## INV-1: Inventory totals (due 29 Dec)

Branch: `feat/INV-1`

```text
Implement story INV-1: Inventory totals.
Context:
#file:src/main/java/dz/usthb/stock/service/InventoryService.java
#file:src/main/java/dz/usthb/stock/service/InventorySummary.java
#file:src/main/java/dz/usthb/stock/model/Product.java

Tasks:
- Fill InventorySummary: counts, total units (long), low-stock count, out-of-stock count, total value = sum of stockValue().
Done when:
- Works with no data (all zeros).

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/INV1Test.java (FakeIo is available).
Replace only the TODO INV-1 parts. Do not change other stories. Then stop and summarise what changed.
```

## INV-2: Show inventory overview (due 29 Dec)

Branch: `feat/INV-2`

```text
Implement story INV-2: Show inventory overview.
Context:
#file:src/main/java/dz/usthb/stock/service/InventoryService.java
#file:src/main/java/dz/usthb/stock/controller/InventoryController.java
#file:src/main/java/dz/usthb/stock/view/InventoryView.java
#file:src/main/java/dz/usthb/stock/service/InventorySummary.java

Tasks:
- Display the seven values of the summary, one per line.
Done when:
- Value is shown with 2 decimals and DZD.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/INV2Test.java (FakeIo is available).
Replace only the TODO INV-2 parts. Do not change other stories. Then stop and summarise what changed.
```
