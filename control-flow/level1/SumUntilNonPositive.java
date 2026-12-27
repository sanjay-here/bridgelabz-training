import java.util.Scanner;

public class SumUntilNonPositive {
    public static void main(String[] args) {
        // Prepare the scanner and initialize the running total.
        Scanner input = new Scanner(System.in);
        double total = 0.0;

        // Read and add values until zero or a negative value is entered.
        while (true) {
            System.out.print("Enter a number (0 or negative to stop): ");
            double value = input.nextDouble();
            if (value <= 0) {
                break;
            }
            total += value;
        }

        // Display the accumulated total.
        System.out.println("Total = " + total);
        input.close();
    }
}