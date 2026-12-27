// Import Scanner to read the salary and bonus.
import java.util.Scanner;

// Define the class that calculates a person's total income.
public class TotalIncome {
    // Start the program execution.
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);
        // Ask the user to enter their salary.
        System.out.print("Enter salary in INR: ");
        // Read the salary entered by the user.
        double salary = input.nextDouble();
        // Ask the user to enter their bonus.
        System.out.print("Enter bonus in INR: ");
        // Read the bonus entered by the user.
        double bonus = input.nextDouble();
        // Calculate total income by adding salary and bonus.
        double totalIncome = salary + bonus;
        // Display salary, bonus, and total income.
        System.out.println("The salary is INR " + salary + " and bonus is INR " + bonus
                + ". Hence Total Income is INR " + totalIncome);
        // Close the Scanner after reading the input.
        input.close();
    }
}
