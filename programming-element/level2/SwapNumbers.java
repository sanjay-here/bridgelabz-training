// Import Scanner to read the two numbers.
import java.util.Scanner;

// Define the class that swaps two numbers using a temporary variable.
public class SwapNumbers {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask the user to enter the first number.
        System.out.print("Enter number1: ");
        // Read the first number.
        double number1 = input.nextDouble();
        // Ask the user to enter the second number.
        System.out.print("Enter number2: ");
        // Read the second number.
        double number2 = input.nextDouble();
        // Store the first number temporarily before overwriting it.
        double temporaryNumber = number1;
        // Copy the second number into the first number variable.
        number1 = number2;
        // Copy the original first number from the temporary variable into the second number.
        number2 = temporaryNumber;
        // Display the numbers after swapping.
        System.out.println("The swapped numbers are " + number1 + " and " + number2);
        // Close the Scanner after reading the input.
        input.close();
    }
}
