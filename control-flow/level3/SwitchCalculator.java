import java.util.Scanner;

public class SwitchCalculator {
    public static void main(String[] args) {
        // Read two operands and the required arithmetic operator.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double first = input.nextDouble();
        System.out.print("Enter second number: ");
        double second = input.nextDouble();
        System.out.print("Enter operator (+, -, *, /): ");
        String op = input.next();

        // Select the arithmetic operation using switch-case.
        switch (op) {
            case "+":
                System.out.println("Result = " + (first + second));
                break;
            case "-":
                System.out.println("Result = " + (first - second));
                break;
            case "*":
                System.out.println("Result = " + (first * second));
                break;
            case "/":
                if (second == 0) {
                    System.out.println("Cannot divide by zero.");
                } else {
                    System.out.println("Result = " + (first / second));
                }
                break;
            default:
                System.out.println("Invalid Operator");
        }
        input.close();
    }
}