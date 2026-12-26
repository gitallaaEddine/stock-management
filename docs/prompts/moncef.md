# Prompts for Moncef

Read [00-how-to.md](00-how-to.md) first. One story = one branch = one new chat. Go in order.

## PRD-1: Add and list products (due 27 Dec)

Branch: `feat/PRD-1`

```text
Implement story PRD-1: Add and list products.
Context:
#file:src/main/java/dz/usthb/stock/service/ProductService.java
#file:src/main/java/dz/usthb/stock/controller/ProductController.java
#file:src/main/java/dz/usthb/stock/view/ProductView.java
#file:src/main/java/dz/usthb/stock/model/Product.java
#file:src/main/java/dz/usthb/stock/repository/Repository.java

Tasks:
- add: the category must exist, then save.
- Controller reads all attributes with InputReader; list shows ID, name, selling price, quantity.
Done when:
- Duplicate ID or unknown category shows an error.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/PRD1Test.java (FakeIo is available).
Replace only the TODO PRD-1 parts. Do not change other stories. Then stop and summarise what changed.
```

## PRD-2: Update a product (due 28 Dec)

Branch: `feat/PRD-2`

```text
Implement story PRD-2: Update a product.
Context:
#file:src/main/java/dz/usthb/stock/service/ProductService.java
#file:src/main/java/dz/usthb/stock/controller/ProductController.java
#file:src/main/java/dz/usthb/stock/view/ProductView.java
#file:src/main/java/dz/usthb/stock/model/Product.java

Tasks:
- Check product and category exist, then call Product.update. Do not change quantity here.
Done when:
- A rejected update changes nothing.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/PRD2Test.java (FakeIo is available).
Replace only the TODO PRD-2 parts. Do not change other stories. Then stop and summarise what changed.
```

## PRD-3: Delete a product (due 28 Dec)

Branch: `feat/PRD-3`

```text
Implement story PRD-3: Delete a product.
Context:
#file:src/main/java/dz/usthb/stock/service/ProductService.java
#file:src/main/java/dz/usthb/stock/controller/ProductController.java
#file:src/main/java/dz/usthb/stock/view/ProductView.java

Tasks:
- Ask for confirmation, then remove.
Done when:
- Unknown ID shows an error. Sales history stays readable.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/PRD3Test.java (FakeIo is available).
Replace only the TODO PRD-3 parts. Do not change other stories. Then stop and summarise what changed.
```

## PRD-4: Search and product details (due 28 Dec)

Branch: `feat/PRD-4`

```text
Implement story PRD-4: Search and product details.
Context:
#file:src/main/java/dz/usthb/stock/service/ProductService.java
#file:src/main/java/dz/usthb/stock/controller/ProductController.java
#file:src/main/java/dz/usthb/stock/view/ProductView.java
#file:src/main/java/dz/usthb/stock/model/Product.java

Tasks:
- Search: a number searches by ID, any other text searches names (case-insensitive, partial).
- Details show all attributes plus category name (add a categoryName(int) method to ProductService).
Done when:
- No match prints a clear message.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/PRD4Test.java (FakeIo is available).
Replace only the TODO PRD-4 parts. Do not change other stories. Then stop and summarise what changed.
```

## RPT-1: Inventory, low-stock and out-of-stock reports (due 29 Dec)

Branch: `feat/RPT-1`

```text
Implement story RPT-1: Inventory, low-stock and out-of-stock reports.
Context:
#file:src/main/java/dz/usthb/stock/service/report/Report.java
#file:src/main/java/dz/usthb/stock/service/report/InventoryReport.java
#file:src/main/java/dz/usthb/stock/service/report/LowStockReport.java
#file:src/main/java/dz/usthb/stock/service/report/OutOfStockReport.java
#file:src/main/java/dz/usthb/stock/model/Product.java

Tasks:
- Implement generate(): return text, do not print. Inventory report lists quantity and value per product and the total value.
Done when:
- Empty data gives a clear message.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/RPT1Test.java (FakeIo is available).
Replace only the TODO RPT-1 parts. Do not change other stories. Then stop and summarise what changed.
```

## RPT-2: Sales report and total revenue (due 29 Dec)

Branch: `feat/RPT-2`

```text
Implement story RPT-2: Sales report and total revenue.
Context:
#file:src/main/java/dz/usthb/stock/service/report/Report.java
#file:src/main/java/dz/usthb/stock/service/report/SalesReport.java
#file:src/main/java/dz/usthb/stock/model/Sale.java
#file:src/main/java/dz/usthb/stock/model/Transaction.java

Tasks:
- List each sale and its total, then total revenue.
Done when:
- Revenue equals the sum of sale totals.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/RPT2Test.java (FakeIo is available).
Replace only the TODO RPT-2 parts. Do not change other stories. Then stop and summarise what changed.
```

## RPT-3: Purchase report and total expenses (due 29 Dec)

Branch: `feat/RPT-3`

```text
Implement story RPT-3: Purchase report and total expenses.
Context:
#file:src/main/java/dz/usthb/stock/service/report/Report.java
#file:src/main/java/dz/usthb/stock/service/report/PurchaseReport.java
#file:src/main/java/dz/usthb/stock/model/Purchase.java
#file:src/main/java/dz/usthb/stock/model/Transaction.java

Tasks:
- List each purchase with supplier and total, then total expenses.
Done when:
- Expenses equal the sum of purchase totals.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/RPT3Test.java (FakeIo is available).
Replace only the TODO RPT-3 parts. Do not change other stories. Then stop and summarise what changed.
```
