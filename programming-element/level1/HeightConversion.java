// Import Scanner to read the user's height.
import java.util.Scanner;

// Define the class that converts centimeters into feet and inches.
public class HeightConversion {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask the user to enter height in centimeters.
        System.out.print("Enter your height in centimeters: ");
        // Read the height entered by the user.
        double heightInCentimeters = input.nextDouble();
        // Store the number of centimeters in one inch.
        double centimetersPerInch = 2.54;
        // Store the number of inches in one foot.
        int inchesPerFoot = 12;
        // Convert the complete height from centimeters to inches.
        double totalInches = heightInCentimeters / centimetersPerInch;
        // Find the whole number of feet in the converted height.
        int feet = (int) (totalInches / inchesPerFoot);
        // Find the inches left after removing the whole feet.
        double remainingInches = totalInches - (feet * inchesPerFoot);
        // Display the height in centimeters, feet, and remaining inches.
        System.out.println("Your Height in cm is " + heightInCentimeters
                + " while in feet is " + feet + " and inches is " + remainingInches);
        // Close the Scanner after reading the input.
        input.close();
    }
}
