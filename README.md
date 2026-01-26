# Coding in Kotlin — Starter project

This repo is a minimal Kotlin/JVM starter for a hands-on workshop.

## Goal

Verify everyone can run the **red → green → refactor** loop in IntelliJ.

## IntelliJ quick start

- Open the project folder in IntelliJ.
- When prompted, import as a **Gradle** project.
- Wait for Gradle sync to finish.
- Run the test: `GreeterTest`.

## Quick red/green exercise

1. Open `src/test/kotlin/workshop/GreeterTest.kt`.
2. Change the expected string to something else.
3. Run the test.
   - It should fail (red).
4. Update `src/main/kotlin/workshop/Greeter.kt` to make it pass.
   - It should pass (green).
5. Refactor (rename, extract function, etc.) while keeping tests green.

## Command line check (optional)

```bash
./gradlew test
```

## Requirements

- JDK 21 (Gradle toolchains can provision it depending on your local configuration).
- Internet access the first time (to download Gradle + dependencies).
