import java.util.Scanner;

public class FactorialWhile {
    public static void main(String[] args) {
        // Read an integer from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int number = input.nextInt();

        // Calculate factorial only for non-negative values.
        if (number >= 0) {
            long factorial = 1;
            int counter = 1;

            // Multiply all integers from one through the input number.
            while (counter <= number) {
                factorial *= counter;
                counter++;
            }
            System.out.println("Factorial of " + number + " = " + factorial);
        } else {
            System.out.println("Factorial is not defined for negative integers.");
        }
        input.close();
    }
}