// Import Scanner to read the fee and discount percentage from the user.
import java.util.Scanner;

// Define the class that calculates a student's discounted university fee.
public class StudentFeeDiscount {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask the user to enter the original student fee.
        System.out.print("Enter student fee: ");
        // Read the fee entered by the user.
        double fee = input.nextDouble();
        // Ask the user to enter the university discount percentage.
        System.out.print("Enter university discount percentage: ");
        // Read the discount percentage entered by the user.
        double discountPercent = input.nextDouble();
        // Calculate the discount amount from the original fee.
        double discount = fee * discountPercent / 100;
        // Calculate the fee payable after subtracting the discount.
        double finalFee = fee - discount;
        // Display the discount amount and final discounted fee.
        System.out.println("The discount amount is INR " + discount
                + " and final discounted fee is INR " + finalFee);
        // Close the Scanner after reading the input.
        input.close();
    }
}
