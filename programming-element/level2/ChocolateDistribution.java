// Import Scanner to read the number of chocolates and children.
import java.util.Scanner;

// Define the class that distributes chocolates equally among children.
public class ChocolateDistribution {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask the user to enter the total number of chocolates.
        System.out.print("Enter number of chocolates: ");
        // Read the number of chocolates.
        int numberOfChocolates = input.nextInt();
        // Ask the user to enter the number of children.
        System.out.print("Enter number of children: ");
        // Read the number of children.
        int numberOfChildren = input.nextInt();
        // Check that at least one child is available for distribution.
        if (numberOfChildren > 0) {
            // Use integer division to calculate chocolates received by each child.
            int chocolatesPerChild = numberOfChocolates / numberOfChildren;
            // Use modulus to calculate the chocolates left after equal distribution.
            int remainingChocolates = numberOfChocolates % numberOfChildren;
            // Display the chocolates received by each child and the remaining chocolates.
            System.out.println("The number of chocolates each child gets is " + chocolatesPerChild
                    + " and the number of remaining chocolates are " + remainingChocolates);
        } else {
            // Explain that equal distribution is not possible with zero or fewer children.
            System.out.println("The number of children must be greater than zero.");
        }
        // Close the Scanner after reading the input.
        input.close();
    }
}
