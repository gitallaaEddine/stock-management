# Project rules for Copilot

Terminal stock management app. Java 17, Maven, JUnit 5. No GUI, database, files or external libraries: data stays in memory.

Packages under `dz.usthb.stock`: `model`, `repository`, `service`, `controller`, `view`, `observer`, `exception`, `app`.

- MVC: `service` and `model` never print or read. `view` does input and output only. `controller` connects them.
- Services depend on `Repository<T>` and `StockOperations`, never on concrete classes. Only `app/Main` chooses implementations.
- Stock quantity changes only through `StockOperations`.
- Read input with `InputReader`. Report errors by throwing a `DomainException` subclass.
- Money is `BigDecimal`, never `double`.
- Validate everything before changing anything.
- Keep public signatures of the skeleton. Do not add patterns or classes the story does not need.
- Change only the files of your story. Small methods, English names.
