import java.util.Scanner;

public class OddAndEvenArrays {
    public static void main(String[] args) {
        // Read the upper limit for the natural-number sequence.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive natural number: ");
        int number = input.nextInt();

        // Validate the input before creating the arrays.
        if (number <= 0) {
            System.out.println("Invalid input. Enter a positive natural number.");
            input.close();
            return;
        }

        // Create arrays large enough to hold all odd and even values.
        int[] oddNumbers = new int[number / 2 + 1];
        int[] evenNumbers = new int[number / 2 + 1];
        int oddIndex = 0;
        int evenIndex = 0;

        // Separate the numbers from one through the entered limit.
        for (int value = 1; value <= number; value++) {
            if (value % 2 == 0) {
                evenNumbers[evenIndex] = value;
                evenIndex++;
            } else {
                oddNumbers[oddIndex] = value;
                oddIndex++;
            }
        }

        // Display only the populated positions in the odd array.
        System.out.print("Odd numbers: ");
        for (int index = 0; index < oddIndex; index++) {
            System.out.print(oddNumbers[index] + " ");
        }

        // Display only the populated positions in the even array.
        System.out.print("\nEven numbers: ");
        for (int index = 0; index < evenIndex; index++) {
            System.out.print(evenNumbers[index] + " ");
        }
        System.out.println();
        input.close();
    }
}