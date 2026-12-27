import java.util.Scanner;

public class PositiveNegativeOrZero {
    public static void main(String[] args) {
        // Read an integer from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Identify whether the value is positive, negative, or zero.
        if (number > 0) {
            System.out.println("Positive");
        } else if (number < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }
        input.close();
    }
}