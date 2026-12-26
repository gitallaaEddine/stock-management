# How to use the prompts

The 408 "Timed out reading request body" error means the request was too large to send in time. So:

1. **Never attach the course PDFs.** Their rules are summarised in [design-principles.md](../design-principles.md) and `.github/copilot-instructions.md`.
2. Open a **new chat** for each prompt.
3. Attach only the files listed in the prompt. `#file:` works in VS Code; in another editor, attach them by hand. If `copilot-instructions.md` is not loaded automatically, attach it too.
4. Read the diff before you accept it, then run `mvn verify`.
5. If it still times out, ask for one bullet of the prompt at a time.
6. You must be able to explain your code at the presentation. Ask: "Explain this class and which principle it applies."
