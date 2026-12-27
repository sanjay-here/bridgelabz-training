import java.util.Scanner;

public class StudentGradesUsingArrays {
    public static void main(String[] args) {
        // Read the number of students.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int number = input.nextInt();

        // Validate the student count.
        if (number <= 0) {
            System.out.println("Number of students must be positive.");
            input.close();
            return;
        }

        // Create arrays for subject marks, percentages, and grades.
        double[] physics = new double[number];
        double[] chemistry = new double[number];
        double[] mathematics = new double[number];
        double[] percentages = new double[number];
        String[] grades = new String[number];

        // Read and validate the three subject marks for each student.
        for (int index = 0; index < number; index++) {
            System.out.println("Student " + (index + 1));
            System.out.print("Physics marks: ");
            double physicsMark = input.nextDouble();
            System.out.print("Chemistry marks: ");
            double chemistryMark = input.nextDouble();
            System.out.print("Mathematics marks: ");
            double mathematicsMark = input.nextDouble();

            // Reject marks outside the valid range and repeat the student's entry.
            if (physicsMark < 0 || physicsMark > 100 || chemistryMark < 0 || chemistryMark > 100
                    || mathematicsMark < 0 || mathematicsMark > 100) {
                System.out.println("Marks must be between 0 and 100. Enter again.");
                index--;
            } else {
                physics[index] = physicsMark;
                chemistry[index] = chemistryMark;
                mathematics[index] = mathematicsMark;
            }
        }

        // Calculate each student's percentage and assign the corresponding grade.
        for (int index = 0; index < number; index++) {
            percentages[index] = (physics[index] + chemistry[index] + mathematics[index]) / 3.0;

            // Apply the grade ranges shown in the assignment table.
            if (percentages[index] >= 80) {
                grades[index] = "A";
            } else if (percentages[index] >= 70) {
                grades[index] = "B";
            } else if (percentages[index] >= 60) {
                grades[index] = "C";
            } else if (percentages[index] >= 50) {
                grades[index] = "D";
            } else if (percentages[index] >= 40) {
                grades[index] = "E";
            } else {
                grades[index] = "R";
            }
        }

        // Display the marks, percentage, and grade of each student.
        for (int index = 0; index < number; index++) {
            System.out.printf("Student %d: Physics = %.2f, Chemistry = %.2f, Maths = %.2f, Percentage = %.2f%%, Grade = %s%n",
                    index + 1, physics[index], chemistry[index], mathematics[index],
                    percentages[index], grades[index]);
        }
        input.close();
    }
}