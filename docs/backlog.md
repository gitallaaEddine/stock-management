# Backlog

Submission: **31 December 2026**. Code freeze: 30 December. Points are relative effort (1 = small).

| Date | Goal |
|---|---|
| 26 Dec | Foundation pushed, everyone builds it (FND-1, done in this kit) |
| 27 Dec | CAT-1, PRD-1, SUP-1, STK-1, STK-2 merged |
| 28 Dec | Categories, products, suppliers, stock complete |
| 29 Dec | Sales, purchases, inventory, reports |
| 30 Dec | Tests, diagrams, integration, freeze |
| 31 Dec | Submit |

## Allaa (31 points)

### STK-1: Add and remove stock
5 points, due 27 Dec

- [ ] addStock/removeStock: load the product by ID, call increaseStock/decreaseStock, record a StockMovement (IN or OUT).
- [ ] Controller add/remove: read product ID and quantity (minimum 1), reason MANUAL.
- [ ] Done when: Unknown product or too large a removal gives an error and records nothing.

### STK-2: Current quantities and movement history
2 points, due 27 Dec

- [ ] history() returns an unmodifiable copy.
- [ ] Show ID, name, quantity for every product; show movements with date, type, reason, quantity.
- [ ] Done when: Empty lists print a clear message.

### STK-3: Low-stock alert (Observer)
3 points, due 28 Dec

- [ ] addObserver keeps the observer; notify all observers after every successful change.
- [ ] LowStockAlert prints a warning when the product is low or out of stock.
- [ ] Done when: StockService knows only the StockObserver interface. A failed operation notifies nobody.

### STK-4: Low-stock and out-of-stock lists
2 points, due 28 Dec

- [ ] Filter with Product.isLowStock() and Product.isOutOfStock().
- [ ] Done when: A product with quantity 0 is out of stock, not low stock.

### SAL-1: Create a sale with several products
5 points, due 29 Dec

- [ ] Controller loops: product ID, quantity, "add another?". Merge repeated products with Map.merge.
- [ ] Service: reject an empty sale; check every product exists and has enough stock BEFORE changing anything; then add lines, remove stock (reason SALE), save.
- [ ] Show the total.
- [ ] Done when: If one line fails, no stock changes and no sale is saved.

### SAL-2: Sales history
1 points, due 29 Dec

- [ ] List ID, date, number of lines, total.
- [ ] Done when: Empty history prints a clear message.

### SAL-3: Sale details
2 points, due 29 Dec

- [ ] Read a sale ID and show every line with subtotal, then the total.
- [ ] Done when: Unknown ID gives an error.

### PUR-1: Record a purchase
5 points, due 29 Dec

- [ ] Read supplier ID, then lines like a sale.
- [ ] Validate supplier, products and quantities (including int overflow) before changing anything; then add lines, add stock (reason PURCHASE), save.
- [ ] Done when: Invalid input changes nothing. The total uses purchase prices.

### PUR-2: Purchase history
1 points, due 29 Dec

- [ ] List ID, date, supplier name, total.
- [ ] Done when: Empty history prints a clear message.

### PUR-3: Purchase details
2 points, due 29 Dec

- [ ] Read a purchase ID and show supplier, lines, subtotals and total.
- [ ] Done when: Unknown ID gives an error.

### QA-1: Integration and release
3 points, due 30 Dec

- [ ] Run all test scenarios, search the code for TODO, then remove the UnsupportedOperationException catch in Menu and its test.
- [ ] Update diagrams if classes changed. Tag v1.0.
- [ ] Done when: mvn verify passes on main and no TODO remains.

## Moncef (22 points)

### PRD-1: Add and list products
5 points, due 27 Dec

- [ ] add: the category must exist, then save.
- [ ] Controller reads all attributes with InputReader; list shows ID, name, selling price, quantity.
- [ ] Done when: Duplicate ID or unknown category shows an error.

### PRD-2: Update a product
3 points, due 28 Dec

- [ ] Check product and category exist, then call Product.update. Do not change quantity here.
- [ ] Done when: A rejected update changes nothing.

### PRD-3: Delete a product
2 points, due 28 Dec

- [ ] Ask for confirmation, then remove.
- [ ] Done when: Unknown ID shows an error. Sales history stays readable.

### PRD-4: Search and product details
3 points, due 28 Dec

- [ ] Search: a number searches by ID, any other text searches names (case-insensitive, partial).
- [ ] Details show all attributes plus category name (add a categoryName(int) method to ProductService).
- [ ] Done when: No match prints a clear message.

### RPT-1: Inventory, low-stock and out-of-stock reports
3 points, due 29 Dec

- [ ] Implement generate(): return text, do not print. Inventory report lists quantity and value per product and the total value.
- [ ] Done when: Empty data gives a clear message.

### RPT-2: Sales report and total revenue
3 points, due 29 Dec

- [ ] List each sale and its total, then total revenue.
- [ ] Done when: Revenue equals the sum of sale totals.

### RPT-3: Purchase report and total expenses
3 points, due 29 Dec

- [ ] List each purchase with supplier and total, then total expenses.
- [ ] Done when: Expenses equal the sum of purchase totals.

## Youcef (16 points)

### SUP-1: Add and list suppliers
3 points, due 27 Dec

- [ ] add and findAll use the repository.
- [ ] Controller reads ID, name, phone, email, address; list shows all of them.
- [ ] Done when: Invalid email, phone or duplicate ID shows an error.

### SUP-2: Update and delete suppliers
3 points, due 28 Dec

- [ ] Update: getById, then Supplier.update. Delete: confirm, check it exists, remove.
- [ ] Done when: Purchase history still shows the supplier name after deletion.

### SUP-3: Search a supplier
2 points, due 28 Dec

- [ ] Match ID, or part of the name (case-insensitive).
- [ ] Done when: No match prints a clear message.

### SUP-4: Products of a supplier
3 points, due 29 Dec

- [ ] A supplier's products are those found in purchases from that supplier. Return each existing product once.
- [ ] Test by building a Purchase directly; do not wait for PUR-1.
- [ ] Done when: No purchases prints a clear message.

### INV-1: Inventory totals
3 points, due 29 Dec

- [ ] Fill InventorySummary: counts, total units (long), low-stock count, out-of-stock count, total value = sum of stockValue().
- [ ] Done when: Works with no data (all zeros).

### INV-2: Show inventory overview
2 points, due 29 Dec

- [ ] Display the seven values of the summary, one per line.
- [ ] Done when: Value is shown with 2 decimals and DZD.

## Mohamed (15 points)

### CAT-1: Add and list categories
3 points, due 27 Dec

- [ ] add: save with categories.add (duplicates are already rejected there).
- [ ] findAll: return all categories.
- [ ] Controller: read ID (minimum 1), name, description; list shows ID, name, description.
- [ ] Done when: Adding the same ID twice shows an error.

### CAT-2: Update a category
2 points, due 28 Dec

- [ ] Find with getById, then call rename.
- [ ] Done when: Unknown ID shows an error.

### CAT-3: Delete a category
3 points, due 28 Dec

- [ ] Check the category exists.
- [ ] If any product has this categoryId, throw BusinessRuleException; else remove it. Ask for confirmation first.
- [ ] Done when: A category with products cannot be deleted.

### CAT-4: Products by category
2 points, due 28 Dec

- [ ] Check the category exists, then return products with that categoryId.
- [ ] Done when: No products prints a clear message.

### DOC-1: Manual test scenarios
2 points, due 30 Dec

- [ ] Create a table: scenario, steps, expected result, pass/fail. Cover every rule of section 9 of the requirements. Then run each scenario by hand and record the real result.
- [ ] Done when: Every failure is reported as an issue.

### DOC-2: Diagrams in Astah
3 points, due 30 Dec

- [ ] By hand in Astah UML: redraw the class, use case and sequence diagrams from the docs and export them to docs/uml/. Copilot cannot do this step.
- [ ] Done when: Diagrams match the final code.

## Stretch (only after QA-1)

- [ ] `--demo` start option that loads sample data, useful for the presentation.
