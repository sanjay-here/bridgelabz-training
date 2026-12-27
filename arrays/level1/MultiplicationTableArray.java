import java.util.Scanner;

public class MultiplicationTableArray {
    public static void main(String[] args) {
        // Read the number for which the multiplication table is required.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Create an array to store the products from one to ten.
        int[] multiplicationTable = new int[10];

        // Calculate and store each multiplication result.
        for (int index = 0; index < multiplicationTable.length; index++) {
            multiplicationTable[index] = number * (index + 1);
        }

        // Display the multiplication table using the stored results.
        for (int index = 0; index < multiplicationTable.length; index++) {
            System.out.println(number + " * " + (index + 1) + " = " + multiplicationTable[index]);
        }
        input.close();
    }
}