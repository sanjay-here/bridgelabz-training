// Import Scanner to read the person's weight in pounds.
import java.util.Scanner;

// Define the class that converts weight from pounds to kilograms.
public class PoundsToKilograms {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask the user to enter weight in pounds.
        System.out.print("Enter weight in pounds: ");
        // Read the weight entered by the user.
        double weightInPounds = input.nextDouble();
        // Store the conversion value given in the question: one kilogram is 2.2 pounds.
        double poundsPerKilogram = 2.2;
        // Convert pounds to kilograms by dividing by the conversion value.
        double weightInKilograms = weightInPounds / poundsPerKilogram;
        // Display the weight in pounds and its equivalent in kilograms.
        System.out.println("The weight of the person in pound is " + weightInPounds
                + " and in kg is " + weightInKilograms);
        // Close the Scanner after reading the input.
        input.close();
    }
}
