// Import Scanner to read the distance entered by the user.
import java.util.Scanner;

// Define the class that converts a user-provided distance from kilometers to miles.
public class DistanceConversion {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask the user to enter a distance in kilometers.
        System.out.print("Enter distance in kilometers: ");
        // Read the distance entered by the user.
        double kilometers = input.nextDouble();
        // Store the conversion value: one mile is 1.6 kilometers.
        double kilometersPerMile = 1.6;
        // Convert the entered distance to miles.
        double miles = kilometers / kilometersPerMile;
        // Display the converted distance and the original kilometer value.
        System.out.println("The total miles is " + miles + " mile for the given " + kilometers + " km");
        // Close the Scanner after reading the input.
        input.close();
    }
}
