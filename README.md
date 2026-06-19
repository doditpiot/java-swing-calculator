# Java Swing Calculator

**Author:** HAMAILI Ahmed-Imad

Java Swing Calculator is a small desktop calculator written in Java. The original program was a single-window calculator with hard-coded button logic. This version keeps the same idea but separates the code into clearer parts: application startup, window layout, calculation logic and shared UI styling.

The goal is simple: keep a lightweight Java desktop project while making the code easier to read, maintain and present.

## Preview

![Calculator main window](docs/screenshots/main-window.png)

## What the application does

The calculator supports:

- digit input from buttons or keyboard
- addition, subtraction, multiplication and division
- decimal numbers
- clear button
- backspace button
- division-by-zero handling
- a compact Swing interface

## Project structure

```txt
src/main/java/com/hamaili/calculator/
  Main.java              Application entry point
  CalculatorFrame.java   Swing window, display and buttons
  CalculatorEngine.java  Calculator state and arithmetic operations
  CalculatorTheme.java   Shared colors and fonts

scripts/
  windows/               Windows build and run scripts
  linux/                 Linux build and run scripts

docs/
  screenshots/           Application screenshots
  figures/               Explanatory diagrams

src/test/java/            Small dependency-free engine smoke test
```

![Program structure](docs/figures/program-structure.png)

## Calculation flow

The interface sends user actions to the calculation engine. The engine updates its internal state and returns the display value.

![Calculation flow](docs/figures/calculation-flow.png)

This split avoids mixing arithmetic logic with Swing layout code.

## Run on Windows

From the project root:

```bat
scripts\windows\build.bat
scripts\windows\run.bat
```

## Run on Linux or macOS

From the project root:

```bash
chmod +x scripts/linux/*.sh
./scripts/linux/build.sh
./scripts/linux/run.sh
```

## Run smoke tests

Linux or macOS:

```bash
./scripts/linux/test.sh
```

Windows:

```bat
scripts\windows\test.bat
```

The test script checks the calculation engine without opening the Swing interface.

## Manual build

```bash
mkdir -p build/classes
javac -encoding UTF-8 -d build/classes src/main/java/com/hamaili/calculator/*.java
java -cp build/classes com.hamaili.calculator.Main
```

On Windows PowerShell or CMD, replace `mkdir -p` with:

```bat
mkdir build\classes
```

## Notes on the refactor

The original calculator code stored most of the interface and operation handling inside a single frame class. This version keeps the program small, but moves the arithmetic rules into `CalculatorEngine` and the visual constants into `CalculatorTheme`.

That makes the code easier to follow:

- `Main` starts the application
- `CalculatorFrame` handles Swing components and user events
- `CalculatorEngine` handles calculator state and arithmetic
- `CalculatorTheme` keeps colors and fonts in one place

## Repository description

Java Swing desktop calculator with separated UI and calculation logic, keyboard support, decimal operations and a clean project structure.
