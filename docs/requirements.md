# Requirements

## Functional

1. **Products:** add, update, delete, list, search by ID or name, view details. Attributes: ID, name, description, category, purchase price, selling price, quantity, minimum stock threshold.
2. **Categories:** add, update, delete, list, list products of a category.
3. **Suppliers:** add, update, delete, list, search, view associated products. Attributes: ID, name, phone, email, address.
4. **Stock:** add, remove, check quantities, movement history, low-stock list, out-of-stock list.
5. **Sales:** create with several products and quantities, automatic total, stock update, history, details.
6. **Purchases:** record from a supplier with several products, total, stock update, history, details.
7. **Inventory overview:** number of products, categories, suppliers, units, low-stock and out-of-stock products, total value.
8. **Reports:** inventory, low stock, out of stock, sales, purchases, total revenue, total expenses.
9. **Validation:** no duplicate product or category IDs, no negative prices or quantities, no sale above stock, no operation on unknown products, no deletion of a category containing products, all inputs checked.

## Non-functional

Terminal only, Java 17, data in memory, maintainable and testable design.

## Team decisions (check them with the teacher if in doubt)

- Out of stock means quantity = 0. Low stock means 0 < quantity <= minimum threshold.
- Inventory value = sum of quantity x purchase price. Currency: DZD.
- A supplier's products are those bought from that supplier.
- A purchase uses the product's current purchase price. A sale uses the selling price.
- The quantity of an existing product changes only through stock movements.
- History keeps a copy of names and prices, so deleting a product or supplier does not break it.
