import java.util.Scanner;
public class BMIForTeam {
    // Populate BMI values in the third column of the data array.
    public static void calculateBmi(double[][] people) { for (int i = 0; i < people.length; i++) { double heightMeters = people[i][1] / 100.0; people[i][2] = people[i][0] / (heightMeters * heightMeters); } }
    // Return a status label for every person's BMI.
    public static String[] determineBmiStatus(double[][] people) { String[] statuses = new String[people.length]; for (int i = 0; i < people.length; i++) { double bmi = people[i][2]; statuses[i] = bmi < 18.5 ? "Underweight" : bmi < 25 ? "Normal" : bmi < 30 ? "Overweight" : "Obese"; } return statuses; }
    public static void main(String[] args) {
        double[][] people = new double[10][3]; Scanner input = new Scanner(System.in);
        for (int i = 0; i < people.length; i++) { System.out.print("Enter weight (kg) and height (cm) for person " + (i + 1) + ": "); people[i][0] = input.nextDouble(); people[i][1] = input.nextDouble(); }
        calculateBmi(people); String[] statuses = determineBmiStatus(people);
        for (int i = 0; i < people.length; i++) System.out.printf("Person %d: Weight %.2f kg, Height %.2f cm, BMI %.2f, %s%n", i + 1, people[i][0], people[i][1], people[i][2], statuses[i]);
        input.close();
    }
}
