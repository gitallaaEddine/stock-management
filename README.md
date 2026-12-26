# Stock Management

Terminal stock management system in Java, built for Software Engineering 2 (L3 ISIL B, USTHB, 2026-2027). The focus is design: MVC, GRASP, SOLID and four GoF patterns.

## Run

Needs JDK 17+ and Maven 3.8+. Eclipse: *File > Import > Maven > Existing Maven Projects*.

```bash
mvn verify
java -jar target/stock-management.jar
```

Data is kept in memory and is lost when the program exits.

## Status

The foundation (models, repository, menus, validation) works. Features marked `TODO` print "Not implemented yet" until their part is merged.

## Team

| Member | Part |
|---|---|
| Allaa (lead) | Stock, sales, integration |
| Moncef | Products, purchases |
| Youcef | Suppliers, inventory overview, diagrams |
| Mohamed | Categories, reports, test scenarios |

## Documentation

- [Requirements and business rules](docs/requirements.md)
- [Architecture](docs/architecture.md)
- [Design principles in this code](docs/design-principles.md)
- [Diagrams](docs/diagrams.md)
- [Backlog](docs/backlog.md)
- [How to do your part](docs/prompts/00-how-to.md)
- [How to contribute](CONTRIBUTING.md)
