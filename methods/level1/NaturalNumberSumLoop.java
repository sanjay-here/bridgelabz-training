import java.util.Scanner;
public class NaturalNumberSumLoop {
    // Find the sum of the first n natural numbers using a loop.
    public static long calculateNaturalNumberSum(int number) {
        long sum = 0;
        for (int value = 1; value <= number; value++) sum += value;
        return sum;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a natural number: "); int number = input.nextInt();
        if (number < 1) System.out.println("Invalid natural number.");
        else { long sum = calculateNaturalNumberSum(number); System.out.println("Sum = " + sum); }
        input.close();
    }
}
