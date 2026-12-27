// Import Scanner to read the square's perimeter.
import java.util.Scanner;

// Define the class that calculates a square's side from its perimeter.
public class SquareSide {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask the user to enter the square's perimeter.
        System.out.print("Enter perimeter of the square: ");
        // Read the perimeter entered by the user.
        double perimeter = input.nextDouble();
        // Calculate one side by dividing the perimeter by four.
        double side = perimeter / 4;
        // Display the calculated side and the entered perimeter.
        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);
        // Close the Scanner after reading the input.
        input.close();
    }
}
