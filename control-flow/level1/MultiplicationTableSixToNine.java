import java.util.Scanner;

public class MultiplicationTableSixToNine {
    public static void main(String[] args) {
        // Read the number whose multiplication table is required.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Print the table for multipliers six through nine.
        for (int multiplier = 6; multiplier <= 9; multiplier++) {
            System.out.println(number + " * " + multiplier + " = " + (number * multiplier));
        }
        input.close();
    }
}