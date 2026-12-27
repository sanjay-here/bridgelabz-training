import java.util.Scanner;

public class YoungestAndTallestFriendsArrays {
    public static void main(String[] args) {
        // Store the three friends' names in an array.
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[names.length];
        double[] heights = new double[names.length];
        Scanner input = new Scanner(System.in);

        // Read and validate the age and height of each friend.
        for (int index = 0; index < names.length; index++) {
            System.out.print("Enter " + names[index] + "'s age: ");
            int age = input.nextInt();
            System.out.print("Enter " + names[index] + "'s height in cm: ");
            double height = input.nextDouble();

            // Repeat the input if age or height is invalid.
            if (age < 0 || height <= 0) {
                System.out.println("Invalid age or height. Enter the details again.");
                index--;
            } else {
                ages[index] = age;
                heights[index] = height;
            }
        }

        // Find the minimum age and maximum height from the arrays.
        int youngestAge = ages[0];
        double tallestHeight = heights[0];
        for (int index = 1; index < ages.length; index++) {
            if (ages[index] < youngestAge) {
                youngestAge = ages[index];
            }
            if (heights[index] > tallestHeight) {
                tallestHeight = heights[index];
            }
        }

        // Display every friend who shares the youngest age.
        System.out.print("Youngest friend(s): ");
        for (int index = 0; index < ages.length; index++) {
            if (ages[index] == youngestAge) {
                System.out.print(names[index] + " ");
            }
        }

        // Display every friend who shares the tallest height.
        System.out.print("\nTallest friend(s): ");
        for (int index = 0; index < heights.length; index++) {
            if (heights[index] == tallestHeight) {
                System.out.print(names[index] + " ");
            }
        }
        System.out.println();
        input.close();
    }
}