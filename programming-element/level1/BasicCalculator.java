// Import Scanner to read the two numbers from the user.
import java.util.Scanner;

// Define the class that performs the four basic arithmetic operations.
public class BasicCalculator {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask the user to enter the first floating-point number.
        System.out.print("Enter first number: ");
        // Read the first number.
        double number1 = input.nextDouble();
        // Ask the user to enter the second floating-point number.
        System.out.print("Enter second number: ");
        // Read the second number.
        double number2 = input.nextDouble();
        // Calculate the sum of the two numbers.
        double addition = number1 + number2;
        // Calculate the difference between the two numbers.
        double subtraction = number1 - number2;
        // Calculate the product of the two numbers.
        double multiplication = number1 * number2;
        // Check whether the second number is non-zero before division.
        if (number2 != 0) {
            // Calculate the quotient when division is valid.
            double division = number1 / number2;
            // Display all four arithmetic results.
            System.out.println("The addition, subtraction, multiplication and division value of 2 numbers "
                    + number1 + " and " + number2 + " is " + addition + ", " + subtraction
                    + ", " + multiplication + ", and " + division);
        } else {
            // Display the first three results and explain why division is skipped.
            System.out.println("The addition, subtraction and multiplication values are "
                    + addition + ", " + subtraction + ", and " + multiplication
                    + ". Division is not possible because the second number is zero.");
        }
        // Close the Scanner after reading the input.
        input.close();
    }
}
