// Import Scanner to read the Celsius temperature.
import java.util.Scanner;

// Define the class that converts Celsius to Fahrenheit.
public class CelsiusToFahrenheit {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask the user to enter temperature in Celsius.
        System.out.print("Enter temperature in Celsius: ");
        // Read the Celsius temperature entered by the user.
        double celsius = input.nextDouble();
        // Convert Celsius to Fahrenheit using the formula (Celsius times 9 divided by 5) plus 32.
        double fahrenheitResult = (celsius * 9 / 5) + 32;
        // Display the Celsius temperature and its Fahrenheit equivalent.
        System.out.println("The " + celsius + " celsius is " + fahrenheitResult + " fahrenheit");
        // Close the Scanner after reading the input.
        input.close();
    }
}
