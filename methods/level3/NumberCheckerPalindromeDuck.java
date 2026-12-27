import java.util.Scanner;
public class NumberCheckerPalindromeDuck {
    public static int[] getDigits(int number) { String text = String.valueOf(number); int[] digits = new int[text.length()]; for (int i = 0; i < text.length(); i++) digits[i] = text.charAt(i) - '0'; return digits; }
    public static int[] reverseDigits(int[] digits) { int[] reversed = new int[digits.length]; for (int i = 0; i < digits.length; i++) reversed[i] = digits[digits.length - 1 - i]; return reversed; }
    public static boolean arraysEqual(int[] first, int[] second) { if (first.length != second.length) return false; for (int i = 0; i < first.length; i++) if (first[i] != second[i]) return false; return true; }
    public static boolean isDuckNumber(int[] digits) { for (int digit : digits) if (digit != 0) return true; return false; }
    public static void main(String[] args) { Scanner input = new Scanner(System.in); System.out.print("Enter a non-negative integer: "); int number = input.nextInt(); if (number < 0) { System.out.println("Invalid input."); input.close(); return; } int[] digits = getDigits(number), reversed = reverseDigits(digits); System.out.println("Palindrome = " + arraysEqual(digits, reversed)); System.out.println("Duck number = " + isDuckNumber(digits)); input.close(); }
}
