import java.util.Scanner;
public class NumberCheckerDivisors {
    public static int[] findFactors(int number) { int count = 0; for (int i = 1; i <= number; i++) if (number % i == 0) count++; int[] factors = new int[count]; int index = 0; for (int i = 1; i <= number; i++) if (number % i == 0) factors[index++] = i; return factors; }
    public static int greatestFactor(int[] factors) { return factors[factors.length - 1]; }
    public static int sumProperFactors(int[] factors) { int sum = 0; for (int factor : factors) if (factor != factors[factors.length - 1]) sum += factor; return sum; }
    public static long productFactors(int[] factors) { long product = 1; for (int factor : factors) product *= factor; return product; }
    public static double productCubes(int[] factors) { double product = 1; for (int factor : factors) product *= Math.pow(factor, 3); return product; }
    public static int factorial(int number) { int result = 1; for (int i = 2; i <= number; i++) result *= i; return result; }
    public static boolean isStrong(int number) { int sum = 0, temp = number; do { sum += factorial(temp % 10); temp /= 10; } while (temp > 0); return sum == number; }
    public static void main(String[] args) { Scanner input = new Scanner(System.in); System.out.print("Enter a positive integer: "); int number = input.nextInt(); if (number <= 0) { System.out.println("Invalid input."); input.close(); return; } int[] factors = findFactors(number); int properSum = sumProperFactors(factors); System.out.println("Factors: " + java.util.Arrays.toString(factors)); System.out.println("Greatest factor = " + greatestFactor(factors)); System.out.println("Sum of proper factors = " + properSum); System.out.println("Product of factors = " + productFactors(factors)); System.out.println("Product of cubes = " + productCubes(factors)); System.out.println("Perfect = " + (properSum == number)); System.out.println("Abundant = " + (properSum > number)); System.out.println("Deficient = " + (properSum < number)); System.out.println("Strong = " + isStrong(number)); input.close(); }
}
