# Manual test scenarios (DOC-1)

Run each scenario in a fresh application session or reset the in-memory data between scenarios. Enter the listed data through the terminal menus. Leave **Pass** empty until the manual run is performed.

| # | Scenario | Steps | Expected | Pass |
|---|---|---|---|---|
| 1 | Duplicate product ID is rejected | Add a category. Add product ID `10`, then try adding another product with ID `10`. | The second add reports a duplicate ID. The original product remains unchanged and there is still only one product with ID `10`. | |
| 2 | Duplicate category ID is rejected | Add category ID `1`, then try adding another category with ID `1`. | The second add reports a duplicate ID. The original category remains unchanged and there is still only one category with ID `1`. | |
| 3 | Negative purchase price is rejected | Add a valid category. Start adding a product and enter purchase price `-1`. | The input is rejected and asks for a valid non-negative price; no invalid product is saved. | |
| 4 | Negative selling price is rejected | Add a valid category. Start adding a product and enter selling price `-1`. | The input is rejected and asks for a valid non-negative price; no invalid product is saved. | |
| 5 | Negative quantity is rejected | Start adding a product with quantity `-1`; also try a stock movement with quantity `-1`. | Each negative quantity is rejected. Product quantity and stock remain unchanged. | |
| 6 | Sale above available stock is rejected | Create a product with quantity `2`. Attempt a sale of quantity `3`. | The sale is rejected for insufficient stock. No sale is recorded and product quantity remains `2`. | |
| 7 | Unknown product operation is rejected | Try to update, delete, view, sell, or move stock for a product ID that does not exist. | Each operation reports that the product was not found; no other product or stock data changes. | |
| 8 | Category in use cannot be deleted | Create a category and a product that uses it. Try deleting the category and confirm. | Deletion is refused with a clear business-rule error. The category and product remain. | |
| 9 | Invalid menu choice is handled | At a menu prompt, enter text instead of a number, then enter a number outside the available choices. | The application reports invalid input and prompts again; it does not crash or run an unrelated action. | |
| 10 | Invalid numeric field is handled | At a numeric field prompt, enter text such as `abc`, then a number below the allowed minimum. Finally enter a valid value. | Invalid entries are rejected with guidance and the prompt repeats. The valid value is accepted. | |
| 11 | Blank required text is handled | At a required name prompt, submit an empty string or spaces, then enter a valid name. | Blank input is rejected and the prompt repeats; the valid name is accepted. | |
