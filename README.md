# Java Console Calculator

This project is a basic calculator that runs in the terminal and demonstrates fundamental Java concepts:

- Reading user input with `Scanner`
- Organizing logic into reusable methods
- Using loops and conditionals to control program flow
- Handling invalid input and exceptional situations (such as division by zero)

## Prerequisites

- Java Development Kit (JDK) 17 or later (any modern LTS release works)
- A terminal or command prompt

To verify Java is installed, run:

```
java -version
```

You should see the installed version number.

## Project Structure

```
.
├── README.md
└── src
    └── Calculator.java
```

`Calculator.java` contains the entire console application.

## How It Works

1. The program repeatedly displays a menu of operations (addition, subtraction, multiplication, division, exit).
2. The user chooses an operation.
3. The program prompts for two numbers and calls the corresponding arithmetic method.
4. The result is printed with four decimal places.
5. The loop continues until the user selects *Exit*.
6. Division by zero is handled gracefully by showing an error message instead of terminating the program.

Key methods inside `Calculator.java`:

- `add`, `subtract`, `multiply`, `divide`: Perform arithmetic. Division throws an exception when the second argument is zero.
- `performOperation`: Collects user inputs, invokes the chosen operation, and prints the result.
- `readDouble` and `readMenuChoice`: Validate and parse user input to avoid crashes from invalid entries.

## Running the Program

From the project root:

```
javac src/Calculator.java
java -cp src Calculator
```

Example session:

```
============================
Simple Java Console Calculator
============================
Select an operation:
  1. Addition (+)
  2. Subtraction (-)
  3. Multiplication (*)
  4. Division (/)
  5. Exit
Enter your choice (1-5): 3
Enter the first number: 6
Enter the second number: 7
Multiplication result: 42.0000
```

## Extending the Calculator

Ideas for future enhancements:

- Support additional operations (modulo, exponentiation, square root).
- Track calculation history during the session.
- Allow chaining results (use the previous answer as the first operand).
- Add automated tests using JUnit.

## Interview Question Prompts

Reflect on these questions as you explore or extend the calculator:

1. What is method overloading?
2. How do you handle divide-by-zero?
3. Difference between `==` and `.equals()`?
4. What are the basic data types in Java?
5. How is `Scanner` used for input?
6. Explain the role of a loop.
7. Difference between `while` and `for` loops?
8. What is the JVM?
9. How is Java platform-independent?
10. How do you debug a Java program?

Use the project as a hands-on reference while considering each topic.


