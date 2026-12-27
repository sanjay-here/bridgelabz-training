import java.util.Scanner;

public class MultiplicationTableSixToNineArray {
    public static void main(String[] args) {
        // Read the number for which products are required.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Create an array to store products for multipliers six through nine.
        int[] multiplicationResult = new int[4];

        // Calculate and store the four multiplication results.
        for (int index = 0; index < multiplicationResult.length; index++) {
            int multiplier = index + 6;
            multiplicationResult[index] = number * multiplier;
        }

        // Display each product from the array.
        for (int index = 0; index < multiplicationResult.length; index++) {
            int multiplier = index + 6;
            System.out.println(number + " * " + multiplier + " = " + multiplicationResult[index]);
        }
        input.close();
    }
}