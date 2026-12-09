# Java Basics — Task 1

A collection of 10 beginner Java programs for the **Environment Setup & Basic Syntax** task.

## Requirements

- JDK 17 or newer
- IntelliJ IDEA Community Edition, Eclipse, or a terminal

## Project structure

```text
Java-Basics-Task-1/
├── src/
│   ├── HelloWorld.java
│   ├── TemperatureConverter.java
│   ├── EvenOddChecker.java
│   ├── MultiplicationTable.java
│   ├── DigitCounter.java
│   ├── FibonacciSeries.java
│   ├── PrimeChecker.java
│   ├── DayFinder.java
│   ├── ArrayOperations.java
│   └── CircleOperations.java
├── .gitignore
└── README.md
```

## Programs

| # | File | Concepts |
|---|---|---|
| 1 | `HelloWorld.java` | Class structure, `main`, console output |
| 2 | `TemperatureConverter.java` | Variables, `double`, arithmetic, formatted output |
| 3 | `EvenOddChecker.java` | Modulo operator, ternary operator |
| 4 | `MultiplicationTable.java` | `for` loop, formatted output |
| 5 | `DigitCounter.java` | `while` loop, integer division |
| 6 | `FibonacciSeries.java` | Loops, variable updates, sequence generation |
| 7 | `PrimeChecker.java` | Boolean flag, divisor checking, early termination |
| 8 | `DayFinder.java` | Modern `switch` expression |
| 9 | `ArrayOperations.java` | Arrays, enhanced `for` loop, sum and average |
| 10 | `CircleOperations.java` | Methods, parameters, return values, `Math.PI` |

## Compile and run

Open a terminal in the project root.

Compile all programs:

```bash
javac -d out src/*.java
```

Run any program by using its class name. For example:

```bash
java -cp out HelloWorld
java -cp out TemperatureConverter
java -cp out PrimeChecker
```

Each program is independent. Run one at a time.

## IDE instructions

1. Install JDK 17 or newer.
2. Open this folder in IntelliJ IDEA or Eclipse.
3. Configure the project SDK/JRE to use JDK 17 or newer.
4. Open a Java file inside `src`.
5. Run the class containing `public static void main(String[] args)`.

## Notes

- Interactive programs read values from the console using `Scanner`.
- Programs validate input before processing it.
- `DigitCounter` treats zero as a one-digit number and ignores a minus sign.
- `FibonacciSeries` accepts 1–93 terms to stay within Java's `long` range.
- `DayFinder` uses Monday = 1 through Sunday = 7.
- `ArrayOperations` accepts between 1 and 100 integers.

## Learning outcomes

This repository demonstrates basic Java syntax, primitive data types, operators, conditional statements, loops, arrays, methods, console input, and simple input validation.
