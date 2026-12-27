import java.util.Scanner;
public class NumberArrayMethods {
    public static boolean isPositive(int number) { return number > 0; }
    public static boolean isEven(int number) { return number % 2 == 0; }
    public static int compare(int numberOne, int numberTwo) { if (numberOne > numberTwo) return 1; if (numberOne < numberTwo) return -1; return 0; }
    public static void main(String[] args) {
        int[] numbers = new int[5]; Scanner input = new Scanner(System.in);
        for (int i = 0; i < numbers.length; i++) { System.out.print("Enter number " + (i + 1) + ": "); numbers[i] = input.nextInt(); }
        for (int number : numbers) { if (!isPositive(number)) System.out.println(number + " is negative or zero."); else System.out.println(number + (isEven(number) ? " is positive and even." : " is positive and odd.")); }
        int comparison = compare(numbers[0], numbers[numbers.length - 1]);
        System.out.println(comparison == 0 ? "First and last are equal." : comparison > 0 ? "First is greater." : "First is less.");
        input.close();
    }
}
