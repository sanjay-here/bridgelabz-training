import java.util.Scanner;
public class FactorsAnalysis {
    // Count and store all positive factors of a number.
    public static int[] findFactors(int number) {
        int count = 0; for (int candidate = 1; candidate <= number; candidate++) if (number % candidate == 0) count++;
        int[] factors = new int[count]; int index = 0;
        for (int candidate = 1; candidate <= number; candidate++) if (number % candidate == 0) factors[index++] = candidate;
        return factors;
    }
    // Calculate the sum of an array.
    public static long sumFactors(int[] factors) { long sum = 0; for (int factor : factors) sum += factor; return sum; }
    // Calculate the product of an array.
    public static long productFactors(int[] factors) { long product = 1; for (int factor : factors) product *= factor; return product; }
    // Calculate the sum of squared factors using Math.pow.
    public static double sumSquaredFactors(int[] factors) { double sum = 0; for (int factor : factors) sum += Math.pow(factor, 2); return sum; }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); System.out.print("Enter a positive integer: "); int number = input.nextInt();
        if (number <= 0) System.out.println("Invalid input.");
        else { int[] factors = findFactors(number); System.out.print("Factors: "); for (int factor : factors) System.out.print(factor + " "); System.out.println("\nSum = " + sumFactors(factors)); System.out.println("Product = " + productFactors(factors)); System.out.println("Sum of squares = " + sumSquaredFactors(factors)); }
        input.close();
    }
}
