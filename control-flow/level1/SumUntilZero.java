import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {
        // Prepare the scanner and initialize the running total.
        Scanner input = new Scanner(System.in);
        double total = 0.0;
        System.out.print("Enter a number (0 to stop): ");
        double value = input.nextDouble();

        // Keep adding values until the user enters zero.
        while (value != 0) {
            total += value;
            System.out.print("Enter a number (0 to stop): ");
            value = input.nextDouble();
        }

        // Display the accumulated total.
        System.out.println("Total = " + total);
        input.close();
    }
}