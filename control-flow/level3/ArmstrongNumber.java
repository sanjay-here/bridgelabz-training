import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        // Read the number and preserve its original value.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int number = input.nextInt();
        int originalNumber = number;
        int sum = 0;

        // Add the cube of each digit, following the assignment's definition.
        if (number >= 0) {
            while (number != 0) {
                int digit = number % 10;
                sum += digit * digit * digit;
                number = number / 10;
            }

            // Compare the sum of digit cubes with the original number.
            if (sum == originalNumber) {
                System.out.println(originalNumber + " is an Armstrong Number");
            } else {
                System.out.println(originalNumber + " is not an Armstrong Number");
            }
        } else {
            System.out.println("Please enter a non-negative integer.");
        }
        input.close();
    }
}