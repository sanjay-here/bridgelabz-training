import java.util.Scanner;

public class FactorsUsingFor {
    public static void main(String[] args) {
        // Read a positive integer.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Print each proper factor smaller than the number, as directed by the hint.
        if (number > 0) {
            System.out.println("Factors of " + number + " other than itself:");
            for (int counter = 1; counter < number; counter++) {
                if (number % counter == 0) {
                    System.out.println(counter);
                }
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }
        input.close();
    }
}