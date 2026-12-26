# Moncef: Products and purchases

Follow [00-how-to.md](00-how-to.md).
Branch name: `feat/products-purchases`. Due **29 Dec**.

```text
Implement my whole part: Products and purchases.
Context (attach these files and .github/copilot-instructions.md):
#file:src/main/java/dz/usthb/stock/service/ProductService.java
#file:src/main/java/dz/usthb/stock/controller/ProductController.java
#file:src/main/java/dz/usthb/stock/view/ProductView.java
#file:src/main/java/dz/usthb/stock/service/PurchaseService.java
#file:src/main/java/dz/usthb/stock/controller/PurchaseController.java
#file:src/main/java/dz/usthb/stock/view/PurchaseView.java
#file:src/main/java/dz/usthb/stock/service/StockOperations.java
#file:src/main/java/dz/usthb/stock/repository/Repository.java
#file:src/main/java/dz/usthb/stock/model/Product.java
#file:src/main/java/dz/usthb/stock/model/Purchase.java
#file:src/main/java/dz/usthb/stock/model/Transaction.java
#file:src/main/java/dz/usthb/stock/model/TransactionLine.java

Tasks, in this order:
- PRD-1: add (category must exist; duplicate ID is an error). Read all attributes with InputReader. List shows ID, name, selling price, quantity.
- PRD-2: check product and category exist, then Product.update. Never change quantity. A rejected update changes nothing.
- PRD-3: confirm, then remove. Unknown ID is an error.
- PRD-4: a number searches by ID, other text searches names (partial, case-insensitive). Details show all attributes plus category name (add categoryName(int) to ProductService). Clear message if no match.
- PUR-1: read supplier ID and lines. Validate supplier, products, quantities (including int overflow) BEFORE changing anything; add lines, add stock (PURCHASE), save. Total uses purchase prices.
- PUR-2: history shows ID, date, supplier name, total. Clear message if empty.
- PUR-3: details show supplier, lines, subtotals, total. Unknown ID gives an error.

Rules:
- Replace only the TODOs of these stories. Do not change other members' files, Main, model or repository.
- Other parts may still be TODO: in tests, fill repositories directly and use a fake for StockOperations if needed.
- Add JUnit 5 tests in src/test/java/dz/usthb/stock/MoncefPartTest.java (FakeIo is available).
- At the end, list every file you created or changed.
```
