import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        // Read the integer to test.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        // Numbers less than or equal to one are not prime.
        boolean isPrime = number > 1;

        // Check possible divisors and stop when a divisor is found.
        for (int counter = 2; counter <= number && isPrime; counter++) {
            if (number % counter == 0 && counter != number) {
                isPrime = false;
                break;
            }
        }

        // Display the prime-number result.
        System.out.println(number + (isPrime ? " is a Prime Number" : " is not a Prime Number"));
        input.close();
    }
}