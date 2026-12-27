// Import Scanner to read the triangle's base and height.
import java.util.Scanner;

// Define the class that calculates triangle area in square centimeters and square inches.
public class TriangleArea {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask the user to enter the triangle's base in centimeters.
        System.out.print("Enter base in centimeters: ");
        // Read the base entered by the user.
        double base = input.nextDouble();
        // Ask the user to enter the triangle's height in centimeters.
        System.out.print("Enter height in centimeters: ");
        // Read the height entered by the user.
        double height = input.nextDouble();
        // Calculate the area in square centimeters using half times base times height.
        double areaInSquareCentimeters = 0.5 * base * height;
        // Store the number of centimeters in one inch.
        double centimetersPerInch = 2.54;
        // Convert square centimeters to square inches by dividing by 2.54 squared.
        double areaInSquareInches = areaInSquareCentimeters
                / (centimetersPerInch * centimetersPerInch);
        // Display the triangle area in both square inches and square centimeters.
        System.out.println("The Area of the triangle in sq in is " + areaInSquareInches
                + " and sq cm is " + areaInSquareCentimeters);
        // Close the Scanner after reading the input.
        input.close();
    }
}
