// Import Scanner to read the Fahrenheit temperature.
import java.util.Scanner;

// Define the class that converts Fahrenheit to Celsius.
public class FahrenheitToCelsius {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask the user to enter temperature in Fahrenheit.
        System.out.print("Enter temperature in Fahrenheit: ");
        // Read the Fahrenheit temperature entered by the user.
        double fahrenheit = input.nextDouble();
        // Convert Fahrenheit to Celsius using the formula (Fahrenheit minus 32) times 5 divided by 9.
        double celsiusResult = (fahrenheit - 32) * 5 / 9;
        // Display the Fahrenheit temperature and its Celsius equivalent.
        System.out.println("The " + fahrenheit + " fahrenheit is " + celsiusResult + " celsius");
        // Close the Scanner after reading the input.
        input.close();
    }
}
