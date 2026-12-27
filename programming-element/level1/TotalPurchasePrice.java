// Import Scanner to read the item's unit price and quantity.
import java.util.Scanner;

// Define the class that calculates the total purchase price.
public class TotalPurchasePrice {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask the user to enter the unit price of one item.
        System.out.print("Enter unit price in INR: ");
        // Read the unit price entered by the user.
        double unitPrice = input.nextDouble();
        // Ask the user to enter the quantity to purchase.
        System.out.print("Enter quantity: ");
        // Read the quantity entered by the user.
        int quantity = input.nextInt();
        // Calculate total price by multiplying unit price by quantity.
        double totalPurchasePrice = unitPrice * quantity;
        // Display total price, quantity, and unit price.
        System.out.println("The total purchase price is INR " + totalPurchasePrice
                + " if the quantity " + quantity + " and unit price is INR " + unitPrice);
        // Close the Scanner after reading the input.
        input.close();
    }
}
