import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        // Read an integer and use its absolute value for digit counting.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int number = input.nextInt();
        long remaining = Math.abs((long) number);
        int count = 0;

        // Count digits by removing the last digit in each iteration.
        if (remaining == 0) {
            count = 1;
        } else {
            while (remaining != 0) {
                remaining /= 10;
                count++;
            }
        }

        // Display the total number of digits.
        System.out.println("Number of digits = " + count);
        input.close();
    }
}