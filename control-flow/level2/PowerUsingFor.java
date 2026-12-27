import java.util.Scanner;

public class PowerUsingFor {
    public static void main(String[] args) {
        // Read the base and a non-negative exponent.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter base and non-negative power: ");
        int number = input.nextInt();
        int power = input.nextInt();

        // Multiply the base by itself the required number of times.
        if (power >= 0) {
            long result = 1;
            for (int counter = 1; counter <= power; counter++) {
                result *= number;
            }
            System.out.println(number + " raised to " + power + " = " + result);
        } else {
            System.out.println("Power must be non-negative.");
        }
        input.close();
    }
}