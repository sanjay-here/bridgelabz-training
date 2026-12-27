// Import Scanner to read the three sides of the triangular park.
import java.util.Scanner;

// Define the class that calculates how many rounds an athlete must run.
public class AthleteRounds {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask the user to enter the first side of the triangular park in meters.
        System.out.print("Enter side1 in meters: ");
        // Read the first side.
        double side1 = input.nextDouble();
        // Ask the user to enter the second side of the triangular park in meters.
        System.out.print("Enter side2 in meters: ");
        // Read the second side.
        double side2 = input.nextDouble();
        // Ask the user to enter the third side of the triangular park in meters.
        System.out.print("Enter side3 in meters: ");
        // Read the third side.
        double side3 = input.nextDouble();
        // Add all three sides to calculate one round's perimeter in meters.
        double perimeter = side1 + side2 + side3;
        // Store the target running distance of five kilometers in meters.
        double targetDistance = 5000;
        // Calculate the number of rounds needed to cover the target distance.
        double rounds = targetDistance / perimeter;
        // Round up because the athlete must complete a whole number of rounds.
        int totalRounds = (int) Math.ceil(rounds);
        // Display the number of complete rounds needed to reach at least five kilometers.
        System.out.println("The total number of rounds the athlete will run is "
                + totalRounds + " to complete 5 km");
        // Close the Scanner after reading the input.
        input.close();
    }
}
