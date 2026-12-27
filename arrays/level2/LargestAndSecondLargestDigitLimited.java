import java.util.Scanner;

public class LargestAndSecondLargestDigitLimited {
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

        // Create a digit array with the initial maximum capacity of ten.
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        // Extract digits until the number becomes zero or the array is full.
        if (number == 0) {
            digits[index++] = 0;
        }
        while (number != 0 && index < maxDigit) {
            digits[index] = (int) (number % 10);
            number /= 10;
            index++;
        }

        // Find the largest and second-largest distinct digits in the stored portion.
        int largest = -1;
        int secondLargest = -1;
        for (int position = 0; position < index; position++) {
            int digit = digits[position];
            if (digit > largest) {
                secondLargest = largest;
                largest = digit;
            } else if (digit < largest && digit > secondLargest) {
                secondLargest = digit;
            }
        }

        // Display the results and mention if no second distinct digit exists.
        System.out.println("Largest digit = " + largest);
        if (secondLargest == -1) {
            System.out.println("Second-largest distinct digit does not exist.");
        } else {
            System.out.println("Second-largest digit = " + secondLargest);
        }
        input.close();
    }
}