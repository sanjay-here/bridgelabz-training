import java.util.Scanner;

public class HarshadNumber {
    public static void main(String[] args) {
        // Read a positive integer and preserve the original value.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();
        int originalNumber = number;
        int sum = 0;

        // Add all digits of the number.
        if (number > 0) {
            while (number != 0) {
                int digit = number % 10;
                sum += digit;
                number /= 10;
            }

            // Check whether the original number is divisible by its digit sum.
            if (originalNumber % sum == 0) {
                System.out.println(originalNumber + " is a Harshad Number");
            } else {
                System.out.println(originalNumber + " is not a Harshad Number");
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }
        input.close();
    }
}