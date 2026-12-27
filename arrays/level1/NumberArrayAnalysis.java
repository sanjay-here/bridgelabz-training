import java.util.Scanner;

public class NumberArrayAnalysis {
    public static void main(String[] args) {
        // Create an array to store five numbers.
        int[] numbers = new int[5];
        Scanner input = new Scanner(System.in);

        // Read all five numbers from the user.
        for (int index = 0; index < numbers.length; index++) {
            System.out.print("Enter number " + (index + 1) + ": ");
            numbers[index] = input.nextInt();
        }

        // Classify each number as positive, negative, or zero.
        for (int index = 0; index < numbers.length; index++) {
            int value = numbers[index];
            if (value > 0) {
                if (value % 2 == 0) {
                    System.out.println(value + " is positive and even.");
                } else {
                    System.out.println(value + " is positive and odd.");
                }
            } else if (value < 0) {
                System.out.println(value + " is negative.");
            } else {
                System.out.println("The number is zero.");
            }
        }

        // Compare the first and last elements of the array.
        int first = numbers[0];
        int last = numbers[numbers.length - 1];
        if (first == last) {
            System.out.println("First and last elements are equal.");
        } else if (first > last) {
            System.out.println("First element is greater than the last element.");
        } else {
            System.out.println("First element is less than the last element.");
        }
        input.close();
    }
}