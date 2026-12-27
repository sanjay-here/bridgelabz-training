// Import Scanner to read the distance in feet.
import java.util.Scanner;

// Define the class that converts feet into yards and miles.
public class FeetToYardsAndMiles {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask the user to enter a distance in feet.
        System.out.print("Enter distance in feet: ");
        // Read the distance entered by the user.
        double distanceInFeet = input.nextDouble();
        // Store the number of feet in one yard.
        double feetPerYard = 3;
        // Store the number of yards in one mile.
        double yardsPerMile = 1760;
        // Convert the distance from feet to yards.
        double distanceInYards = distanceInFeet / feetPerYard;
        // Convert the distance from yards to miles.
        double distanceInMiles = distanceInYards / yardsPerMile;
        // Display the distance in yards and miles.
        System.out.println("The distance in yards is " + distanceInYards
                + " while the distance in miles is " + distanceInMiles);
        // Close the Scanner after reading the input.
        input.close();
    }
}
