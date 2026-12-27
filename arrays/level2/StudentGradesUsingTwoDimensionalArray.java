import java.util.Scanner;

public class StudentGradesUsingTwoDimensionalArray {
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

        // Store Physics, Chemistry, and Mathematics marks in three columns.
        double[][] marks = new double[number][3];
        double[] percentages = new double[number];
        String[] grades = new String[number];

        // Read and validate all three subject marks for each student.
        for (int index = 0; index < marks.length; index++) {
            System.out.println("Student " + (index + 1));
            System.out.print("Physics marks: ");
            double physics = input.nextDouble();
            System.out.print("Chemistry marks: ");
            double chemistry = input.nextDouble();
            System.out.print("Mathematics marks: ");
            double mathematics = input.nextDouble();

            // Repeat the input when a mark is outside the valid range.
            if (physics < 0 || physics > 100 || chemistry < 0 || chemistry > 100
                    || mathematics < 0 || mathematics > 100) {
                System.out.println("Marks must be between 0 and 100. Enter again.");
                index--;
            } else {
                marks[index][0] = physics;
                marks[index][1] = chemistry;
                marks[index][2] = mathematics;
            }
        }

        // Calculate percentage and grade using the two-dimensional marks array.
        for (int index = 0; index < marks.length; index++) {
            double total = 0.0;
            for (int subject = 0; subject < marks[index].length; subject++) {
                total += marks[index][subject];
            }
            percentages[index] = total / marks[index].length;

            // Assign a grade using the percentage ranges in the assignment.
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

        // Display the three marks, percentage, and grade for each student.
        for (int index = 0; index < marks.length; index++) {
            System.out.printf("Student %d: Physics = %.2f, Chemistry = %.2f, Maths = %.2f, Percentage = %.2f%%, Grade = %s%n",
                    index + 1, marks[index][0], marks[index][1], marks[index][2],
                    percentages[index], grades[index]);
        }
        input.close();
    }
}