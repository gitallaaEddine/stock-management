# UML diagrams

## 1. Use cases

```mermaid
flowchart LR
    M((Manager))
    subgraph SM[Stock Management]
        A([Manage products])
        B([Manage categories])
        C([Manage suppliers])
        D([Manage stock])
        E([Record sales])
        F([Record purchases])
        G([View overview and reports])
    end
    M --- A
    M --- B
    M --- C
    M --- D
    M --- E
    M --- F
    M --- G
```

## 2. Class diagram

```mermaid
classDiagram
    class Identifiable {
        <<interface>>
        +getId() int
    }
    class Category
    class Product {
        -int quantity
        +increaseStock(int amount) void
        +decreaseStock(int amount) void
        +isLowStock() boolean
        +stockValue() BigDecimal
    }
    class Supplier
    class Transaction {
        <<abstract>>
        +addLine(Product product, int quantity) void
        +total() BigDecimal
    }
    class Sale
    class Purchase
    class TransactionLine {
        -int quantity
        -BigDecimal unitPrice
        +subtotal() BigDecimal
    }
    class Repository~T~ {
        <<interface>>
        +add(T item) void
        +findById(int id) Optional~T~
        +findAll() List~T~
        +remove(int id) boolean
    }
    class InMemoryRepository~T~
    class StockOperations {
        <<interface>>
        +addStock(int productId, int quantity, MovementReason reason) void
        +removeStock(int productId, int quantity, MovementReason reason) void
    }
    class StockService
    class StockObserver {
        <<interface>>
        +onStockChanged(Product product) void
    }
    class LowStockAlert
    class Report {
        <<interface>>
        +title() String
        +generate() String
    }
    class InventoryReport
    class LowStockReport
    class OutOfStockReport
    class SalesReport
    class PurchaseReport

    Identifiable <|.. Category
    Identifiable <|.. Product
    Identifiable <|.. Supplier
    Identifiable <|.. Transaction
    Transaction <|-- Sale
    Transaction <|-- Purchase
    Transaction *-- "1..*" TransactionLine
    Category "1" -- "0..*" Product
    Purchase ..> Supplier
    Repository <|.. InMemoryRepository
    StockOperations <|.. StockService
    StockObserver <|.. LowStockAlert
    StockService o-- StockObserver
    Report <|.. InventoryReport
    Report <|.. LowStockReport
    Report <|.. OutOfStockReport
    Report <|.. SalesReport
    Report <|.. PurchaseReport
```

## 3. Sequence: create a sale

```mermaid
sequenceDiagram
    actor U as Manager
    participant C as SaleController
    participant S as SaleService
    participant P as Repository Product
    participant T as Sale
    participant K as StockOperations
    U->>C: product IDs and quantities
    C->>S: create(quantities)
    loop each product
        S->>P: getById(id)
        S->>S: check stock
    end
    S->>T: new Sale, addLine
    loop each line
        S->>K: removeStock(id, qty, SALE)
    end
    S->>S: save sale
    S-->>C: sale
    C-->>U: total
```

## 4. Sequence: record a purchase

```mermaid
sequenceDiagram
    actor U as Manager
    participant C as PurchaseController
    participant S as PurchaseService
    participant R as Repositories
    participant K as StockOperations
    U->>C: supplier ID, product IDs and quantities
    C->>S: record(supplierId, quantities)
    S->>R: find supplier and products
    loop each line
        S->>K: addStock(id, qty, PURCHASE)
    end
    S->>R: save purchase
    S-->>C: purchase with total
    C-->>U: total
```

## 5. Sequence: delete a category

```mermaid
sequenceDiagram
    actor U as Manager
    participant C as CategoryController
    participant S as CategoryService
    participant P as Repository Product
    U->>C: category ID
    C->>S: delete(id)
    S->>P: findAll()
    alt category has products
        S-->>C: BusinessRuleException
        C-->>U: error message
    else empty
        S-->>C: deleted
        C-->>U: confirmation
    end
```
