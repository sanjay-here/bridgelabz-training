import java.util.Scanner;

public class SumOfNaturalNumbers {
    public static void main(String[] args) {
        // Read the limit from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Accept positive integers as natural numbers for this exercise.
        if (number > 0) {
            // Apply the formula for the sum of the first n natural numbers.
            long sum = (long) number * (number + 1) / 2;
            System.out.println("The sum of " + number + " natural numbers is " + sum);
        } else {
            // Report values that are not positive natural numbers.
            System.out.println("The number " + number + " is not a natural number");
        }
        input.close();
    }
}