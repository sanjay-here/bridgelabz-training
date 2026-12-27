import java.util.Scanner;

public class AbundantNumber {
    public static void main(String[] args) {
        // Read a positive integer.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();
        int sum = 0;

        // Add all positive divisors smaller than the number.
        if (number > 0) {
            for (int divisor = 1; divisor < number; divisor++) {
                if (number % divisor == 0) {
                    sum += divisor;
                }
            }

            // A number is abundant when its proper-divisor sum exceeds itself.
            if (sum > number) {
                System.out.println(number + " is an Abundant Number");
            } else {
                System.out.println(number + " is not an Abundant Number");
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }
        input.close();
    }
}