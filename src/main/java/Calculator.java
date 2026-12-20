import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            runCalculator(scanner);
        }
    }

    private static void runCalculator(Scanner scanner) {
        double result = 0.0;
        boolean hasFirstOperand = false;
        String operator = null;

        System.out.println("Enter C to clear or S to exit.");
        while (true) {
            if (!hasFirstOperand) {
                System.out.println("Enter the first number:");
            } else if (operator == null) {
                System.out.println("Enter an operator (+, -, *, /):");
            } else {
                System.out.println("Enter the second number:");
            }

            if (!scanner.hasNext()) {
                return;
            }

            String input = scanner.next();
            if (input.equalsIgnoreCase("S")) {
                return;
            }
            if (input.equalsIgnoreCase("C")) {
                result = 0.0;
                hasFirstOperand = false;
                operator = null;
                System.out.println("Result: " + result);
                continue;
            }

            if (hasFirstOperand && operator == null) {
                switch (input) {
                    case "+":
                    case "-":
                    case "*":
                    case "/":
                        operator = input;
                        break;
                    default:
                        System.out.println("Error: unsupported operator.");
                }
                continue;
            }

            double operand;
            try {
                operand = Double.parseDouble(input);
            } catch (NumberFormatException exception) {
                System.out.println("Error: enter a valid number.");
                continue;
            }

            if (!hasFirstOperand) {
                result = operand;
                hasFirstOperand = true;
                continue;
            }

            switch (operator) {
                case "+":
                    result += operand;
                    break;
                case "-":
                    result -= operand;
                    break;
                case "*":
                    result *= operand;
                    break;
                case "/":
                    if (operand == 0.0) {
                        System.out.println("Error: division by zero.");
                        operator = null;
                        continue;
                    }
                    result /= operand;
                    break;
            }
            operator = null;
            System.out.println("Result: " + result);
        }
    }
}
