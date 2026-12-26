# Backlog

Submission: **31 December 2026**. One member, one part, one pull request.

| Date | Goal |
|---|---|
| 29 Dec | All four parts delivered and merged |
| 30 Dec | Run test scenarios, fix bugs, diagrams, freeze |
| 31 Dec | Submit |

## Allaa: Stock and sales
STK-1..4, SAL-1..3, QA-1 (23 points), branch `feat/stock-sales`

- [ ] STK-1: addStock/removeStock load the product, call increaseStock/decreaseStock, record a StockMovement (IN/OUT). Controller reads ID and quantity (min 1), reason MANUAL. A failed operation records nothing.
- [ ] STK-2: history() returns an unmodifiable copy. Show ID, name, quantity of every product, and movements with date, type, reason, quantity. Clear message if empty.
- [ ] STK-3: keep observers and notify them after every successful change only. LowStockAlert warns on low or out of stock. StockService knows only StockObserver.
- [ ] STK-4: list low-stock and out-of-stock products with isLowStock()/isOutOfStock(). Quantity 0 is out of stock, not low.
- [ ] SAL-1: loop on product ID, quantity, "add another?"; merge repeats with Map.merge. Reject an empty sale; check all products and stock BEFORE changing anything; add lines, remove stock (SALE), save, show total.
- [ ] SAL-2: history shows ID, date, number of lines, total. Clear message if empty.
- [ ] SAL-3: details show lines, subtotals, total. Unknown ID gives an error.
- [ ] QA-1 (30 Dec, separate branch): run all scenarios by hand and record results, no TODO left, remove the UnsupportedOperationException catch in Menu and its test, update diagrams.md, mvn verify, tag v1.0.

## Moncef: Products and purchases
PRD-1..4, PUR-1..3 (21 points), branch `feat/products-purchases`

- [ ] PRD-1: add (category must exist; duplicate ID is an error). Read all attributes with InputReader. List shows ID, name, selling price, quantity.
- [ ] PRD-2: check product and category exist, then Product.update. Never change quantity. A rejected update changes nothing.
- [ ] PRD-3: confirm, then remove. Unknown ID is an error.
- [ ] PRD-4: a number searches by ID, other text searches names (partial, case-insensitive). Details show all attributes plus category name (add categoryName(int) to ProductService). Clear message if no match.
- [ ] PUR-1: read supplier ID and lines. Validate supplier, products, quantities (including int overflow) BEFORE changing anything; add lines, add stock (PURCHASE), save. Total uses purchase prices.
- [ ] PUR-2: history shows ID, date, supplier name, total. Clear message if empty.
- [ ] PUR-3: details show supplier, lines, subtotals, total. Unknown ID gives an error.

## Youcef: Suppliers, inventory and diagrams
SUP-1..4, INV-1..2, DOC-2 (21 points), branch `feat/suppliers-inventory`

- [ ] SUP-1: add and list (ID, name, phone, email, address). Invalid email, phone or duplicate ID shows an error.
- [ ] SUP-2: update with getById then Supplier.update. Delete: confirm, check it exists, remove. Purchase history keeps the name.
- [ ] SUP-3: search by ID or part of the name (case-insensitive). Clear message if no match.
- [ ] SUP-4: products found in purchases from that supplier, each existing product once. Clear message if none.
- [ ] INV-1: fill InventorySummary: products, categories, suppliers, units (long), low stock, out of stock, value = sum of stockValue(). All zeros when empty.
- [ ] INV-2: show the seven values, one per line; value with 2 decimals and DZD.
- [ ] DOC-2 (same pull request): redraw class, use case and sequence diagrams by hand in Astah, export to docs/uml/.

## Mohamed: Categories, reports and test scenarios
CAT-1..4, RPT-1..3, DOC-1 (19 points), branch `feat/categories-reports`

- [ ] CAT-1: add and list (ID min 1, name, description). Same ID twice shows an error.
- [ ] CAT-2: getById then rename. Unknown ID shows an error.
- [ ] CAT-3: check it exists, confirm, refuse with BusinessRuleException if any product uses it, else remove.
- [ ] CAT-4: check the category exists, list its products. Clear message if none.
- [ ] RPT-1: inventory (quantity and value per product, total value), low-stock and out-of-stock reports. generate() returns text, never prints. Clear message if empty.
- [ ] RPT-2: each sale with its total, then total revenue.
- [ ] RPT-3: each purchase with supplier and total, then total expenses.
- [ ] DOC-1: in docs/test-scenarios.md write scenario, steps, expected, pass/fail for every rule of section 9 of the requirements. Leave the results empty; Allaa runs them after the merge.
