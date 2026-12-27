import java.util.Scanner;

public class LargestAndSecondLargestDigitExpanded {
    public static void main(String[] args) {
        // Read a non-negative integer as a long value.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        long number = input.nextLong();

        // Validate the input before extracting digits.
        if (number < 0) {
            System.out.println("Invalid number. Enter a non-negative integer.");
            input.close();
            return;
        }

        // Create a digit array with an initial capacity of ten.
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        // Store zero explicitly because the loop would otherwise skip it.
        if (number == 0) {
            digits[index] = 0;
            index++;
        }

        // Extract every digit and expand the array whenever it becomes full.
        while (number != 0) {
            if (index == maxDigit) {
                maxDigit += 10;
                int[] temporaryDigits = new int[maxDigit];

                // Copy the existing digits into the larger array.
                for (int position = 0; position < digits.length; position++) {
                    temporaryDigits[position] = digits[position];
                }
                digits = temporaryDigits;
            }

            // Store the current last digit and remove it from the number.
            digits[index] = (int) (number % 10);
            number /= 10;
            index++;
        }

        // Find the largest and second-largest distinct digits.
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

        // Display the largest and second-largest distinct digits.
        System.out.println("Largest digit = " + largest);
        if (secondLargest == -1) {
            System.out.println("Second-largest distinct digit does not exist.");
        } else {
            System.out.println("Second-largest digit = " + secondLargest);
        }
        input.close();
    }
}