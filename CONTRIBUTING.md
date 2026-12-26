# Contributing

## Workflow

1. Take your next story from [the backlog](docs/backlog.md).
2. `git switch main && git pull`, then `git switch -c feat/CAT-1`.
3. Code and test. Run `mvn verify`.
4. Commit: `feat(category): add and list categories (CAT-1)`. Types: `feat`, `fix`, `test`, `docs`, `refactor`.
5. Push and open a pull request. Link the issue with `Closes #12`.
6. One review and green CI, then squash and merge. Allaa reviews the others; Moncef reviews Allaa.

Never push directly to `main`.

## Avoiding conflicts

Each module has its own service, controller and view. Edit only yours. `Main`, `model` and `repository` are shared: tell the team before changing them.

## Definition of done

- Acceptance criteria met, tests added, `mvn verify` passes.
- No printing in services or models; no business rules in views.
- You can explain the code.

## Code style

Java naming conventions, 4 spaces, one public class per file, comments explain why.
