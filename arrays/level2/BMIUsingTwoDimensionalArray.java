import java.util.Scanner;

public class BMIUsingTwoDimensionalArray {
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

        // Store weight, height, and BMI in columns of a two-dimensional array.
        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        // Read positive weight and height values for every person.
        for (int index = 0; index < number; index++) {
            System.out.print("Enter weight in kg for person " + (index + 1) + ": ");
            double weight = input.nextDouble();
            System.out.print("Enter height in cm for person " + (index + 1) + ": ");
            double height = input.nextDouble();

            // Ask for the values again when either measurement is invalid.
            if (weight <= 0 || height <= 0) {
                System.out.println("Weight and height must be positive. Enter again.");
                index--;
            } else {
                personData[index][0] = weight;
                personData[index][1] = height;
            }
        }

        // Calculate BMI and assign a weight status using the stored values.
        for (int index = 0; index < personData.length; index++) {
            double heightInMeters = personData[index][1] / 100.0;
            personData[index][2] = personData[index][0] / (heightInMeters * heightInMeters);

            // Classify the calculated BMI.
            if (personData[index][2] < 18.5) {
                weightStatus[index] = "Underweight";
            } else if (personData[index][2] < 25.0) {
                weightStatus[index] = "Normal";
            } else if (personData[index][2] < 40.0) {
                weightStatus[index] = "Overweight";
            } else {
                weightStatus[index] = "Obese";
            }
        }

        // Display the height, weight, BMI, and status of every person.
        for (int index = 0; index < personData.length; index++) {
            System.out.printf("Person %d: Height = %.2f cm, Weight = %.2f kg, BMI = %.2f, Status = %s%n",
                    index + 1, personData[index][1], personData[index][0],
                    personData[index][2], weightStatus[index]);
        }
        input.close();
    }
}