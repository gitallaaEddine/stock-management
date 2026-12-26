# Mohamed: Categories, reports and test scenarios

Follow [00-how-to.md](00-how-to.md).
Branch name: `feat/categories-reports`. Due **29 Dec**.

```text
Implement my whole part: Categories, reports and test scenarios.
Context (attach these files and .github/copilot-instructions.md):
#file:src/main/java/dz/usthb/stock/service/CategoryService.java
#file:src/main/java/dz/usthb/stock/controller/CategoryController.java
#file:src/main/java/dz/usthb/stock/view/CategoryView.java
#file:src/main/java/dz/usthb/stock/repository/Repository.java
#file:src/main/java/dz/usthb/stock/model/Category.java
#file:src/main/java/dz/usthb/stock/model/Product.java
#file:src/main/java/dz/usthb/stock/model/Sale.java
#file:src/main/java/dz/usthb/stock/model/Purchase.java
#file:src/main/java/dz/usthb/stock/model/Transaction.java
#file:src/main/java/dz/usthb/stock/exception/BusinessRuleException.java
#file:src/main/java/dz/usthb/stock/service/report/Report.java
#file:src/main/java/dz/usthb/stock/service/report/InventoryReport.java
#file:src/main/java/dz/usthb/stock/service/report/LowStockReport.java
#file:src/main/java/dz/usthb/stock/service/report/OutOfStockReport.java
#file:src/main/java/dz/usthb/stock/service/report/SalesReport.java
#file:src/main/java/dz/usthb/stock/service/report/PurchaseReport.java
#file:docs/requirements.md
#file:docs/test-scenarios.md

Tasks, in this order:
- CAT-1: add and list (ID min 1, name, description). Same ID twice shows an error.
- CAT-2: getById then rename. Unknown ID shows an error.
- CAT-3: check it exists, confirm, refuse with BusinessRuleException if any product uses it, else remove.
- CAT-4: check the category exists, list its products. Clear message if none.
- RPT-1: inventory (quantity and value per product, total value), low-stock and out-of-stock reports. generate() returns text, never prints. Clear message if empty.
- RPT-2: each sale with its total, then total revenue.
- RPT-3: each purchase with supplier and total, then total expenses.
- DOC-1: in docs/test-scenarios.md write scenario, steps, expected, pass/fail for every rule of section 9 of the requirements. Leave the results empty; Allaa runs them after the merge.

Rules:
- Replace only the TODOs of these stories. Do not change other members' files, Main, model or repository.
- Other parts may still be TODO: in tests, fill repositories directly and use a fake for StockOperations if needed.
- Add JUnit 5 tests in src/test/java/dz/usthb/stock/MohamedPartTest.java (FakeIo is available).
- At the end, list every file you created or changed.
```
