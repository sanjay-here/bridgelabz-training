import java.util.Scanner;

public class FootballTeamMeanHeight {
    public static void main(String[] args) {
        // Create an array to store the heights of eleven players.
        double[] heights = new double[11];
        Scanner input = new Scanner(System.in);

        // Read and validate the height of each player.
        for (int index = 0; index < heights.length; index++) {
            System.out.print("Enter height of player " + (index + 1) + " in cm: ");
            double height = input.nextDouble();
            if (height <= 0) {
                System.out.println("Height must be greater than zero. Enter again.");
                index--;
            } else {
                heights[index] = height;
            }
        }

        // Calculate the sum of all player heights.
        double totalHeight = 0.0;
        for (int index = 0; index < heights.length; index++) {
            totalHeight += heights[index];
        }

        // Calculate and display the mean height.
        double meanHeight = totalHeight / heights.length;
        System.out.printf("Mean height of the football team = %.2f cm%n", meanHeight);
        input.close();
    }
}