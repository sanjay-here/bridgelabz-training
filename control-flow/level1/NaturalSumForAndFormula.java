import java.util.Scanner;

public class NaturalSumForAndFormula {
    public static void main(String[] args) {
        // Read the number of natural numbers to add.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Validate the input before performing either calculation.
        if (number > 0) {
            long loopSum = 0;

            // Calculate the sum using a for loop.
            for (int counter = 1; counter <= number; counter++) {
                loopSum += counter;
            }

            // Calculate the sum using the mathematical formula.
            long formulaSum = (long) number * (number + 1) / 2;

            // Compare both results.
            System.out.println("Sum using for loop = " + loopSum);
            System.out.println("Sum using formula = " + formulaSum);
            System.out.println("Both computations are correct: " + (loopSum == formulaSum));
        } else {
            System.out.println("Please enter a positive natural number.");
        }
        input.close();
    }
}