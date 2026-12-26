# Architecture

## Choice: one modular program with MVC

| Factor (course, chapter 2) | Consequence |
|---|---|
| One user, terminal, no network | Monolithic deployment; distribution is not needed |
| Seven features built by four people | Modular: one service, controller and view per feature |
| Short deadline, small team | No frameworks |
| Maintainability and testing | MVC, dependencies on interfaces |

## Components

```mermaid
flowchart TD
    Main[app: composition root] --> C[controller]
    C --> V[view]
    C --> S[service]
    S --> R[repository interface]
    S --> M[model]
    I[in-memory repository] -.implements.-> R
    V -.implements.-> O[observer interface]
    S --> O
```

## Deployment

```mermaid
flowchart LR
    subgraph PC[User computer]
        subgraph JVM[Java 17 virtual machine]
            App[stock-management.jar]
        end
        T[Terminal] <--> App
    end
```

## Class diagram (domain and main abstractions)

```mermaid
classDiagram
    class Identifiable { <<interface>> getId() }
    class Repository~T~ { <<interface>> add(T) findById(int) findAll() remove(int) }
    class Product { quantity increaseStock(int) decreaseStock(int) isLowStock() stockValue() }
    class Category
    class Supplier
    class Transaction { <<abstract>> addLine(Product,int) total() }
    class TransactionLine { quantity unitPrice subtotal() }
    class StockOperations { <<interface>> addStock() removeStock() }
    class StockObserver { <<interface>> onStockChanged(Product) }
    class Report { <<interface>> title() generate() }
    Identifiable <|.. Product
    Identifiable <|.. Category
    Identifiable <|.. Supplier
    Identifiable <|.. Transaction
    Repository <|.. InMemoryRepository
    Transaction <|-- Sale
    Transaction <|-- Purchase
    Transaction *-- "1..*" TransactionLine
    Category "1" <-- "0..*" Product
    Purchase ..> Supplier
    StockOperations <|.. StockService
    StockService o-- StockObserver
    StockObserver <|.. LowStockAlert
    Report <|.. InventoryReport
    Report <|.. LowStockReport
    Report <|.. OutOfStockReport
    Report <|.. SalesReport
    Report <|.. PurchaseReport
```
