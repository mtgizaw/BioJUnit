# BioJUnit

A small Java playground for writing and testing biology-flavored code with JUnit 5.

## Run Tests

```powershell
mvn test
```

## VS Code

Install the recommended Java extensions when VS Code prompts you. The included tasks provide:

```text
Terminal > Run Build Task... > Compile Java
Terminal > Run Task... > Run JUnit Tests
Terminal > Run Task... > Run DNA Builder
```

The GUI uses JavaFX and launches through Maven with `mvn javafx:run`.

## Project Layout

```text
src/main/java/org/biojunit      Production Java code
src/test/java/org/biojunit      JUnit tests
src/main/resources/org/biojunit JavaFX styles and resources
```
