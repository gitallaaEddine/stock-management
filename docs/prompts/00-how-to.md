# How to do your part (same for all four)

You do this **once**. Due **29 Dec**. We use **GitHub Desktop**: only buttons, no commands.

## Before you start
- Accept the GitHub invitation sent to your email.
- Install [GitHub Desktop](https://desktop.github.com), Eclipse and JDK 17. Sign in to GitHub Desktop.
- Youcef also installs Astah UML (for the diagrams).

## Steps
1. **Download the project:** File > Clone repository > choose the project > Clone.
2. **Make your own copy to work in (a "branch"):** check "Current branch" says `dev`, click **Fetch origin**, then Current branch > New branch > type the branch name from your file > Create.
3. **Open it:** in Eclipse, File > Import > Maven > Existing Maven Projects > choose the cloned folder.
4. **Write the code:** open your file in `docs/prompts/`, run its prompt in your AI assistant, and put the code in the files it names.
5. **Test:** right-click the project > Run As > Maven test. Continue only when you see BUILD SUCCESS.
6. **Save (commit):** in GitHub Desktop, check the changed files are yours, write your part name in "Summary", click **Commit**.
7. **Upload (push):** click **Publish branch**.
8. **Ask for review (pull request):** click **Create Pull Request**, then on the web page check it says **base: dev**, write `Closes #` and your task number, and confirm. Send the link to Allaa.

You are done. If the reviewer asks for a fix: change the code, **Commit**, then **Push origin**.

## Help
- The AI times out: ask for one task line at a time.
- Red error or "conflict": do not guess. Send a screenshot to Allaa or Moncef.
- Never attach the course PDFs. Read your code: you must explain it at the presentation.
