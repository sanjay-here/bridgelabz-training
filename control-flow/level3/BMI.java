import java.util.Scanner;

public class BMI {
    public static void main(String[] args) {
        // Read weight in kilograms and height in centimetres.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter weight in kg: ");
        double weight = input.nextDouble();
        System.out.print("Enter height in cm: ");
        double heightInCm = input.nextDouble();

        // Validate the measurements and convert height to metres.
        if (weight <= 0 || heightInCm <= 0) {
            System.out.println("Weight and height must be greater than zero.");
        } else {
            double heightInMeters = heightInCm / 100.0;

            // Calculate BMI in kilograms per square metre.
            double bmi = weight / (heightInMeters * heightInMeters);
            String status;

            // Classify BMI using the table shown on page five of the PDF.
            if (bmi <= 18.4) {
                status = "Underweight";
            } else if (bmi <= 24.9) {
                status = "Normal";
            } else if (bmi <= 39.9) {
                status = "Overweight";
            } else {
                status = "Obese";
            }

            // Display the BMI value and weight status.
            System.out.printf("BMI = %.2f%n", bmi);
            System.out.println("Status: " + status);
        }
        input.close();
    }
}