import java.util.Scanner;

public class DigitFrequency {
    public static void main(String[] args) {
        // Read a non-negative integer.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        long number = input.nextLong();

        // Validate the input before extracting its digits.
        if (number < 0) {
            System.out.println("Invalid number. Enter a non-negative integer.");
            input.close();
            return;
        }

        // Count the digits so the digit array can be allocated with the correct size.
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

        // Store every digit in an array.
        int[] digits = new int[count];
        temporaryNumber = number;
        for (int index = 0; index < digits.length; index++) {
            digits[index] = (int) (temporaryNumber % 10);
            temporaryNumber /= 10;
        }

        // Create a frequency array with one position for each digit from zero to nine.
        int[] frequency = new int[10];

        // Count how many times each digit appears.
        for (int index = 0; index < digits.length; index++) {
            frequency[digits[index]]++;
        }

        // Display the frequency of each digit that occurs in the number.
        System.out.println("Digit frequencies:");
        for (int digit = 0; digit < frequency.length; digit++) {
            if (frequency[digit] > 0) {
                System.out.println(digit + " = " + frequency[digit]);
            }
        }
        input.close();
    }
}