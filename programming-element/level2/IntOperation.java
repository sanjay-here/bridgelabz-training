// Import Scanner to read the three integer operands.
import java.util.Scanner;

// Define the class that demonstrates integer operator precedence.
public class IntOperation {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask the user to enter integer a.
        System.out.print("Enter a: ");
        // Read the value of a.
        int a = input.nextInt();
        // Ask the user to enter integer b.
        System.out.print("Enter b: ");
        // Read the value of b.
        int b = input.nextInt();
        // Ask the user to enter integer c.
        System.out.print("Enter c: ");
        // Read the value of c.
        int c = input.nextInt();
        // Calculate a plus b times c, where multiplication has higher precedence than addition.
        int result1 = a + b * c;
        // Calculate a times b plus c, where multiplication has higher precedence than addition.
        int result2 = a * b + c;
        // Check that b is not zero before evaluating the division expression.
        if (b != 0) {
            // Calculate c plus a divided by b using integer division.
            int result3 = c + a / b;
            // Calculate a modulus b plus c.
            int result4 = a % b + c;
            // Display the four results in the same order as the expressions in the question.
            System.out.println("The results of Int Operations are " + result1 + ", "
                    + result2 + ", " + result3 + ", and " + result4);
        } else {
            // Display the two valid results and explain why the remaining expressions cannot be evaluated.
            System.out.println("The first two results are " + result1 + " and " + result2
                    + ". The last two operations require b to be non-zero.");
        }
        // Close the Scanner after reading the input.
        input.close();
    }
}
