import java.util.Scanner;
public class NumberCheckerHarshadFrequency {
    public static int[] getDigits(int number) { String text = String.valueOf(number); int[] digits = new int[text.length()]; for (int i = 0; i < text.length(); i++) digits[i] = text.charAt(i) - '0'; return digits; }
    public static int sumDigits(int[] digits) { int sum = 0; for (int digit : digits) sum += digit; return sum; }
    public static int sumSquaredDigits(int[] digits) { int sum = 0; for (int digit : digits) sum += (int) Math.pow(digit, 2); return sum; }
    public static boolean isHarshad(int number, int[] digits) { int sum = sumDigits(digits); return sum != 0 && number % sum == 0; }
    public static int[][] digitFrequency(int[] digits) { int[] counts = new int[10]; for (int digit : digits) counts[digit]++; int[][] result = new int[10][2]; for (int digit = 0; digit < 10; digit++) { result[digit][0] = digit; result[digit][1] = counts[digit]; } return result; }
    public static void main(String[] args) { Scanner input = new Scanner(System.in); System.out.print("Enter a non-negative integer: "); int number = input.nextInt(); if (number < 0) { System.out.println("Invalid input."); input.close(); return; } int[] digits = getDigits(number); System.out.println("Digit sum = " + sumDigits(digits)); System.out.println("Sum of digit squares = " + sumSquaredDigits(digits)); System.out.println("Harshad number = " + isHarshad(number, digits)); int[][] frequency = digitFrequency(digits); System.out.println("Digit\tFrequency"); for (int[] row : frequency) if (row[1] > 0) System.out.println(row[0] + "\t" + row[1]); input.close(); }
}
