import java.util.Scanner;

public class ReverseNumberUsingArray {
    public static void main(String[] args) {
        // Read a non-negative integer.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        long number = input.nextLong();

        // Validate the input before extracting its digits.
        if (number < 0) {
            System.out.println("Please enter a non-negative integer.");
            input.close();
            return;
        }

        // Count the digits to determine the required array size.
        long temporaryNumber = number;
        int count = 0;
        if (temporaryNumber == 0) {
            count = 1;
        } else {
            while (temporaryNumber > 0) {
                count++;
                temporaryNumber /= 10;
            }
        }

        // Store the digits in the order in which they are extracted.
        int[] digits = new int[count];
        temporaryNumber = number;
        for (int index = 0; index < digits.length; index++) {
            digits[index] = (int) (temporaryNumber % 10);
            temporaryNumber /= 10;
        }

        // Copy the digit array into another array in reverse order.
        int[] reversedDigits = new int[digits.length];
        for (int index = 0; index < digits.length; index++) {
            reversedDigits[index] = digits[digits.length - 1 - index];
        }

        // Display the reversed digits as a number.
        System.out.print("Reversed number = ");
        for (int index = 0; index < reversedDigits.length; index++) {
            System.out.print(reversedDigits[index]);
        }
        System.out.println();
        input.close();
    }
}