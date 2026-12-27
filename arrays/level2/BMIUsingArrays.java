import java.util.Scanner;

public class BMIUsingArrays {
    public static void main(String[] args) {
        // Read the number of people whose BMI must be calculated.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of persons: ");
        int number = input.nextInt();

        // Validate the number of persons.
        if (number <= 0) {
            System.out.println("Number of persons must be positive.");
            input.close();
            return;
        }

        // Create separate arrays for weight, height, BMI, and weight status.
        double[] weights = new double[number];
        double[] heights = new double[number];
        double[] bmiValues = new double[number];
        String[] weightStatus = new String[number];

        // Read valid weight and height measurements for each person.
        for (int index = 0; index < number; index++) {
            System.out.print("Enter weight in kg for person " + (index + 1) + ": ");
            double weight = input.nextDouble();
            System.out.print("Enter height in cm for person " + (index + 1) + ": ");
            double height = input.nextDouble();

            // Repeat the entry if either measurement is not positive.
            if (weight <= 0 || height <= 0) {
                System.out.println("Weight and height must be positive. Enter again.");
                index--;
            } else {
                weights[index] = weight;
                heights[index] = height;
            }
        }

        // Calculate BMI and determine the weight status for each person.
        for (int index = 0; index < number; index++) {
            double heightInMeters = heights[index] / 100.0;
            bmiValues[index] = weights[index] / (heightInMeters * heightInMeters);

            // Apply the BMI classification ranges in the assignment.
            if (bmiValues[index] < 18.5) {
                weightStatus[index] = "Underweight";
            } else if (bmiValues[index] < 25.0) {
                weightStatus[index] = "Normal";
            } else if (bmiValues[index] < 40.0) {
                weightStatus[index] = "Overweight";
            } else {
                weightStatus[index] = "Obese";
            }
        }

        // Display the measurements, BMI, and status of every person.
        for (int index = 0; index < number; index++) {
            System.out.printf("Person %d: Height = %.2f cm, Weight = %.2f kg, BMI = %.2f, Status = %s%n",
                    index + 1, heights[index], weights[index], bmiValues[index], weightStatus[index]);
        }
        input.close();
    }
}