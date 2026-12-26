# Prompts for Allaa

Read [00-how-to.md](00-how-to.md) first. One story = one branch = one new chat. Go in order.

## STK-1: Add and remove stock (due 27 Dec)

Branch: `feat/STK-1`

```text
Implement story STK-1: Add and remove stock.
Context:
#file:src/main/java/dz/usthb/stock/service/StockService.java
#file:src/main/java/dz/usthb/stock/controller/StockController.java
#file:src/main/java/dz/usthb/stock/view/StockView.java
#file:src/main/java/dz/usthb/stock/model/Product.java
#file:src/main/java/dz/usthb/stock/model/StockMovement.java
#file:src/main/java/dz/usthb/stock/service/StockOperations.java

Tasks:
- addStock/removeStock: load the product by ID, call increaseStock/decreaseStock, record a StockMovement (IN or OUT).
- Controller add/remove: read product ID and quantity (minimum 1), reason MANUAL.
Done when:
- Unknown product or too large a removal gives an error and records nothing.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/STK1Test.java (FakeIo is available).
Replace only the TODO STK-1 parts. Do not change other stories. Then stop and summarise what changed.
```

## STK-2: Current quantities and movement history (due 27 Dec)

Branch: `feat/STK-2`

```text
Implement story STK-2: Current quantities and movement history.
Context:
#file:src/main/java/dz/usthb/stock/service/StockService.java
#file:src/main/java/dz/usthb/stock/controller/StockController.java
#file:src/main/java/dz/usthb/stock/view/StockView.java
#file:src/main/java/dz/usthb/stock/model/StockMovement.java

Tasks:
- history() returns an unmodifiable copy.
- Show ID, name, quantity for every product; show movements with date, type, reason, quantity.
Done when:
- Empty lists print a clear message.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/STK2Test.java (FakeIo is available).
Replace only the TODO STK-2 parts. Do not change other stories. Then stop and summarise what changed.
```

## STK-3: Low-stock alert (Observer) (due 28 Dec)

Branch: `feat/STK-3`

```text
Implement story STK-3: Low-stock alert (Observer).
Context:
#file:src/main/java/dz/usthb/stock/service/StockService.java
#file:src/main/java/dz/usthb/stock/view/LowStockAlert.java
#file:src/main/java/dz/usthb/stock/observer/StockObserver.java

Tasks:
- addObserver keeps the observer; notify all observers after every successful change.
- LowStockAlert prints a warning when the product is low or out of stock.
Done when:
- StockService knows only the StockObserver interface. A failed operation notifies nobody.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/STK3Test.java (FakeIo is available).
Replace only the TODO STK-3 parts. Do not change other stories. Then stop and summarise what changed.
```

## STK-4: Low-stock and out-of-stock lists (due 28 Dec)

Branch: `feat/STK-4`

```text
Implement story STK-4: Low-stock and out-of-stock lists.
Context:
#file:src/main/java/dz/usthb/stock/service/StockService.java
#file:src/main/java/dz/usthb/stock/controller/StockController.java
#file:src/main/java/dz/usthb/stock/view/StockView.java
#file:src/main/java/dz/usthb/stock/model/Product.java

Tasks:
- Filter with Product.isLowStock() and Product.isOutOfStock().
Done when:
- A product with quantity 0 is out of stock, not low stock.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/STK4Test.java (FakeIo is available).
Replace only the TODO STK-4 parts. Do not change other stories. Then stop and summarise what changed.
```

## SAL-1: Create a sale with several products (due 29 Dec)

Branch: `feat/SAL-1`

```text
Implement story SAL-1: Create a sale with several products.
Context:
#file:src/main/java/dz/usthb/stock/service/SaleService.java
#file:src/main/java/dz/usthb/stock/controller/SaleController.java
#file:src/main/java/dz/usthb/stock/view/SaleView.java
#file:src/main/java/dz/usthb/stock/model/Sale.java
#file:src/main/java/dz/usthb/stock/model/Transaction.java
#file:src/main/java/dz/usthb/stock/service/StockOperations.java

Tasks:
- Controller loops: product ID, quantity, "add another?". Merge repeated products with Map.merge.
- Service: reject an empty sale; check every product exists and has enough stock BEFORE changing anything; then add lines, remove stock (reason SALE), save.
- Show the total.
Done when:
- If one line fails, no stock changes and no sale is saved.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/SAL1Test.java (FakeIo is available).
Replace only the TODO SAL-1 parts. Do not change other stories. Then stop and summarise what changed.
```

## SAL-2: Sales history (due 29 Dec)

Branch: `feat/SAL-2`

```text
Implement story SAL-2: Sales history.
Context:
#file:src/main/java/dz/usthb/stock/service/SaleService.java
#file:src/main/java/dz/usthb/stock/controller/SaleController.java
#file:src/main/java/dz/usthb/stock/view/SaleView.java
#file:src/main/java/dz/usthb/stock/model/Sale.java

Tasks:
- List ID, date, number of lines, total.
Done when:
- Empty history prints a clear message.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/SAL2Test.java (FakeIo is available).
Replace only the TODO SAL-2 parts. Do not change other stories. Then stop and summarise what changed.
```

## SAL-3: Sale details (due 29 Dec)

Branch: `feat/SAL-3`

```text
Implement story SAL-3: Sale details.
Context:
#file:src/main/java/dz/usthb/stock/service/SaleService.java
#file:src/main/java/dz/usthb/stock/controller/SaleController.java
#file:src/main/java/dz/usthb/stock/view/SaleView.java
#file:src/main/java/dz/usthb/stock/model/TransactionLine.java

Tasks:
- Read a sale ID and show every line with subtotal, then the total.
Done when:
- Unknown ID gives an error.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/SAL3Test.java (FakeIo is available).
Replace only the TODO SAL-3 parts. Do not change other stories. Then stop and summarise what changed.
```

## PUR-1: Record a purchase (due 29 Dec)

Branch: `feat/PUR-1`

```text
Implement story PUR-1: Record a purchase.
Context:
#file:src/main/java/dz/usthb/stock/service/PurchaseService.java
#file:src/main/java/dz/usthb/stock/controller/PurchaseController.java
#file:src/main/java/dz/usthb/stock/view/PurchaseView.java
#file:src/main/java/dz/usthb/stock/model/Purchase.java
#file:src/main/java/dz/usthb/stock/model/Transaction.java
#file:src/main/java/dz/usthb/stock/service/StockOperations.java

Tasks:
- Read supplier ID, then lines like a sale.
- Validate supplier, products and quantities (including int overflow) before changing anything; then add lines, add stock (reason PURCHASE), save.
Done when:
- Invalid input changes nothing. The total uses purchase prices.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/PUR1Test.java (FakeIo is available).
Replace only the TODO PUR-1 parts. Do not change other stories. Then stop and summarise what changed.
```

## PUR-2: Purchase history (due 29 Dec)

Branch: `feat/PUR-2`

```text
Implement story PUR-2: Purchase history.
Context:
#file:src/main/java/dz/usthb/stock/service/PurchaseService.java
#file:src/main/java/dz/usthb/stock/controller/PurchaseController.java
#file:src/main/java/dz/usthb/stock/view/PurchaseView.java
#file:src/main/java/dz/usthb/stock/model/Purchase.java

Tasks:
- List ID, date, supplier name, total.
Done when:
- Empty history prints a clear message.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/PUR2Test.java (FakeIo is available).
Replace only the TODO PUR-2 parts. Do not change other stories. Then stop and summarise what changed.
```

## PUR-3: Purchase details (due 29 Dec)

Branch: `feat/PUR-3`

```text
Implement story PUR-3: Purchase details.
Context:
#file:src/main/java/dz/usthb/stock/service/PurchaseService.java
#file:src/main/java/dz/usthb/stock/controller/PurchaseController.java
#file:src/main/java/dz/usthb/stock/view/PurchaseView.java
#file:src/main/java/dz/usthb/stock/model/TransactionLine.java

Tasks:
- Read a purchase ID and show supplier, lines, subtotals and total.
Done when:
- Unknown ID gives an error.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/PUR3Test.java (FakeIo is available).
Replace only the TODO PUR-3 parts. Do not change other stories. Then stop and summarise what changed.
```

## QA-1: Integration and release (due 30 Dec)

Branch: `feat/QA-1`

```text
Implement story QA-1: Integration and release.
Context:
#file:src/main/java/dz/usthb/stock/app/Main.java
#file:src/main/java/dz/usthb/stock/view/menu/Menu.java
#file:docs/test-scenarios.md
#file:README.md

Tasks:
- Run all test scenarios, search the code for TODO, then remove the UnsupportedOperationException catch in Menu and its test.
- Update diagrams if classes changed. Tag v1.0.
Done when:
- mvn verify passes on main and no TODO remains.

Replace only the TODO QA-1 parts. Do not change other stories. Then stop and summarise what changed.
```
