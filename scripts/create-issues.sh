#!/usr/bin/env bash
# Creates one GitHub issue per story. Run ONCE, from the repo folder, after `gh auth login`.
# Optional assignees (collaborators must have accepted the invite):
#   ALLAA=user MONCEF=user YOUCEF=user MOHAMED=user ./scripts/create-issues.sh
set -euo pipefail

issue() { # title, label, assignee, body
  local args=(--title "$1" --label "$2" --body "$4")
  if [ -n "$3" ]; then args+=(--assignee "$3"); fi
  gh issue create "${args[@]}"
}

gh label create "Allaa" --force
gh label create "Moncef" --force
gh label create "Youcef" --force
gh label create "Mohamed" --force

issue "STK-1: Add and remove stock" "Allaa" "${ALLAA:-}" "$(cat <<'EOF'
Owner: Allaa. 5 points. Due 27 Dec.

- [ ] addStock/removeStock: load the product by ID, call increaseStock/decreaseStock, record a StockMovement (IN or OUT).
- [ ] Controller add/remove: read product ID and quantity (minimum 1), reason MANUAL.
- [ ] Unknown product or too large a removal gives an error and records nothing.

Prompt: docs/prompts/allaa.md
EOF
)"
issue "STK-2: Current quantities and movement history" "Allaa" "${ALLAA:-}" "$(cat <<'EOF'
Owner: Allaa. 2 points. Due 27 Dec.

- [ ] history() returns an unmodifiable copy.
- [ ] Show ID, name, quantity for every product; show movements with date, type, reason, quantity.
- [ ] Empty lists print a clear message.

Prompt: docs/prompts/allaa.md
EOF
)"
issue "STK-3: Low-stock alert (Observer)" "Allaa" "${ALLAA:-}" "$(cat <<'EOF'
Owner: Allaa. 3 points. Due 28 Dec.

- [ ] addObserver keeps the observer; notify all observers after every successful change.
- [ ] LowStockAlert prints a warning when the product is low or out of stock.
- [ ] StockService knows only the StockObserver interface. A failed operation notifies nobody.

Prompt: docs/prompts/allaa.md
EOF
)"
issue "STK-4: Low-stock and out-of-stock lists" "Allaa" "${ALLAA:-}" "$(cat <<'EOF'
Owner: Allaa. 2 points. Due 28 Dec.

- [ ] Filter with Product.isLowStock() and Product.isOutOfStock().
- [ ] A product with quantity 0 is out of stock, not low stock.

Prompt: docs/prompts/allaa.md
EOF
)"
issue "SAL-1: Create a sale with several products" "Allaa" "${ALLAA:-}" "$(cat <<'EOF'
Owner: Allaa. 5 points. Due 29 Dec.

- [ ] Controller loops: product ID, quantity, "add another?". Merge repeated products with Map.merge.
- [ ] Service: reject an empty sale; check every product exists and has enough stock BEFORE changing anything; then add lines, remove stock (reason SALE), save.
- [ ] Show the total.
- [ ] If one line fails, no stock changes and no sale is saved.

Prompt: docs/prompts/allaa.md
EOF
)"
issue "SAL-2: Sales history" "Allaa" "${ALLAA:-}" "$(cat <<'EOF'
Owner: Allaa. 1 points. Due 29 Dec.

- [ ] List ID, date, number of lines, total.
- [ ] Empty history prints a clear message.

Prompt: docs/prompts/allaa.md
EOF
)"
issue "SAL-3: Sale details" "Allaa" "${ALLAA:-}" "$(cat <<'EOF'
Owner: Allaa. 2 points. Due 29 Dec.

- [ ] Read a sale ID and show every line with subtotal, then the total.
- [ ] Unknown ID gives an error.

Prompt: docs/prompts/allaa.md
EOF
)"
issue "PUR-1: Record a purchase" "Allaa" "${ALLAA:-}" "$(cat <<'EOF'
Owner: Allaa. 5 points. Due 29 Dec.

- [ ] Read supplier ID, then lines like a sale.
- [ ] Validate supplier, products and quantities (including int overflow) before changing anything; then add lines, add stock (reason PURCHASE), save.
- [ ] Invalid input changes nothing. The total uses purchase prices.

Prompt: docs/prompts/allaa.md
EOF
)"
issue "PUR-2: Purchase history" "Allaa" "${ALLAA:-}" "$(cat <<'EOF'
Owner: Allaa. 1 points. Due 29 Dec.

- [ ] List ID, date, supplier name, total.
- [ ] Empty history prints a clear message.

Prompt: docs/prompts/allaa.md
EOF
)"
issue "PUR-3: Purchase details" "Allaa" "${ALLAA:-}" "$(cat <<'EOF'
Owner: Allaa. 2 points. Due 29 Dec.

- [ ] Read a purchase ID and show supplier, lines, subtotals and total.
- [ ] Unknown ID gives an error.

Prompt: docs/prompts/allaa.md
EOF
)"
issue "CAT-1: Add and list categories" "Mohamed" "${MOHAMED:-}" "$(cat <<'EOF'
Owner: Mohamed. 3 points. Due 27 Dec.

- [ ] add: save with categories.add (duplicates are already rejected there).
- [ ] findAll: return all categories.
- [ ] Controller: read ID (minimum 1), name, description; list shows ID, name, description.
- [ ] Adding the same ID twice shows an error.

Prompt: docs/prompts/mohamed.md
EOF
)"
issue "CAT-2: Update a category" "Mohamed" "${MOHAMED:-}" "$(cat <<'EOF'
Owner: Mohamed. 2 points. Due 28 Dec.

- [ ] Find with getById, then call rename.
- [ ] Unknown ID shows an error.

Prompt: docs/prompts/mohamed.md
EOF
)"
issue "CAT-3: Delete a category" "Mohamed" "${MOHAMED:-}" "$(cat <<'EOF'
Owner: Mohamed. 3 points. Due 28 Dec.

- [ ] Check the category exists.
- [ ] If any product has this categoryId, throw BusinessRuleException; else remove it. Ask for confirmation first.
- [ ] A category with products cannot be deleted.

Prompt: docs/prompts/mohamed.md
EOF
)"
issue "CAT-4: Products by category" "Mohamed" "${MOHAMED:-}" "$(cat <<'EOF'
Owner: Mohamed. 2 points. Due 28 Dec.

- [ ] Check the category exists, then return products with that categoryId.
- [ ] No products prints a clear message.

Prompt: docs/prompts/mohamed.md
EOF
)"
issue "PRD-1: Add and list products" "Moncef" "${MONCEF:-}" "$(cat <<'EOF'
Owner: Moncef. 5 points. Due 27 Dec.

- [ ] add: the category must exist, then save.
- [ ] Controller reads all attributes with InputReader; list shows ID, name, selling price, quantity.
- [ ] Duplicate ID or unknown category shows an error.

Prompt: docs/prompts/moncef.md
EOF
)"
issue "PRD-2: Update a product" "Moncef" "${MONCEF:-}" "$(cat <<'EOF'
Owner: Moncef. 3 points. Due 28 Dec.

- [ ] Check product and category exist, then call Product.update. Do not change quantity here.
- [ ] A rejected update changes nothing.

Prompt: docs/prompts/moncef.md
EOF
)"
issue "PRD-3: Delete a product" "Moncef" "${MONCEF:-}" "$(cat <<'EOF'
Owner: Moncef. 2 points. Due 28 Dec.

- [ ] Ask for confirmation, then remove.
- [ ] Unknown ID shows an error. Sales history stays readable.

Prompt: docs/prompts/moncef.md
EOF
)"
issue "PRD-4: Search and product details" "Moncef" "${MONCEF:-}" "$(cat <<'EOF'
Owner: Moncef. 3 points. Due 28 Dec.

- [ ] Search: a number searches by ID, any other text searches names (case-insensitive, partial).
- [ ] Details show all attributes plus category name (add a categoryName(int) method to ProductService).
- [ ] No match prints a clear message.

Prompt: docs/prompts/moncef.md
EOF
)"
issue "RPT-1: Inventory, low-stock and out-of-stock reports" "Moncef" "${MONCEF:-}" "$(cat <<'EOF'
Owner: Moncef. 3 points. Due 29 Dec.

- [ ] Implement generate(): return text, do not print. Inventory report lists quantity and value per product and the total value.
- [ ] Empty data gives a clear message.

Prompt: docs/prompts/moncef.md
EOF
)"
issue "RPT-2: Sales report and total revenue" "Moncef" "${MONCEF:-}" "$(cat <<'EOF'
Owner: Moncef. 3 points. Due 29 Dec.

- [ ] List each sale and its total, then total revenue.
- [ ] Revenue equals the sum of sale totals.

Prompt: docs/prompts/moncef.md
EOF
)"
issue "RPT-3: Purchase report and total expenses" "Moncef" "${MONCEF:-}" "$(cat <<'EOF'
Owner: Moncef. 3 points. Due 29 Dec.

- [ ] List each purchase with supplier and total, then total expenses.
- [ ] Expenses equal the sum of purchase totals.

Prompt: docs/prompts/moncef.md
EOF
)"
issue "SUP-1: Add and list suppliers" "Youcef" "${YOUCEF:-}" "$(cat <<'EOF'
Owner: Youcef. 3 points. Due 27 Dec.

- [ ] add and findAll use the repository.
- [ ] Controller reads ID, name, phone, email, address; list shows all of them.
- [ ] Invalid email, phone or duplicate ID shows an error.

Prompt: docs/prompts/youcef.md
EOF
)"
issue "SUP-2: Update and delete suppliers" "Youcef" "${YOUCEF:-}" "$(cat <<'EOF'
Owner: Youcef. 3 points. Due 28 Dec.

- [ ] Update: getById, then Supplier.update. Delete: confirm, check it exists, remove.
- [ ] Purchase history still shows the supplier name after deletion.

Prompt: docs/prompts/youcef.md
EOF
)"
issue "SUP-3: Search a supplier" "Youcef" "${YOUCEF:-}" "$(cat <<'EOF'
Owner: Youcef. 2 points. Due 28 Dec.

- [ ] Match ID, or part of the name (case-insensitive).
- [ ] No match prints a clear message.

Prompt: docs/prompts/youcef.md
EOF
)"
issue "SUP-4: Products of a supplier" "Youcef" "${YOUCEF:-}" "$(cat <<'EOF'
Owner: Youcef. 3 points. Due 29 Dec.

- [ ] A supplier's products are those found in purchases from that supplier. Return each existing product once.
- [ ] Test by building a Purchase directly; do not wait for PUR-1.
- [ ] No purchases prints a clear message.

Prompt: docs/prompts/youcef.md
EOF
)"
issue "INV-1: Inventory totals" "Youcef" "${YOUCEF:-}" "$(cat <<'EOF'
Owner: Youcef. 3 points. Due 29 Dec.

- [ ] Fill InventorySummary: counts, total units (long), low-stock count, out-of-stock count, total value = sum of stockValue().
- [ ] Works with no data (all zeros).

Prompt: docs/prompts/youcef.md
EOF
)"
issue "INV-2: Show inventory overview" "Youcef" "${YOUCEF:-}" "$(cat <<'EOF'
Owner: Youcef. 2 points. Due 29 Dec.

- [ ] Display the seven values of the summary, one per line.
- [ ] Value is shown with 2 decimals and DZD.

Prompt: docs/prompts/youcef.md
EOF
)"
issue "DOC-1: Manual test scenarios" "Mohamed" "${MOHAMED:-}" "$(cat <<'EOF'
Owner: Mohamed. 2 points. Due 30 Dec.

- [ ] Create a table: scenario, steps, expected result, pass/fail. Cover every rule of section 9 of the requirements. Then run each scenario by hand and record the real result.
- [ ] Every failure is reported as an issue.

Prompt: docs/prompts/mohamed.md
EOF
)"
issue "DOC-2: Diagrams in Astah" "Mohamed" "${MOHAMED:-}" "$(cat <<'EOF'
Owner: Mohamed. 3 points. Due 30 Dec.

- [ ] By hand in Astah UML: redraw the class, use case and sequence diagrams from the docs and export them to docs/uml/. Copilot cannot do this step.
- [ ] Diagrams match the final code.

Prompt: docs/prompts/mohamed.md
EOF
)"
issue "QA-1: Integration and release" "Allaa" "${ALLAA:-}" "$(cat <<'EOF'
Owner: Allaa. 3 points. Due 30 Dec.

- [ ] Run all test scenarios, search the code for TODO, then remove the UnsupportedOperationException catch in Menu and its test.
- [ ] Update diagrams if classes changed. Tag v1.0.
- [ ] mvn verify passes on main and no TODO remains.

Prompt: docs/prompts/allaa.md
EOF
)"
