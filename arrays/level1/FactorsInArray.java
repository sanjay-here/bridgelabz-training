import java.util.Scanner;

public class FactorsInArray {
    public static void main(String[] args) {
        // Read a positive integer whose factors must be found.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Validate the number before searching for its factors.
        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
            input.close();
            return;
        }

        // Start with an array capacity of ten and an empty index.
        int maxFactor = 10;
        int[] factors = new int[maxFactor];
        int index = 0;

        // Find every factor and expand the array when its capacity is reached.
        for (int candidate = 1; candidate <= number; candidate++) {
            if (number % candidate == 0) {
                if (index == maxFactor) {
                    maxFactor *= 2;
                    int[] temporaryFactors = new int[maxFactor];

                    // Copy existing factors into the larger temporary array.
                    for (int position = 0; position < factors.length; position++) {
                        temporaryFactors[position] = factors[position];
                    }
                    factors = temporaryFactors;
                }

                // Store the newly found factor.
                factors[index] = candidate;
                index++;
            }
        }

        // Display all factors that were stored in the array.
        System.out.print("Factors of " + number + ": ");
        for (int position = 0; position < index; position++) {
            System.out.print(factors[position] + " ");
        }
        System.out.println();
        input.close();
    }
}