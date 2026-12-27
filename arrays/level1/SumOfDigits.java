import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        // Create a Scanner to read the number from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int number = input.nextInt();

        // Reject negative input as required by the sample program.
        if (number < 0) {
            System.out.println("Invalid Number.");
            input.close();
            return;
        }

        // Count the digits so an array of the exact size can be created.
        int count = 0;
        int temporaryNumber = number;
        if (temporaryNumber == 0) {
            count = 1;
        } else {
            while (temporaryNumber > 0) {
                count++;
                temporaryNumber /= 10;
            }
        }

        // Store each digit in an array, starting with the rightmost digit.
        int[] digits = new int[count];
        temporaryNumber = number;
        for (int index = 0; index < digits.length; index++) {
            digits[index] = temporaryNumber % 10;
            temporaryNumber /= 10;
        }

        // Add all the digits stored in the array.
        int sum = 0;
        for (int index = 0; index < digits.length; index++) {
            sum += digits[index];
        }

        // Display the sum of the digits.
        System.out.println("Sum of Digits: " + sum);
        input.close();
    }
}