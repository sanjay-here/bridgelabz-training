import java.util.Scanner;
public class NumberCheckerSpecialNumbers {
    public static int sumDigits(int number) { int sum = 0; do { sum += number % 10; number /= 10; } while (number > 0); return sum; }
    public static int productDigits(int number) { int product = 1; do { product *= number % 10; number /= 10; } while (number > 0); return product; }
    public static boolean isPrime(int number) { if (number <= 1) return false; for (int divisor = 2; divisor <= number / divisor; divisor++) if (number % divisor == 0) return false; return true; }
    public static boolean isNeon(int number) { return sumDigits(number * number) == number; }
    public static boolean isSpy(int number) { return sumDigits(number) == productDigits(number); }
    public static boolean isAutomorphic(int number) { long square = (long) number * number; long place = 1; int temp = number; do { place *= 10; temp /= 10; } while (temp > 0); return square % place == number; }
    public static boolean isBuzz(int number) { return number > 0 && (number % 7 == 0 || number % 10 == 7); }
    public static void main(String[] args) { Scanner input = new Scanner(System.in); System.out.print("Enter a non-negative integer: "); int number = input.nextInt(); if (number < 0) { System.out.println("Invalid input."); input.close(); return; } System.out.println("Prime = " + isPrime(number)); System.out.println("Neon = " + isNeon(number)); System.out.println("Spy = " + isSpy(number)); System.out.println("Automorphic = " + isAutomorphic(number)); System.out.println("Buzz = " + isBuzz(number)); input.close(); }
}
