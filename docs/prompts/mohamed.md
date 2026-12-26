# Prompts for Mohamed

Read [00-how-to.md](00-how-to.md) first. One story = one branch = one new chat. Go in order.

## CAT-1: Add and list categories (due 27 Dec)

Branch: `feat/CAT-1`

```text
Implement story CAT-1: Add and list categories.
Context:
#file:src/main/java/dz/usthb/stock/service/CategoryService.java
#file:src/main/java/dz/usthb/stock/controller/CategoryController.java
#file:src/main/java/dz/usthb/stock/view/CategoryView.java
#file:src/main/java/dz/usthb/stock/model/Category.java
#file:src/main/java/dz/usthb/stock/repository/Repository.java

Tasks:
- add: save with categories.add (duplicates are already rejected there).
- findAll: return all categories.
- Controller: read ID (minimum 1), name, description; list shows ID, name, description.
Done when:
- Adding the same ID twice shows an error.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/CAT1Test.java (FakeIo is available).
Replace only the TODO CAT-1 parts. Do not change other stories. Then stop and summarise what changed.
```

## CAT-2: Update a category (due 28 Dec)

Branch: `feat/CAT-2`

```text
Implement story CAT-2: Update a category.
Context:
#file:src/main/java/dz/usthb/stock/service/CategoryService.java
#file:src/main/java/dz/usthb/stock/controller/CategoryController.java
#file:src/main/java/dz/usthb/stock/view/CategoryView.java
#file:src/main/java/dz/usthb/stock/model/Category.java

Tasks:
- Find with getById, then call rename.
Done when:
- Unknown ID shows an error.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/CAT2Test.java (FakeIo is available).
Replace only the TODO CAT-2 parts. Do not change other stories. Then stop and summarise what changed.
```

## CAT-3: Delete a category (due 28 Dec)

Branch: `feat/CAT-3`

```text
Implement story CAT-3: Delete a category.
Context:
#file:src/main/java/dz/usthb/stock/service/CategoryService.java
#file:src/main/java/dz/usthb/stock/controller/CategoryController.java
#file:src/main/java/dz/usthb/stock/view/CategoryView.java
#file:src/main/java/dz/usthb/stock/model/Product.java
#file:src/main/java/dz/usthb/stock/exception/BusinessRuleException.java

Tasks:
- Check the category exists.
- If any product has this categoryId, throw BusinessRuleException; else remove it. Ask for confirmation first.
Done when:
- A category with products cannot be deleted.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/CAT3Test.java (FakeIo is available).
Replace only the TODO CAT-3 parts. Do not change other stories. Then stop and summarise what changed.
```

## CAT-4: Products by category (due 28 Dec)

Branch: `feat/CAT-4`

```text
Implement story CAT-4: Products by category.
Context:
#file:src/main/java/dz/usthb/stock/service/CategoryService.java
#file:src/main/java/dz/usthb/stock/controller/CategoryController.java
#file:src/main/java/dz/usthb/stock/view/CategoryView.java
#file:src/main/java/dz/usthb/stock/model/Product.java

Tasks:
- Check the category exists, then return products with that categoryId.
Done when:
- No products prints a clear message.

Add JUnit 5 tests for this story in src/test/java/dz/usthb/stock/CAT4Test.java (FakeIo is available).
Replace only the TODO CAT-4 parts. Do not change other stories. Then stop and summarise what changed.
```

## DOC-1: Manual test scenarios (due 30 Dec)

Branch: `feat/DOC-1`

```text
Implement story DOC-1: Manual test scenarios.
Context:
#file:docs/requirements.md
#file:docs/test-scenarios.md

Tasks:
- Create a table: scenario, steps, expected result, pass/fail. Cover every rule of section 9 of the requirements. Then run each scenario by hand and record the real result.
Done when:
- Every failure is reported as an issue.

Replace only the TODO DOC-1 parts. Do not change other stories. Then stop and summarise what changed.
```

## DOC-2: Diagrams in Astah (due 30 Dec)

Branch: `feat/DOC-2`

By hand in Astah UML: redraw the class, use case and sequence diagrams from the docs and export them to docs/uml/. Copilot cannot do this step. Diagrams match the final code.
