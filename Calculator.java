import java.util.Locale;
import java.util.Scanner;

public class Calculator {

    private static final String MENU = """
            ============================
            Simple Java Console Calculator
            ============================
            Select an operation:
              1. Addition (+)
              2. Subtraction (-)
              3. Multiplication (*)
              4. Division (/)
              5. Exit
            """;

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        try (Scanner scanner = new Scanner(System.in)) {
            scanner.useLocale(Locale.US);
            boolean keepRunning = true;

            while (keepRunning) {
                printMenu();
                int choice = readMenuChoice(scanner);

                switch (choice) {
                    case 1 -> performOperation(scanner, "Addition", Calculator::add);
                    case 2 -> performOperation(scanner, "Subtraction", Calculator::subtract);
                    case 3 -> performOperation(scanner, "Multiplication", Calculator::multiply);
                    case 4 -> performOperation(scanner, "Division", Calculator::divide);
                    case 5 -> {
                        System.out.println("Goodbye!");
                        keepRunning = false;
                    }
                    default -> System.out.println("Unknown option. Please try again.");
                }
                System.out.println();
            }
        }
    }

    private static void printMenu() {
        System.out.println(MENU);
        System.out.print("Enter your choice (1-5): ");
    }

    private static int readMenuChoice(Scanner scanner) {
        while (true) {
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice >= 1 && choice <= 5) {
                    return choice;
                }
                System.out.print("Please enter a number between 1 and 5: ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Please enter 1, 2, 3, 4, or 5: ");
            }
        }
    }

    private static void performOperation(Scanner scanner, String operationName, CalculatorOperation operation) {
        double firstValue = readDouble(scanner, "Enter the first number: ");
        double secondValue = readDouble(scanner, "Enter the second number: ");

        try {
            double result = operation.apply(firstValue, secondValue);
            System.out.printf(Locale.US, "%s result: %.4f%n", operationName, result);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String line = scanner.nextLine().trim();
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a numeric value.");
            }
        }
    }

    private static double add(double a, double b) {
        return a + b;
    }

    private static double subtract(double a, double b) {
        return a - b;
    }

    private static double multiply(double a, double b) {
        return a * b;
    }

    private static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        return a / b;
    }

    @FunctionalInterface
    private interface CalculatorOperation {
        double apply(double first, double second);
    }
}


