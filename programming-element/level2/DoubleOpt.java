// Import Scanner to read the three decimal operands.
import java.util.Scanner;

// Define the class that demonstrates operator precedence with double values.
public class DoubleOpt {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask the user to enter decimal value a.
        System.out.print("Enter a: ");
        // Read the value of a.
        double a = input.nextDouble();
        // Ask the user to enter decimal value b.
        System.out.print("Enter b: ");
        // Read the value of b.
        double b = input.nextDouble();
        // Ask the user to enter decimal value c.
        System.out.print("Enter c: ");
        // Read the value of c.
        double c = input.nextDouble();
        // Calculate a plus b times c, where multiplication has higher precedence than addition.
        double result1 = a + b * c;
        // Calculate a times b plus c, where multiplication has higher precedence than addition.
        double result2 = a * b + c;
        // Calculate c plus a divided by b.
        double result3 = c + a / b;
        // Calculate a modulus b plus c using the remainder operator for double values.
        double result4 = a % b + c;
        // Display all four results in the same order as the expressions in the question.
        System.out.println("The results of Double Operations are " + result1 + ", "
                + result2 + ", " + result3 + ", and " + result4);
        // Close the Scanner after reading the input.
        input.close();
    }
}
