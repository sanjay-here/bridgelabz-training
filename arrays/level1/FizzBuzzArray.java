import java.util.Scanner;

public class FizzBuzzArray {
    public static void main(String[] args) {
        // Read a positive integer that defines the sequence limit.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Validate the limit before creating the result array.
        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
            input.close();
            return;
        }

        // Create an array to store each number or its FizzBuzz replacement.
        String[] results = new String[number + 1];

        // Fill the array from zero through the entered number.
        for (int value = 0; value < results.length; value++) {
            if (value % 3 == 0 && value % 5 == 0) {
                results[value] = "FizzBuzz";
            } else if (value % 3 == 0) {
                results[value] = "Fizz";
            } else if (value % 5 == 0) {
                results[value] = "Buzz";
            } else {
                results[value] = String.valueOf(value);
            }
        }

        // Display each stored result with its one-based position.
        for (int index = 0; index < results.length; index++) {
            System.out.println("Position " + (index + 1) + " = " + results[index]);
        }
        input.close();
    }
}