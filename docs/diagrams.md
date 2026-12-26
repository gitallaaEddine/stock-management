# Diagrams

## Use cases

```mermaid
flowchart LR
    U((Manager)) --> A([Manage products])
    U --> B([Manage categories])
    U --> C([Manage suppliers])
    U --> D([Manage stock])
    U --> E([Record sales])
    U --> F([Record purchases])
    U --> G([View overview and reports])
```

## Sequence: create a sale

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

## Sequence: record a purchase

```mermaid
sequenceDiagram
    participant C as PurchaseController
    participant S as PurchaseService
    participant R as Repositories
    participant K as StockOperations
    C->>S: record(supplierId, quantities)
    S->>R: find supplier and products
    loop each line
        S->>K: addStock(id, qty, PURCHASE)
    end
    S->>R: save purchase
    S-->>C: purchase with total
```

## Sequence: delete a category

```mermaid
sequenceDiagram
    participant C as CategoryController
    participant S as CategoryService
    participant P as Repository Product
    C->>S: delete(id)
    S->>P: findAll()
    alt category has products
        S-->>C: BusinessRuleException
    else empty
        S-->>C: deleted
    end
```

## SADT (function-oriented view)

Controls: business rules. Mechanism: the Java application.

```mermaid
flowchart LR
    I[Requests and data] --> A0[A-0 Manage stock]
    R[Business rules] --> A0
    A0 --> O[Confirmations, lists, reports]
```

```mermaid
flowchart TD
    A1[A1 Manage catalogue] -->|products| A2[A2 Manage stock]
    A3[A3 Manage purchases] -->|quantities in| A2
    A4[A4 Manage sales] -->|quantities out| A2
    A2 -->|levels| A5[A5 Report]
    A3 -->|expenses| A5
    A4 -->|revenue| A5
```

## Conceptual data model (data-oriented view)

```mermaid
erDiagram
    CATEGORY ||--o{ PRODUCT : groups
    SUPPLIER ||--o{ PURCHASE : delivers
    PURCHASE ||--|{ PURCHASE_LINE : contains
    PRODUCT ||--o{ PURCHASE_LINE : appears_in
    SALE ||--|{ SALE_LINE : contains
    PRODUCT ||--o{ SALE_LINE : appears_in
    PRODUCT ||--o{ STOCK_MOVEMENT : has
```
