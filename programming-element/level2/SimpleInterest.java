// Import Scanner to read principal, rate, and time.
import java.util.Scanner;

// Define the class that calculates simple interest.
public class SimpleInterest {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask the user to enter the principal amount.
        System.out.print("Enter principal: ");
        // Read the principal amount.
        double principal = input.nextDouble();
        // Ask the user to enter the annual rate of interest.
        System.out.print("Enter rate of interest: ");
        // Read the rate of interest.
        double rate = input.nextDouble();
        // Ask the user to enter the time period.
        System.out.print("Enter time: ");
        // Read the time period.
        double time = input.nextDouble();
        // Calculate simple interest using principal times rate times time divided by 100.
        double simpleInterest = principal * rate * time / 100;
        // Display simple interest and the input values used in the calculation.
        System.out.println("The Simple Interest is " + simpleInterest + " for Principal "
                + principal + ", Rate of Interest " + rate + " and Time " + time);
        // Close the Scanner after reading the input.
        input.close();
    }
}
