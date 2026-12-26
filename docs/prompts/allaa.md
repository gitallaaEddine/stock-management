# Allaa: Stock and sales

Follow [00-how-to.md](00-how-to.md).
Branch name: `feat/stock-sales`. Due **29 Dec**.

```text
Implement my whole part: Stock and sales.
Context (attach these files and .github/copilot-instructions.md):
#file:src/main/java/dz/usthb/stock/service/StockService.java
#file:src/main/java/dz/usthb/stock/service/StockOperations.java
#file:src/main/java/dz/usthb/stock/controller/StockController.java
#file:src/main/java/dz/usthb/stock/view/StockView.java
#file:src/main/java/dz/usthb/stock/view/LowStockAlert.java
#file:src/main/java/dz/usthb/stock/observer/StockObserver.java
#file:src/main/java/dz/usthb/stock/service/SaleService.java
#file:src/main/java/dz/usthb/stock/controller/SaleController.java
#file:src/main/java/dz/usthb/stock/view/SaleView.java
#file:src/main/java/dz/usthb/stock/model/Product.java
#file:src/main/java/dz/usthb/stock/model/StockMovement.java
#file:src/main/java/dz/usthb/stock/model/Sale.java
#file:src/main/java/dz/usthb/stock/model/Transaction.java
#file:src/main/java/dz/usthb/stock/model/TransactionLine.java

Tasks, in this order:
- STK-1: addStock/removeStock load the product, call increaseStock/decreaseStock, record a StockMovement (IN/OUT). Controller reads ID and quantity (min 1), reason MANUAL. A failed operation records nothing.
- STK-2: history() returns an unmodifiable copy. Show ID, name, quantity of every product, and movements with date, type, reason, quantity. Clear message if empty.
- STK-3: keep observers and notify them after every successful change only. LowStockAlert warns on low or out of stock. StockService knows only StockObserver.
- STK-4: list low-stock and out-of-stock products with isLowStock()/isOutOfStock(). Quantity 0 is out of stock, not low.
- SAL-1: loop on product ID, quantity, "add another?"; merge repeats with Map.merge. Reject an empty sale; check all products and stock BEFORE changing anything; add lines, remove stock (SALE), save, show total.
- SAL-2: history shows ID, date, number of lines, total. Clear message if empty.
- SAL-3: details show lines, subtotals, total. Unknown ID gives an error.

Rules:
- Replace only the TODOs of these stories. Do not change other members' files, Main, model or repository.
- Other parts may still be TODO: in tests, fill repositories directly and use a fake for StockOperations if needed.
- Add JUnit 5 tests in src/test/java/dz/usthb/stock/AllaaPartTest.java (FakeIo is available).
- At the end, list every file you created or changed.
```

Later:
- [ ] QA-1 (30 Dec, separate branch): run all scenarios, no TODO left, remove the UnsupportedOperationException catch in Menu and its test, update diagrams.md, mvn verify, tag v1.0.
