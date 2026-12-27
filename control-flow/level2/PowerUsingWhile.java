import java.util.Scanner;

public class PowerUsingWhile {
    public static void main(String[] args) {
        // Read the base and a non-negative exponent.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter base and non-negative power: ");
        int number = input.nextInt();
        int power = input.nextInt();

        // Multiply the base repeatedly using a while loop.
        if (power >= 0) {
            long result = 1;
            int counter = 0;
            while (counter < power) {
                result *= number;
                counter++;
            }
            System.out.println(number + " raised to " + power + " = " + result);
        } else {
            System.out.println("Power must be non-negative.");
        }
        input.close();
    }
}