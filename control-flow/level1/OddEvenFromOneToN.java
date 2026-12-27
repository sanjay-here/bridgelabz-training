import java.util.Scanner;

public class OddEvenFromOneToN {
    public static void main(String[] args) {
        // Read the upper limit.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Validate the upper limit.
        if (number > 0) {
            // Classify every integer from one through the limit.
            for (int counter = 1; counter <= number; counter++) {
                if (counter % 2 == 0) {
                    System.out.println(counter + " is even");
                } else {
                    System.out.println(counter + " is odd");
                }
            }
        } else {
            System.out.println("Please enter a positive natural number.");
        }
        input.close();
    }
}