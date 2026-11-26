# Exercise: Methods and Conditions

Exercise code for the lesson **Exercise: Methods and Conditions** in the Java Full-Stack Bootcamp on [ask-codey.com](https://www.ask-codey.com).

Three small businesses need your help: a backyard basketball league, Claire's cookie shop, and Elliot's lawn-care business. Each needs a few calculations, and each calculation is a method for you to write in `src/main/java`: `BackyardBasketball.java`, `ClairesCookies.java` and `ElliotsYardCare.java`. Tests check every method.

## What to do

Every method is already declared, with its parameters and return type, and returns `0`, `false` or `""` for now. The comment above it says what it should return, with examples. Replace the `// Your code here.` line and the placeholder `return` with your own code.

## Run it

```bash
java src/main/java/Main.java
```

`Main.java` is yours to try your methods in. In IntelliJ IDEA, open this folder as a project (choose the `pom.xml` file if it asks), then click the green **Run** arrow beside `main` in `Main.java`.

## Check your work

```bash
./mvnw test
```

On Windows in PowerShell, write `.\mvnw test` instead. The first run downloads Maven, so it takes a minute.

In IntelliJ IDEA, right-click a test class in `src/test/java`, such as `ClairesCookiesTests`, and choose **Run 'ClairesCookiesTests'**.

At first almost every test fails: that is expected. Each method you finish turns its tests green. A failing test's name says which values it used and what it expected.

## The rules

- Change only the method bodies. Leave each method's name, parameters and return type as they are, or the tests can't call it.
- Money is a `double` in this course. Round money to the nearest cent with `Math.round(amount * 100) / 100.0`.
- Give every value a meaningful name. Don't use magic numbers.

## Hand it in

When it works, push your solution to a public repo of your own on GitHub, then paste that repo's address into **Submit your exercise** on the lesson page at [ask-codey.com](https://www.ask-codey.com). That's what completes the lesson. The lesson page shows the Git commands, step by step.
