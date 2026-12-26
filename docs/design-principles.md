# Design principles in this code

## GRASP

| Pattern | Where |
|---|---|
| Information Expert | `Product` decides low stock and value; `Transaction` computes its total |
| Creator | `Transaction.addLine` creates its own lines |
| Controller | `*Controller` receives the user's requests |
| Low Coupling, Indirection | `Repository`, `StockOperations`, `StockObserver` |
| High Cohesion | One module per feature |
| Polymorphism | `Sale` and `Purchase` prices; reports; menu entries |
| Pure Fabrication | `Check`, `InputReader`, repositories |
| Protected Variations | Storage and reports hidden behind interfaces |

## SOLID

| Principle | Where | Question before merging |
|---|---|---|
| SRP | model, service, view, controller are separate | How many reasons does this class have to change? |
| OCP | a new report is a new class, added to the list in `Main` | Did I modify working code to add a case? |
| LSP | `Sale` and `Purchase` keep the `Transaction` contract | Can a subclass replace its parent safely? |
| ISP | `StockOperations` has only two methods | Does the client use every method? |
| DIP | services receive interfaces through constructors | Does business code create a concrete technical class? |

## Design patterns

| Pattern | Where | Why it is needed |
|---|---|---|
| Singleton | `ConsoleIo` | One shared `System.in`. Only `Main` calls `getInstance()`, so DIP and tests are preserved |
| Strategy | `Report` | Interchangeable report algorithms |
| Composite | `MenuComponent`, `Menu`, `MenuItem` | Menus and sub-menus treated alike |
| Observer | `StockObserver`, `LowStockAlert` | Alerts without coupling the stock logic to the terminal |

## Quality checklist

Cohesion: can you describe the class in one sentence? Coupling: does it really need to know that other class?
