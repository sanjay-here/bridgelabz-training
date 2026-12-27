// Import Scanner to read the two integer values.
import java.util.Scanner;

// Define the class that calculates quotient and remainder.
public class QuotientAndRemainder {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask the user to enter the first integer.
        System.out.print("Enter number1: ");
        // Read the first integer.
        int number1 = input.nextInt();
        // Ask the user to enter the second integer.
        System.out.print("Enter number2: ");
        // Read the second integer.
        int number2 = input.nextInt();
        // Check that the divisor is not zero before division and modulus operations.
        if (number2 != 0) {
            // Calculate the integer quotient using the division operator.
            int quotient = number1 / number2;
            // Calculate the remainder using the modulus operator.
            int remainder = number1 % number2;
            // Display the quotient, remainder, and both input numbers.
            System.out.println("The Quotient is " + quotient + " and Reminder is " + remainder
                    + " of two number " + number1 + " and " + number2);
        } else {
            // Explain that quotient and remainder cannot be calculated with a zero divisor.
            System.out.println("The second number must not be zero.");
        }
        // Close the Scanner after reading the input.
        input.close();
    }
}
